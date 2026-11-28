.class public Lcom/auris/audioplayer/data/external/BrowserService;
.super Lׅ/er0;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic e:I


# instance fields
.field public C:I

.field public O:Lcom/auris/audioplayer/rest/RestProvider;

.field public final a:Landroid/os/Handler;

.field public b:Lׅ/ar0;

.field public final c:Ljava/lang/Object;

.field public d:Landroid/net/Uri;

.field public o:Lcom/auris/widget/MsgBus;

.field public p:Lcom/auris/widget/StateBus;

.field public О:Lׅ/mg1;

.field public С:Ljava/lang/String;

.field public о:Lcom/auris/widget/MsgBus;

.field public р:Lׅ/yh;

.field public с:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lׅ/er0;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->p:Lcom/auris/widget/StateBus;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->c:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance v0, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->a:Landroid/os/Handler;

    .line 21
    .line 22
    return-void
.end method

.method public static х(Lcom/auris/audioplayer/data/external/BrowserService;Lׅ/sg1;Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;Lׅ/jg1;I)V
    .locals 15

    .line 1
    move-object/from16 v12, p1

    .line 2
    .line 3
    move-object/from16 v13, p4

    .line 4
    .line 5
    move-object v1, v12

    .line 6
    check-cast v1, Lׅ/ci1;

    .line 7
    .line 8
    invoke-interface {v12}, Lׅ/sg1;->i0()[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    array-length v3, v2

    .line 13
    invoke-interface {v1}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-interface {v1}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-interface {v1}, Lׅ/ci1;->C0()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-interface {v1}, Lׅ/ci1;->m0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-interface {v1}, Lׅ/ci1;->y0()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    instance-of v9, v1, Lׅ/qg1;

    .line 34
    .line 35
    if-eqz v9, :cond_0

    .line 36
    .line 37
    move-object v9, v1

    .line 38
    check-cast v9, Lׅ/qg1;

    .line 39
    .line 40
    invoke-interface {v9}, Lׅ/qg1;->Q()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-string v9, "NULL"

    .line 46
    .line 47
    :goto_0
    filled-new-array/range {v4 .. v9}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    array-length v5, v2

    .line 52
    const/4 v6, 0x6

    .line 53
    add-int/2addr v5, v6

    .line 54
    new-array v5, v5, [Ljava/lang/String;

    .line 55
    .line 56
    array-length v7, v2

    .line 57
    const/4 v14, 0x0

    .line 58
    invoke-static {v2, v14, v5, v14, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 59
    .line 60
    .line 61
    array-length v2, v2

    .line 62
    invoke-static {v4, v14, v5, v2, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 66
    .line 67
    invoke-virtual {v2}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iget-object v2, v13, Lׅ/jg1;->В:Lׅ/sg1;

    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    if-nez v2, :cond_1

    .line 78
    .line 79
    move-object v2, v4

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    sget v6, Lׅ/jj1;->р:I

    .line 82
    .line 83
    const/16 v6, 0x14

    .line 84
    .line 85
    move-object/from16 v7, p2

    .line 86
    .line 87
    invoke-static {v7, v2, v13, v5, v6}, Lׅ/lc0;->X(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sg1;Lׅ/jg1;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    :goto_1
    if-eqz v2, :cond_7

    .line 92
    .line 93
    new-instance v5, Lׅ/f22;

    .line 94
    .line 95
    const/4 v6, 0x3

    .line 96
    invoke-direct {v5, v6}, Lׅ/f22;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1, v14}, Lׅ/cm2;->х(Lׅ/ci1;Z)Landroid/net/Uri$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_2

    .line 104
    .line 105
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    :cond_2
    move-object v6, v4

    .line 110
    new-instance v8, Landroid/os/Bundle;

    .line 111
    .line 112
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 113
    .line 114
    .line 115
    move-object v1, v12

    .line 116
    check-cast v1, Lׅ/ci1;

    .line 117
    .line 118
    invoke-interface {v1}, Lׅ/lf1;->F0()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    const-string v4, "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"

    .line 127
    .line 128
    invoke-virtual {v8, v4, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    instance-of v1, v12, Lׅ/tf1;

    .line 132
    .line 133
    if-eqz v1, :cond_3

    .line 134
    .line 135
    const/4 v1, 0x2

    .line 136
    const/4 v7, 0x2

    .line 137
    goto :goto_2

    .line 138
    :cond_3
    const/4 v1, 0x1

    .line 139
    const/4 v7, 0x1

    .line 140
    :goto_2
    const v1, 0x7a120

    .line 141
    .line 142
    .line 143
    filled-new-array {v1}, [I

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    :goto_3
    :try_start_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_6

    .line 156
    .line 157
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 158
    .line 159
    .line 160
    move-result-wide v0

    .line 161
    invoke-interface {v12, v13, v2, v0, v1}, Lׅ/sg1;->V(Lׅ/jg1;Landroid/database/Cursor;J)Landroid/net/Uri$Builder;

    .line 162
    .line 163
    .line 164
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 165
    if-eqz v0, :cond_5

    .line 166
    .line 167
    const/4 v4, 0x0

    .line 168
    move/from16 v9, p5

    .line 169
    .line 170
    move-object v1, v2

    .line 171
    move v2, v3

    .line 172
    move-object v3, v0

    .line 173
    move-object v0, p0

    .line 174
    :try_start_1
    invoke-virtual/range {v0 .. v11}, Lcom/auris/audioplayer/data/external/BrowserService;->x(Landroid/database/Cursor;ILandroid/net/Uri$Builder;Ljava/lang/String;Lׅ/f22;Landroid/net/Uri;ILandroid/os/Bundle;I[ILandroid/os/Parcel;)Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    if-nez v3, :cond_4

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_4
    move-object/from16 v0, p3

    .line 182
    .line 183
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    .line 185
    .line 186
    goto :goto_4

    .line 187
    :catchall_0
    move-exception v0

    .line 188
    goto :goto_6

    .line 189
    :cond_5
    move-object/from16 v0, p3

    .line 190
    .line 191
    move-object v1, v2

    .line 192
    move v2, v3

    .line 193
    :goto_4
    move v3, v2

    .line 194
    move-object v2, v1

    .line 195
    goto :goto_3

    .line 196
    :catchall_1
    move-exception v0

    .line 197
    move-object v1, v2

    .line 198
    goto :goto_6

    .line 199
    :cond_6
    move-object v1, v2

    .line 200
    :goto_5
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v11}, Landroid/os/Parcel;->recycle()V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :goto_6
    :try_start_2
    const-string v2, "BrowserService"

    .line 208
    .line 209
    const-string v3, ""

    .line 210
    .line 211
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 212
    .line 213
    .line 214
    goto :goto_5

    .line 215
    :catchall_2
    move-exception v0

    .line 216
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v11}, Landroid/os/Parcel;->recycle()V

    .line 220
    .line 221
    .line 222
    throw v0

    .line 223
    :cond_7
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Landroid/os/Bundle;)Lׅ/i7;
    .locals 13

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "com.android.systemui"

    .line 7
    .line 8
    if-lt v0, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v0, Lׅ/b40;->h1:Lׅ/xu1;

    .line 17
    .line 18
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-object v2

    .line 24
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/er0;->Р:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 25
    .line 26
    const-string v1, "BrowserService"

    .line 27
    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    const-string p2, "onGetRoot IGNORE as !mediaSession clientPackageName="

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_2
    const-string v0, "gearhead"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v2, 0x2

    .line 47
    const/4 v4, 0x1

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    const-string v0, "googlequicksearch"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    const/4 v0, 0x3

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    const/4 v0, 0x1

    .line 63
    :goto_1
    const/4 v5, -0x1

    .line 64
    if-eqz p2, :cond_5

    .line 65
    .line 66
    const-string v6, "androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_LIMIT"

    .line 67
    .line 68
    invoke-virtual {p2, v6, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    goto :goto_2

    .line 73
    :cond_5
    const/4 v6, -0x1

    .line 74
    :goto_2
    const/4 v7, 0x0

    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    const-string v8, "android.service.media.extra.RECENT"

    .line 78
    .line 79
    invoke-virtual {p2, v8, v7}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    if-eqz p2, :cond_6

    .line 84
    .line 85
    const/4 p2, 0x1

    .line 86
    goto :goto_3

    .line 87
    :cond_6
    const/4 p2, 0x0

    .line 88
    :goto_3
    new-instance v8, Landroid/os/Bundle;

    .line 89
    .line 90
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v9, "android.media.browse.SEARCH_SUPPORTED"

    .line 94
    .line 95
    invoke-virtual {v8, v9, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const/4 v9, 0x6

    .line 99
    if-ne v0, v2, :cond_7

    .line 100
    .line 101
    if-gt v6, v9, :cond_7

    .line 102
    .line 103
    const-string v10, "android.media.browse.AUTO_TABS_OPT_IN_HINT"

    .line 104
    .line 105
    invoke-virtual {v8, v10, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    :cond_7
    const-string v10, "android.media.browse.CONTENT_STYLE_SUPPORTED"

    .line 109
    .line 110
    invoke-virtual {v8, v10, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    const-string v10, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 114
    .line 115
    invoke-virtual {v8, v10, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    :try_start_0
    const-string v10, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 119
    .line 120
    sget-object v11, Lׅ/b40;->q1:Lׅ/xu1;

    .line 121
    .line 122
    iget-boolean v11, v11, Lׅ/ih;->А:Z

    .line 123
    .line 124
    if-eqz v11, :cond_8

    .line 125
    .line 126
    const/4 v11, 0x2

    .line 127
    goto :goto_4

    .line 128
    :cond_8
    const/4 v11, 0x1

    .line 129
    :goto_4
    invoke-virtual {v8, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 130
    .line 131
    .line 132
    sget-object v10, Lׅ/b40;->n1:Lׅ/xu1;

    .line 133
    .line 134
    iget-boolean v10, v10, Lׅ/ih;->А:Z

    .line 135
    .line 136
    if-nez v10, :cond_b

    .line 137
    .line 138
    sget-object v10, Lׅ/vs;->Р:[Ljava/lang/String;

    .line 139
    .line 140
    const/4 v11, 0x0

    .line 141
    :goto_5
    if-ge v11, v2, :cond_a

    .line 142
    .line 143
    aget-object v12, v10, v11

    .line 144
    .line 145
    invoke-virtual {p1, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v12

    .line 149
    if-eqz v12, :cond_9

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_9
    add-int/lit8 v11, v11, 0x1

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_a
    const/4 v11, -0x1

    .line 156
    :goto_6
    if-ne v11, v5, :cond_b

    .line 157
    .line 158
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-nez v3, :cond_b

    .line 163
    .line 164
    sget-object v3, Lׅ/b40;->n1:Lׅ/xu1;

    .line 165
    .line 166
    invoke-virtual {v3, v4}, Lׅ/ih;->у(Z)V

    .line 167
    .line 168
    .line 169
    sget-object v3, Lׅ/b40;->K:Lׅ/b40;

    .line 170
    .line 171
    invoke-virtual {v3, v7}, Lׅ/y40;->С(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    .line 173
    .line 174
    goto :goto_7

    .line 175
    :catchall_0
    move-exception v3

    .line 176
    const-string v4, ""

    .line 177
    .line 178
    invoke-static {v1, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 179
    .line 180
    .line 181
    :cond_b
    :goto_7
    if-eqz p2, :cond_c

    .line 182
    .line 183
    const-string p2, "_recents_"

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_c
    if-lez v6, :cond_d

    .line 187
    .line 188
    if-gt v6, v9, :cond_d

    .line 189
    .line 190
    const-string p2, "_tabs_"

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_d
    if-ne v0, v2, :cond_e

    .line 194
    .line 195
    const-string p2, "_old_auto_"

    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_e
    const-string p2, "/"

    .line 199
    .line 200
    :goto_8
    new-instance v0, Lׅ/i7;

    .line 201
    .line 202
    const/16 v1, 0x15

    .line 203
    .line 204
    invoke-direct {v0, p2, v1, v8}, Lׅ/i7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    iget-object p2, p0, Lcom/auris/audioplayer/data/external/BrowserService;->o:Lcom/auris/widget/MsgBus;

    .line 208
    .line 209
    if-nez p2, :cond_f

    .line 210
    .line 211
    const p2, 0x7f0d015c

    .line 212
    .line 213
    .line 214
    invoke-static {p0, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iput-object p2, p0, Lcom/auris/audioplayer/data/external/BrowserService;->o:Lcom/auris/widget/MsgBus;

    .line 219
    .line 220
    :cond_f
    const v1, 0x7f0d0331

    .line 221
    .line 222
    .line 223
    invoke-interface {p2, v1, v7, v7, p1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    return-object v0
.end method

.method public final K(Lׅ/ar0;Lׅ/z22;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    iget-object v4, v1, Lׅ/z22;->h:Landroid/net/Uri;

    .line 14
    .line 15
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const v5, 0x7f080987

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    sget-object v6, Lׅ/m30;->с:Lׅ/xu1;

    .line 31
    .line 32
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 33
    .line 34
    invoke-virtual {v1, v5, v6}, Lׅ/z22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const v6, 0x7f080989

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    const v7, 0x7f080988

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    invoke-virtual {v1, v6, v7}, Lׅ/z22;->x(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    iget-object v7, v0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 57
    .line 58
    invoke-virtual {v7}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    iget-wide v8, v1, Lׅ/z22;->В:J

    .line 63
    .line 64
    iget-wide v10, v1, Lׅ/z22;->К:J

    .line 65
    .line 66
    iget v1, v1, Lׅ/z22;->d:I

    .line 67
    .line 68
    invoke-static {v1}, Lׅ/u31;->g(I)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const/4 v12, 0x0

    .line 73
    invoke-static {v7, v12}, Lׅ/cm2;->х(Lׅ/ci1;Z)Landroid/net/Uri$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    if-eqz v7, :cond_0

    .line 78
    .line 79
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    invoke-static {v7, v8, v9, v10, v1}, Lׅ/cm2;->O(Landroid/net/Uri$Builder;JLjava/lang/String;Z)Landroid/net/Uri;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    move-object v1, v3

    .line 89
    :goto_0
    if-eqz v1, :cond_1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_1
    move-object v1, v3

    .line 93
    :goto_1
    move-object v13, v1

    .line 94
    move-object v15, v3

    .line 95
    :goto_2
    move-object v8, v4

    .line 96
    move-object v9, v5

    .line 97
    move-object v10, v6

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 100
    .line 101
    const v4, 0x7f0807b7

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    const-string v4, "___empty"

    .line 109
    .line 110
    const-string v6, "..."

    .line 111
    .line 112
    move-object v15, v1

    .line 113
    move-object v13, v3

    .line 114
    goto :goto_2

    .line 115
    :goto_3
    new-instance v1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 116
    .line 117
    new-instance v7, Landroid/support/v4/media/MediaDescriptionCompat;

    .line 118
    .line 119
    const/4 v11, 0x0

    .line 120
    const/4 v12, 0x0

    .line 121
    const/4 v14, 0x0

    .line 122
    invoke-direct/range {v7 .. v15}, Landroid/support/v4/media/MediaDescriptionCompat;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 123
    .line 124
    .line 125
    const/4 v3, 0x2

    .line 126
    invoke-direct {v1, v7, v3}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-object/from16 v1, p1

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method public final X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/f22;IZLjava/util/ArrayList;IZ)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, v0}, Landroid/net/Uri$Builder;->query(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v1, "shf"

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-eqz p8, :cond_0

    .line 14
    .line 15
    sget-object p8, Lׅ/b40;->Z1:Lׅ/av1;

    .line 16
    .line 17
    iget p8, p8, Lׅ/qg0;->А:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p8, 0x2

    .line 21
    :goto_0
    invoke-static {p8}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p8

    .line 25
    invoke-virtual {p2, v1, p8}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p0, p2}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iput-object p2, p3, Lׅ/f22;->A:Ljava/lang/Object;

    .line 38
    .line 39
    if-nez p7, :cond_1

    .line 40
    .line 41
    const p7, 0x7f0808cd

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0, p7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iput-object p2, p3, Lׅ/f22;->X:Ljava/lang/Object;

    .line 49
    .line 50
    if-eqz p5, :cond_4

    .line 51
    .line 52
    iget-object p2, p0, Lcom/auris/audioplayer/data/external/BrowserService;->c:Ljava/lang/Object;

    .line 53
    .line 54
    monitor-enter p2

    .line 55
    :try_start_0
    iget-object p5, p0, Lcom/auris/audioplayer/data/external/BrowserService;->с:Landroid/graphics/Bitmap;

    .line 56
    .line 57
    if-nez p5, :cond_3

    .line 58
    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    new-instance p1, Landroid/graphics/Canvas;

    .line 62
    .line 63
    invoke-direct {p1}, Landroid/graphics/Canvas;-><init>()V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    :goto_1
    const p5, 0x7f0201ec

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1, p4, p5}, Lcom/auris/audioplayer/data/external/BrowserService;->у(Landroid/graphics/Canvas;II)Landroid/graphics/Bitmap;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->с:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    :cond_3
    iget-object p1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->с:Landroid/graphics/Bitmap;

    .line 79
    .line 80
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    iput-object p1, p3, Lׅ/f22;->K:Ljava/lang/Object;

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :goto_2
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw p1

    .line 86
    :cond_4
    :goto_3
    iput-object v0, p3, Lׅ/f22;->x:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object v0, p3, Lׅ/f22;->y:Ljava/lang/Object;

    .line 89
    .line 90
    new-instance p1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 91
    .line 92
    invoke-virtual {p3}, Lׅ/f22;->В()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-direct {p1, p2, v2}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p6, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    iput-object v0, p3, Lׅ/f22;->K:Ljava/lang/Object;

    .line 103
    .line 104
    iput-object v0, p3, Lׅ/f22;->H:Ljava/lang/Object;

    .line 105
    .line 106
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0049

    .line 2
    .line 3
    .line 4
    const-string p3, "/"

    .line 5
    .line 6
    if-ne p2, p1, :cond_6

    .line 7
    .line 8
    instance-of p1, p5, Lׅ/wi1;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    instance-of p1, p5, Lׅ/ci1;

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    const-string p1, "settings"

    .line 18
    .line 19
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_8

    .line 24
    .line 25
    :cond_1
    instance-of p1, p5, Lׅ/mg1;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    instance-of p1, p5, Lׅ/ui1;

    .line 31
    .line 32
    if-nez p1, :cond_4

    .line 33
    .line 34
    instance-of p1, p5, Lׅ/ri1;

    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    instance-of p1, p5, Lׅ/si1;

    .line 40
    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    :goto_0
    check-cast p5, Lׅ/ci1;

    .line 63
    .line 64
    invoke-interface {p5}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    :cond_5
    :goto_1
    invoke-virtual {p0, p3}, Lׅ/er0;->В(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_6
    const p1, 0x7f0d0311

    .line 81
    .line 82
    .line 83
    if-ne p2, p1, :cond_7

    .line 84
    .line 85
    invoke-virtual {p0, p3}, Lׅ/er0;->В(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->d:Landroid/net/Uri;

    .line 89
    .line 90
    if-eqz p1, :cond_8

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p0, p1}, Lׅ/er0;->В(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_7
    const p1, 0x7f0d0096

    .line 105
    .line 106
    .line 107
    if-ne p2, p1, :cond_8

    .line 108
    .line 109
    iget-object p1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->b:Lׅ/ar0;

    .line 110
    .line 111
    if-eqz p1, :cond_8

    .line 112
    .line 113
    check-cast p5, Lׅ/z22;

    .line 114
    .line 115
    invoke-virtual {p0, p1, p5}, Lcom/auris/audioplayer/data/external/BrowserService;->K(Lׅ/ar0;Lׅ/z22;)V

    .line 116
    .line 117
    .line 118
    const/4 p1, 0x0

    .line 119
    iput-object p1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->b:Lׅ/ar0;

    .line 120
    .line 121
    :cond_8
    return-void
.end method

.method public final onCreate()V
    .locals 6

    .line 1
    invoke-super {p0}, Lׅ/er0;->onCreate()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/auris/audioplayer/Application;

    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->с(Landroid/app/Service;Ljava/lang/Class;)Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auris/audioplayer/Application;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v1, "bad application="

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "BrowserService"

    .line 33
    .line 34
    invoke-static {v1, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    const v1, 0x7f0e005d

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroid/content/Context;->setTheme(I)V

    .line 42
    .line 43
    .line 44
    const-string v1, "RestLibrary"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lׅ/mg1;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    iput-object v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 55
    .line 56
    const-string v1, "__RestProvider"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/auris/audioplayer/rest/RestProvider;

    .line 63
    .line 64
    iput-object v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->O:Lcom/auris/audioplayer/rest/RestProvider;

    .line 65
    .line 66
    const v1, 0x7f0d015b

    .line 67
    .line 68
    .line 69
    invoke-static {p0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iput-object v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->о:Lcom/auris/widget/MsgBus;

    .line 74
    .line 75
    const v1, 0x7f0d015c

    .line 76
    .line 77
    .line 78
    invoke-static {p0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->o:Lcom/auris/widget/MsgBus;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 85
    .line 86
    iget-object v1, v1, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iput-object v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->С:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    iput v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->C:I

    .line 99
    .line 100
    new-instance v1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    const-string v2, "android.resource://"

    .line 103
    .line 104
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v2, "/drawable/shuffle_rounded_48dp_colored"

    .line 115
    .line 116
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 124
    .line 125
    .line 126
    iget-object v0, v0, Lcom/auris/widget/app/BasePowerWidgetApplication;->A:Lׅ/lx1;

    .line 127
    .line 128
    iget-object v0, v0, Lׅ/lx1;->y:Lׅ/ix1;

    .line 129
    .line 130
    check-cast v0, Lׅ/kx1;

    .line 131
    .line 132
    const v1, 0x7f0d0033

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v1}, Lׅ/kx1;->B(I)Lcom/auris/widget/StateBus;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->p:Lcom/auris/widget/StateBus;

    .line 140
    .line 141
    new-instance v0, Lׅ/yh;

    .line 142
    .line 143
    invoke-direct {v0, p0}, Lׅ/f51;-><init>(Landroid/content/Context;)V

    .line 144
    .line 145
    .line 146
    iput-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->р:Lׅ/yh;

    .line 147
    .line 148
    const/4 v1, 0x1

    .line 149
    invoke-virtual {v0, v1}, Lׅ/f51;->В(Z)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->о:Lcom/auris/widget/MsgBus;

    .line 153
    .line 154
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->p:Lcom/auris/widget/StateBus;

    .line 158
    .line 159
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->o:Lcom/auris/widget/MsgBus;

    .line 167
    .line 168
    const v1, 0x7f0d0331

    .line 169
    .line 170
    .line 171
    const-string v2, "__unknown__"

    .line 172
    .line 173
    const/4 v3, 0x0

    .line 174
    invoke-interface {v0, v1, v3, v3, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->о:Lcom/auris/widget/MsgBus;

    .line 178
    .line 179
    const v1, 0x7f0d0310

    .line 180
    .line 181
    .line 182
    const/4 v2, 0x0

    .line 183
    invoke-interface {v0, v1, v3, v3, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->p:Lcom/auris/widget/StateBus;

    .line 187
    .line 188
    const v1, 0x7f0d0315

    .line 189
    .line 190
    .line 191
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Lׅ/kt0;

    .line 196
    .line 197
    invoke-virtual {v0}, Lׅ/kt0;->В()Lׅ/ft0;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    iget-object v0, v0, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v0, Lׅ/zs0;

    .line 204
    .line 205
    iget-object v0, v0, Lׅ/zs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 206
    .line 207
    if-eqz v0, :cond_2

    .line 208
    .line 209
    iget-object v1, p0, Lׅ/er0;->Р:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 210
    .line 211
    if-nez v1, :cond_1

    .line 212
    .line 213
    iput-object v0, p0, Lׅ/er0;->Р:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 214
    .line 215
    iget-object v1, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 216
    .line 217
    iget-object v2, v1, Lׅ/s11;->y:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v2, Lׅ/er0;

    .line 220
    .line 221
    iget-object v2, v2, Lׅ/er0;->H:Lׅ/x8;

    .line 222
    .line 223
    new-instance v3, Lׅ/kk2;

    .line 224
    .line 225
    const/16 v4, 0xd

    .line 226
    .line 227
    const/4 v5, 0x0

    .line 228
    invoke-direct {v3, v1, v0, v4, v5}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v2, v3}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 236
    .line 237
    const-string v1, "The session token has already been set"

    .line 238
    .line 239
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    throw v0

    .line 243
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 244
    .line 245
    const-string v1, "Session token may not be null"

    .line 246
    .line 247
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw v0

    .line 251
    :cond_3
    new-instance v0, Ljava/lang/AssertionError;

    .line 252
    .line 253
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 254
    .line 255
    .line 256
    throw v0
.end method

.method public final onDestroy()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->о:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->p:Lcom/auris/widget/StateBus;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->р:Lׅ/yh;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/f51;->B()V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->о:Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    const v3, 0x7f0d0333

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v3, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->o:Lcom/auris/widget/MsgBus;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    const v3, 0x7f0d0332

    .line 41
    .line 42
    .line 43
    invoke-interface {v0, v3, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    invoke-super {p0}, Lׅ/er0;->onDestroy()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final x(Landroid/database/Cursor;ILandroid/net/Uri$Builder;Ljava/lang/String;Lׅ/f22;Landroid/net/Uri;ILandroid/os/Bundle;I[ILandroid/os/Parcel;)Landroid/support/v4/media/MediaBrowserCompat$MediaItem;
    .locals 10

    .line 1
    move-object/from16 v1, p11

    .line 2
    .line 3
    add-int/lit8 v2, p2, 0x1

    .line 4
    .line 5
    invoke-interface/range {p1 .. p2}, Landroid/database/Cursor;->getLong(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide v3

    .line 9
    add-int/lit8 v5, p2, 0x2

    .line 10
    .line 11
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    add-int/lit8 v6, p2, 0x3

    .line 16
    .line 17
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    add-int/lit8 v7, p2, 0x4

    .line 22
    .line 23
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    add-int/lit8 p2, p2, 0x5

    .line 28
    .line 29
    invoke-interface {p1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v7

    .line 33
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 34
    .line 35
    .line 36
    move-result-wide p1

    .line 37
    if-eqz p4, :cond_0

    .line 38
    .line 39
    invoke-virtual/range {p3 .. p4}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v9, v3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 48
    .line 49
    .line 50
    :cond_0
    invoke-virtual {p3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-virtual {p0, p3}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    iput-object p3, p5, Lׅ/f22;->A:Ljava/lang/Object;

    .line 63
    .line 64
    iput-object v2, p5, Lׅ/f22;->X:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object v5, p5, Lׅ/f22;->x:Ljava/lang/Object;

    .line 67
    .line 68
    const/4 p3, 0x2

    .line 69
    move/from16 v2, p9

    .line 70
    .line 71
    if-eq v2, p3, :cond_1

    .line 72
    .line 73
    iput-object v6, p5, Lׅ/f22;->y:Ljava/lang/Object;

    .line 74
    .line 75
    :cond_1
    if-eqz p6, :cond_3

    .line 76
    .line 77
    invoke-virtual/range {p6 .. p6}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {p3, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-nez p1, :cond_2

    .line 94
    .line 95
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 96
    .line 97
    .line 98
    move-result-wide v2

    .line 99
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    :cond_2
    const-string p3, "up_at"

    .line 104
    .line 105
    invoke-virtual {p2, p3, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p5, Lׅ/f22;->H:Ljava/lang/Object;

    .line 114
    .line 115
    :cond_3
    move-object/from16 p1, p8

    .line 116
    .line 117
    iput-object p1, p5, Lׅ/f22;->Р:Ljava/lang/Object;

    .line 118
    .line 119
    new-instance p1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 120
    .line 121
    invoke-virtual {p5}, Lׅ/f22;->В()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    move/from16 p3, p7

    .line 126
    .line 127
    invoke-direct {p1, p2, p3}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V

    .line 128
    .line 129
    .line 130
    const/4 p2, 0x0

    .line 131
    invoke-virtual {v1, p2}, Landroid/os/Parcel;->setDataSize(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1, p1, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Landroid/os/Parcel;->dataSize()I

    .line 138
    .line 139
    .line 140
    move-result p3

    .line 141
    aget v0, p10, p2

    .line 142
    .line 143
    sub-int/2addr v0, p3

    .line 144
    aput v0, p10, p2

    .line 145
    .line 146
    add-int/lit8 v0, v0, -0x8

    .line 147
    .line 148
    aput v0, p10, p2

    .line 149
    .line 150
    if-gtz v0, :cond_4

    .line 151
    .line 152
    const/4 p1, 0x0

    .line 153
    :cond_4
    return-object p1
.end method

.method public final y(Landroid/net/Uri;Lׅ/ci1;Landroid/net/Uri$Builder;Lׅ/f22;Ljava/lang/String;Landroid/net/Uri;ILjava/util/ArrayList;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    invoke-interface {v0}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    move-object v3, v2

    .line 13
    invoke-interface {v0}, Lׅ/ci1;->C0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    move-object v4, v3

    .line 18
    invoke-interface {v0}, Lׅ/ci1;->m0()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    instance-of v5, v0, Lׅ/bi1;

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Lׅ/ci1;->y0()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {v0}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    :goto_0
    instance-of v6, v0, Lׅ/qg1;

    .line 36
    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    check-cast v0, Lׅ/qg1;

    .line 40
    .line 41
    invoke-interface {v0}, Lׅ/qg1;->Q()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_1
    move-object/from16 v21, v5

    .line 46
    .line 47
    move-object v5, v0

    .line 48
    move-object v0, v4

    .line 49
    move-object/from16 v4, v21

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    const-string v0, "NULL"

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :goto_2
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 60
    .line 61
    .line 62
    move-result-object v20

    .line 63
    const v0, 0x7a120

    .line 64
    .line 65
    .line 66
    filled-new-array {v0}, [I

    .line 67
    .line 68
    .line 69
    move-result-object v19

    .line 70
    move-object/from16 v1, p0

    .line 71
    .line 72
    :try_start_0
    iget-object v6, v1, Lcom/auris/audioplayer/data/external/BrowserService;->O:Lcom/auris/audioplayer/rest/RestProvider;

    .line 73
    .line 74
    const/4 v11, 0x0

    .line 75
    const/4 v12, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v10, 0x0

    .line 78
    move-object/from16 v7, p1

    .line 79
    .line 80
    invoke-virtual/range {v6 .. v12}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 81
    .line 82
    .line 83
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 84
    if-eqz v10, :cond_3

    .line 85
    .line 86
    :goto_3
    :try_start_1
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    const/4 v11, 0x0

    .line 93
    const/16 v17, 0x0

    .line 94
    .line 95
    move-object/from16 v12, p3

    .line 96
    .line 97
    move-object/from16 v14, p4

    .line 98
    .line 99
    move-object/from16 v13, p5

    .line 100
    .line 101
    move-object/from16 v15, p6

    .line 102
    .line 103
    move/from16 v16, p7

    .line 104
    .line 105
    move/from16 v18, p9

    .line 106
    .line 107
    move-object v9, v1

    .line 108
    invoke-virtual/range {v9 .. v20}, Lcom/auris/audioplayer/data/external/BrowserService;->x(Landroid/database/Cursor;ILandroid/net/Uri$Builder;Ljava/lang/String;Lׅ/f22;Landroid/net/Uri;ILandroid/os/Bundle;I[ILandroid/os/Parcel;)Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-nez v0, :cond_2

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_2
    move-object/from16 v1, p8

    .line 116
    .line 117
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    .line 119
    .line 120
    move-object/from16 v1, p0

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :catchall_0
    move-exception v0

    .line 124
    move-object v1, v0

    .line 125
    :try_start_2
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :catchall_1
    move-exception v0

    .line 130
    :try_start_3
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    :goto_4
    throw v1

    .line 134
    :catchall_2
    move-exception v0

    .line 135
    goto :goto_6

    .line 136
    :cond_3
    :goto_5
    if-eqz v10, :cond_4

    .line 137
    .line 138
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 139
    .line 140
    .line 141
    :cond_4
    invoke-virtual/range {v20 .. v20}, Landroid/os/Parcel;->recycle()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :goto_6
    :try_start_4
    const-string v1, "BrowserService"

    .line 146
    .line 147
    new-instance v2, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    const-string v3, "uri="

    .line 153
    .line 154
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    move-object/from16 v7, p1

    .line 158
    .line 159
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 167
    .line 168
    .line 169
    invoke-virtual/range {v20 .. v20}, Landroid/os/Parcel;->recycle()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :catchall_3
    move-exception v0

    .line 174
    invoke-virtual/range {v20 .. v20}, Landroid/os/Parcel;->recycle()V

    .line 175
    .line 176
    .line 177
    throw v0
.end method

.method public final А(Ljava/lang/String;Lׅ/ar0;)V
    .locals 11

    .line 1
    const-string v4, ""

    .line 2
    .line 3
    const-string v5, "BrowserService"

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/s11;->P()Lׅ/gt0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/gt0;->В:Lׅ/it0;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/it0;->В:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const-string v8, "gearhead"

    .line 22
    .line 23
    invoke-virtual {v0, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    if-eqz v8, :cond_0

    .line 28
    .line 29
    const/4 v7, 0x2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v8, "googlequicksearch"

    .line 32
    .line 33
    invoke-virtual {v0, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    :cond_1
    :goto_0
    const/4 v9, 0x0

    .line 41
    :try_start_0
    iget-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/s11;->Р()Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    move-object v8, v0

    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    invoke-static {v5, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    .line 52
    .line 53
    move-object v8, v9

    .line 54
    :goto_1
    const/16 v0, 0x40

    .line 55
    .line 56
    if-eqz v8, :cond_2

    .line 57
    .line 58
    const-string v10, "com.google.android.gms.car.media.BrowserIconSize"

    .line 59
    .line 60
    invoke-virtual {v8, v10, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    mul-int/lit8 v0, v0, 0x2

    .line 65
    .line 66
    :cond_2
    const-string v6, "_recents_"

    .line 67
    .line 68
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_5

    .line 73
    .line 74
    :try_start_1
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->p:Lcom/auris/widget/StateBus;

    .line 75
    .line 76
    const v2, 0x7f0d00a2

    .line 77
    .line 78
    .line 79
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lׅ/z22;

    .line 84
    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    invoke-virtual {p0, p2, v0}, Lcom/auris/audioplayer/data/external/BrowserService;->K(Lׅ/ar0;Lׅ/z22;)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_4

    .line 91
    .line 92
    :catchall_1
    move-exception v0

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    invoke-virtual {p2}, Lׅ/ar0;->В()V

    .line 95
    .line 96
    .line 97
    iput-object p2, p0, Lcom/auris/audioplayer/data/external/BrowserService;->b:Lׅ/ar0;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->a:Landroid/os/Handler;

    .line 100
    .line 101
    new-instance v2, Lׅ/ka;

    .line 102
    .line 103
    const/4 v6, 0x2

    .line 104
    invoke-direct {v2, p0, v6, p2}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    const-wide/16 v6, 0x1388

    .line 108
    .line 109
    invoke-virtual {v0, v2, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    .line 111
    .line 112
    goto/16 :goto_4

    .line 113
    .line 114
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    move-object v4, v0

    .line 121
    :cond_4
    invoke-static {v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, v9}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_4

    .line 128
    .line 129
    :cond_5
    const-string v4, "_tabs_"

    .line 130
    .line 131
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-eqz v4, :cond_6

    .line 136
    .line 137
    invoke-virtual {p2}, Lׅ/ar0;->В()V

    .line 138
    .line 139
    .line 140
    new-instance v2, Lׅ/zh;

    .line 141
    .line 142
    invoke-direct {v2, p0, v0, p2, v8}, Lׅ/zh;-><init>(Lcom/auris/audioplayer/data/external/BrowserService;ILׅ/ar0;Landroid/os/Bundle;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 146
    .line 147
    .line 148
    goto/16 :goto_4

    .line 149
    .line 150
    :cond_6
    const-string v4, "_old_auto_"

    .line 151
    .line 152
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    if-eqz v4, :cond_7

    .line 157
    .line 158
    invoke-virtual {p2}, Lׅ/ar0;->В()V

    .line 159
    .line 160
    .line 161
    move v2, v0

    .line 162
    new-instance v0, Lׅ/ai;

    .line 163
    .line 164
    const/4 v5, 0x0

    .line 165
    move-object v1, p0

    .line 166
    move-object v3, p2

    .line 167
    move v4, v7

    .line 168
    invoke-direct/range {v0 .. v5}, Lׅ/ai;-><init>(Lcom/auris/audioplayer/data/external/BrowserService;ILׅ/ar0;II)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 172
    .line 173
    .line 174
    goto/16 :goto_4

    .line 175
    .line 176
    :cond_7
    move v5, v0

    .line 177
    move v4, v7

    .line 178
    const-string v0, "/"

    .line 179
    .line 180
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-eqz v1, :cond_8

    .line 185
    .line 186
    invoke-virtual {p2}, Lׅ/ar0;->В()V

    .line 187
    .line 188
    .line 189
    new-instance v0, Lׅ/ai;

    .line 190
    .line 191
    move v2, v5

    .line 192
    const/4 v5, 0x1

    .line 193
    move-object v1, p0

    .line 194
    move-object v3, p2

    .line 195
    invoke-direct/range {v0 .. v5}, Lׅ/ai;-><init>(Lcom/auris/audioplayer/data/external/BrowserService;ILׅ/ar0;II)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 199
    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_8
    :try_start_2
    invoke-static {p1}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-eqz v3, :cond_9

    .line 207
    .line 208
    move-object v0, p1

    .line 209
    goto :goto_3

    .line 210
    :cond_9
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_a

    .line 215
    .line 216
    iget-object v0, p0, Lcom/auris/audioplayer/data/external/BrowserService;->С:Ljava/lang/String;

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    iget-object v3, p0, Lcom/auris/audioplayer/data/external/BrowserService;->С:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    :goto_3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    if-eqz v0, :cond_b

    .line 241
    .line 242
    iget-object v2, p0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    invoke-static {v2, v3}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    invoke-static {v3}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    if-eqz v3, :cond_b

    .line 260
    .line 261
    if-eqz v2, :cond_b

    .line 262
    .line 263
    instance-of v6, v2, Lׅ/ci1;

    .line 264
    .line 265
    if-eqz v6, :cond_b

    .line 266
    .line 267
    instance-of v6, v2, Lׅ/mg1;

    .line 268
    .line 269
    if-nez v6, :cond_b

    .line 270
    .line 271
    invoke-virtual {p2}, Lׅ/ar0;->В()V

    .line 272
    .line 273
    .line 274
    move v7, v4

    .line 275
    move-object v4, v0

    .line 276
    new-instance v0, Lׅ/bi;

    .line 277
    .line 278
    move-object v1, p0

    .line 279
    move-object v6, p2

    .line 280
    invoke-direct/range {v0 .. v8}, Lׅ/bi;-><init>(Lcom/auris/audioplayer/data/external/BrowserService;Lׅ/lf1;Lׅ/aj1;Landroid/net/Uri;ILׅ/ar0;ILandroid/os/Bundle;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 284
    .line 285
    .line 286
    goto :goto_4

    .line 287
    :cond_b
    invoke-virtual {p2, v9}, Lׅ/ar0;->A(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 288
    .line 289
    .line 290
    goto :goto_4

    .line 291
    :catchall_2
    invoke-virtual {p2, v9}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    :goto_4
    return-void
.end method

.method public final К(ILׅ/ar0;IZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v9, 0x0

    .line 4
    const/4 v10, 0x1

    .line 5
    const/4 v1, 0x2

    .line 6
    move/from16 v2, p3

    .line 7
    .line 8
    if-ne v2, v1, :cond_0

    .line 9
    .line 10
    const/4 v11, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v11, 0x0

    .line 13
    :goto_0
    new-instance v3, Landroid/graphics/Canvas;

    .line 14
    .line 15
    invoke-direct {v3}, Landroid/graphics/Canvas;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v2, Lׅ/b40;->H0:Lׅ/ti0;

    .line 19
    .line 20
    iget v12, v2, Lׅ/qg0;->А:I

    .line 21
    .line 22
    iget-object v2, v0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 23
    .line 24
    iget-object v2, v2, Lׅ/mg1;->k:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lׅ/gi1;

    .line 31
    .line 32
    iget-object v13, v2, Lׅ/gi1;->В:[Lׅ/fi1;

    .line 33
    .line 34
    sget-object v2, Lׅ/ma1;->В:[I

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 37
    .line 38
    .line 39
    move-result-object v14

    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v6, Lׅ/f22;

    .line 46
    .line 47
    const/4 v2, 0x3

    .line 48
    invoke-direct {v6, v2}, Lׅ/f22;-><init>(I)V

    .line 49
    .line 50
    .line 51
    sget-object v2, Lׅ/b40;->q1:Lׅ/xu1;

    .line 52
    .line 53
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 54
    .line 55
    new-instance v15, Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 61
    .line 62
    invoke-virtual {v15, v4, v10}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    const/4 v1, 0x1

    .line 69
    :goto_1
    const-string v2, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 70
    .line 71
    invoke-virtual {v15, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    iget-object v1, v0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 75
    .line 76
    invoke-virtual {v1}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    sget-object v1, Lׅ/b40;->r1:Lׅ/xu1;

    .line 85
    .line 86
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 87
    .line 88
    const v7, 0x7f0808ce

    .line 89
    .line 90
    .line 91
    const/4 v8, 0x0

    .line 92
    move-object v4, v5

    .line 93
    move v5, v1

    .line 94
    move-object v1, v3

    .line 95
    move-object v3, v6

    .line 96
    move-object v6, v4

    .line 97
    move/from16 v4, p1

    .line 98
    .line 99
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/data/external/BrowserService;->X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/f22;IZLjava/util/ArrayList;IZ)V

    .line 100
    .line 101
    .line 102
    move-object v5, v6

    .line 103
    move-object v6, v3

    .line 104
    move-object v3, v1

    .line 105
    if-eqz v11, :cond_4

    .line 106
    .line 107
    if-nez p4, :cond_4

    .line 108
    .line 109
    and-int/lit16 v1, v12, 0x4000

    .line 110
    .line 111
    if-eqz v1, :cond_2

    .line 112
    .line 113
    iget-object v1, v0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 114
    .line 115
    invoke-virtual {v1}, Lׅ/mg1;->getRecentlyAdded()Lׅ/yi1;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    const/4 v7, 0x0

    .line 120
    move/from16 v2, p1

    .line 121
    .line 122
    move-object v4, v14

    .line 123
    move-object v8, v15

    .line 124
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/data/external/BrowserService;->Х(Lׅ/th1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/f22;ZLandroid/os/Bundle;)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    move-object v4, v14

    .line 129
    move-object v8, v15

    .line 130
    :goto_2
    and-int/lit16 v1, v12, 0x1000

    .line 131
    .line 132
    if-eqz v1, :cond_3

    .line 133
    .line 134
    iget-object v1, v0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 135
    .line 136
    invoke-virtual {v1}, Lׅ/mg1;->getRecentlyPlayed()Lׅ/zi1;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const/4 v7, 0x0

    .line 141
    move/from16 v2, p1

    .line 142
    .line 143
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/data/external/BrowserService;->Х(Lׅ/th1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/f22;ZLandroid/os/Bundle;)V

    .line 144
    .line 145
    .line 146
    :cond_3
    and-int/lit16 v1, v12, 0x200

    .line 147
    .line 148
    if-eqz v1, :cond_5

    .line 149
    .line 150
    iget-object v1, v0, Lcom/auris/audioplayer/data/external/BrowserService;->О:Lׅ/mg1;

    .line 151
    .line 152
    invoke-virtual {v1}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    const/4 v7, 0x0

    .line 157
    move/from16 v2, p1

    .line 158
    .line 159
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/data/external/BrowserService;->Х(Lׅ/th1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/f22;ZLandroid/os/Bundle;)V

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_4
    move-object v4, v14

    .line 164
    move-object v8, v15

    .line 165
    :cond_5
    :goto_3
    array-length v1, v13

    .line 166
    if-ge v9, v1, :cond_8

    .line 167
    .line 168
    aget-object v1, v13, v9

    .line 169
    .line 170
    if-nez p4, :cond_6

    .line 171
    .line 172
    iget v2, v1, Lׅ/fi1;->В:I

    .line 173
    .line 174
    const/16 v3, 0xe

    .line 175
    .line 176
    if-eq v2, v3, :cond_7

    .line 177
    .line 178
    const/16 v3, 0xc

    .line 179
    .line 180
    if-eq v2, v3, :cond_7

    .line 181
    .line 182
    const/16 v3, 0x9

    .line 183
    .line 184
    if-ne v2, v3, :cond_6

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_6
    iget v2, v1, Lׅ/fi1;->B:I

    .line 188
    .line 189
    and-int/2addr v2, v12

    .line 190
    if-eqz v2, :cond_7

    .line 191
    .line 192
    iget-object v1, v1, Lׅ/fi1;->А:Ljava/util/function/Supplier;

    .line 193
    .line 194
    invoke-interface {v1}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    check-cast v1, Lׅ/th1;

    .line 199
    .line 200
    invoke-interface {v1}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    iput-object v2, v6, Lׅ/f22;->A:Ljava/lang/Object;

    .line 213
    .line 214
    invoke-interface {v1}, Lׅ/lf1;->F0()I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    iput-object v1, v6, Lׅ/f22;->X:Ljava/lang/Object;

    .line 223
    .line 224
    iput-object v8, v6, Lׅ/f22;->Р:Ljava/lang/Object;

    .line 225
    .line 226
    new-instance v1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 227
    .line 228
    invoke-virtual {v6}, Lׅ/f22;->В()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-direct {v1, v2, v10}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    :cond_7
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_8
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 242
    .line 243
    .line 244
    new-instance v1, Lׅ/xh;

    .line 245
    .line 246
    const/4 v2, 0x0

    .line 247
    move-object/from16 v3, p2

    .line 248
    .line 249
    invoke-direct {v1, v3, v5, v2}, Lׅ/xh;-><init>(Lׅ/ar0;Ljava/util/ArrayList;I)V

    .line 250
    .line 251
    .line 252
    iget-object v2, v0, Lcom/auris/audioplayer/data/external/BrowserService;->a:Landroid/os/Handler;

    .line 253
    .line 254
    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 255
    .line 256
    .line 257
    return-void
.end method

.method public final Н(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/auris/audioplayer/data/external/BrowserService;->C:I

    .line 8
    .line 9
    if-gt v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_1
    :goto_0
    const-string p1, "/"

    .line 18
    .line 19
    return-object p1
.end method

.method public final Х(Lׅ/th1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/f22;ZLandroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lׅ/lf1;->F0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p6, Lׅ/f22;->X:Ljava/lang/Object;

    .line 10
    .line 11
    if-eqz p7, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lׅ/th1;->z()I

    .line 14
    .line 15
    .line 16
    move-result p7

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p4, p7, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 19
    .line 20
    .line 21
    move-result p4

    .line 22
    invoke-virtual {p0, p3, p2, p4}, Lcom/auris/audioplayer/data/external/BrowserService;->у(Landroid/graphics/Canvas;II)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iput-object p2, p6, Lׅ/f22;->K:Ljava/lang/Object;

    .line 27
    .line 28
    :cond_0
    invoke-interface {p1}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p6, Lׅ/f22;->A:Ljava/lang/Object;

    .line 41
    .line 42
    iput-object p8, p6, Lׅ/f22;->Р:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance p1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 45
    .line 46
    invoke-virtual {p6}, Lׅ/f22;->В()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const/4 p3, 0x1

    .line 51
    invoke-direct {p1, p2, p3}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final у(Landroid/graphics/Canvas;II)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p0, p3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    if-nez p3, :cond_1

    .line 10
    .line 11
    :goto_0
    return-object v0

    .line 12
    :cond_1
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    invoke-static {p2, p2, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {p3, v2}, Landroid/graphics/drawable/Drawable;->setFilterBitmap(Z)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {p3, v2, v2, p2, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    const-string p2, "BrowserService"

    .line 38
    .line 39
    const-string p3, ""

    .line 40
    .line 41
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 42
    .line 43
    .line 44
    return-object v0
.end method
