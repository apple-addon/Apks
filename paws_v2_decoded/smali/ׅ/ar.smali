.class public final Lׅ/ar;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/t;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lׅ/hd;

.field public final B:Lׅ/v8;

.field public final H:[Ljava/lang/String;

.field public final K:Landroid/content/Context;

.field public final P:Lׅ/e;

.field public final X:Lcom/maxmpz/audioplayer/rest/RestProvider;

.field public final x:Lׅ/bf1;

.field public final y:Lcom/maxmpz/widget/MsgBus;

.field public final Р:Lׅ/j;

.field public р:Lׅ/jq;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v1, v0, [Ljava/lang/String;

    .line 6
    .line 7
    iput-object v1, p0, Lׅ/ar;->H:[Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 14
    .line 15
    const-string v2, "__Executors"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lׅ/e10;

    .line 22
    .line 23
    const-string v3, "__RestProvider"

    .line 24
    .line 25
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 30
    .line 31
    iput-object v3, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 32
    .line 33
    const-string v3, "RestLibrary"

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lׅ/bf1;

    .line 40
    .line 41
    iput-object v3, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 42
    .line 43
    invoke-virtual {v2}, Lׅ/e10;->B()Lׅ/hd;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v2, p0, Lׅ/ar;->A:Lׅ/hd;

    .line 48
    .line 49
    new-instance v3, Lׅ/v8;

    .line 50
    .line 51
    iget-object v2, v2, Lׅ/jd;->B:Lׅ/fd;

    .line 52
    .line 53
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v4, 0x4

    .line 58
    invoke-direct {v3, p0, v2, v4}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 59
    .line 60
    .line 61
    iput-object v3, p0, Lׅ/ar;->B:Lׅ/v8;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v2, "__AAProvider"

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Lׅ/i;

    .line 74
    .line 75
    if-eqz v1, :cond_0

    .line 76
    .line 77
    new-instance v2, Lׅ/j;

    .line 78
    .line 79
    invoke-direct {v2, v1}, Lׅ/j;-><init>(Lׅ/i;)V

    .line 80
    .line 81
    .line 82
    iput-object v2, p0, Lׅ/ar;->Р:Lׅ/j;

    .line 83
    .line 84
    new-instance v2, Lׅ/e;

    .line 85
    .line 86
    invoke-direct {v2, p0, v1, v3, v0}, Lׅ/e;-><init>(Lׅ/t;Lׅ/i;Landroid/os/Handler;I)V

    .line 87
    .line 88
    .line 89
    iput-object v2, p0, Lׅ/ar;->P:Lׅ/e;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 v0, 0x0

    .line 93
    iput-object v0, p0, Lׅ/ar;->Р:Lׅ/j;

    .line 94
    .line 95
    iput-object v0, p0, Lׅ/ar;->P:Lׅ/e;

    .line 96
    .line 97
    :goto_0
    const v0, 0x7f0d0037

    .line 98
    .line 99
    .line 100
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Lׅ/ar;->y:Lcom/maxmpz/widget/MsgBus;

    .line 105
    .line 106
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public static В(Lׅ/ar;Lׅ/de1;)V
    .locals 11

    .line 1
    iget-wide v0, p1, Lׅ/de1;->В:J

    .line 2
    .line 3
    iget-object v2, p1, Lׅ/de1;->А:Ljava/lang/String;

    .line 4
    .line 5
    iget p1, p1, Lׅ/de1;->B:I

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v5, v0, v3

    .line 10
    .line 11
    if-eqz v5, :cond_9

    .line 12
    .line 13
    invoke-static {p1}, Lׅ/cz0;->y(I)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    new-instance v7, Landroid/content/ContentValues;

    .line 22
    .line 23
    invoke-direct {v7}, Landroid/content/ContentValues;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 27
    .line 28
    iget-object v3, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 29
    .line 30
    invoke-virtual {v3}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v3, v5}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/4 v3, 0x1

    .line 55
    new-array v6, v3, [J

    .line 56
    .line 57
    const/4 v10, 0x0

    .line 58
    aput-wide v0, v6, v10

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    const/16 v9, 0x18

    .line 62
    .line 63
    invoke-direct/range {v4 .. v9}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v1, 0x0

    .line 71
    if-nez v0, :cond_1

    .line 72
    .line 73
    const-string v0, "__num_bind_devices"

    .line 74
    .line 75
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v7, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 80
    .line 81
    .line 82
    const-string v0, "__device_0"

    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {v7, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 89
    .line 90
    .line 91
    const-string p1, "__device_address_0"

    .line 92
    .line 93
    invoke-virtual {v7, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string p1, "__device_name_0"

    .line 97
    .line 98
    invoke-virtual {v7, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string p1, "__bind_to_device_0"

    .line 102
    .line 103
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-virtual {v7, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    if-eqz p1, :cond_7

    .line 110
    .line 111
    if-eq p1, v3, :cond_6

    .line 112
    .line 113
    const/4 v0, 0x2

    .line 114
    if-eq p1, v0, :cond_5

    .line 115
    .line 116
    const/4 v0, 0x3

    .line 117
    if-eq p1, v0, :cond_4

    .line 118
    .line 119
    const/4 v0, 0x4

    .line 120
    if-eq p1, v0, :cond_3

    .line 121
    .line 122
    const/4 v0, 0x5

    .line 123
    if-eq p1, v0, :cond_2

    .line 124
    .line 125
    move-object p1, v1

    .line 126
    goto :goto_0

    .line 127
    :cond_2
    const-string p1, "bind_to_cc"

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_3
    const-string p1, "bind_to_other"

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_4
    const-string p1, "bind_to_usb"

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_5
    const-string p1, "bind_to_bt"

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_6
    const-string p1, "bind_to_speaker"

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_7
    const-string p1, "bind_to_wired"

    .line 143
    .line 144
    :goto_0
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_8

    .line 149
    .line 150
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v7, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 155
    .line 156
    .line 157
    :cond_8
    :goto_1
    new-instance p1, Lׅ/s71;

    .line 158
    .line 159
    const-string v0, "eq_preset_song_bind_data"

    .line 160
    .line 161
    invoke-direct {p1, v10, v1, v0}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iput-object p1, v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 165
    .line 166
    invoke-virtual {p0, v4, v10}, Lׅ/ar;->Р(Ljava/lang/Object;Z)Z

    .line 167
    .line 168
    .line 169
    :cond_9
    :goto_2
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;Z)V
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/ii1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lׅ/ii1;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 8
    .line 9
    instance-of v0, p1, Lׅ/rf1;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    move-object p2, p1

    .line 21
    check-cast p2, Lׅ/rf1;

    .line 22
    .line 23
    invoke-interface {p2}, Lׅ/rf1;->t()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p2, p1

    .line 28
    check-cast p2, Lׅ/rf1;

    .line 29
    .line 30
    invoke-interface {p2}, Lׅ/rf1;->G0()V

    .line 31
    .line 32
    .line 33
    :goto_0
    sget-object p2, Lׅ/a20;->Н:Lׅ/a20;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p2, v0}, Lׅ/m30;->c(Z)V

    .line 37
    .line 38
    .line 39
    iget-object p2, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 40
    .line 41
    const v1, 0x7f0d015b

    .line 42
    .line 43
    .line 44
    invoke-static {p2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const v1, 0x7f0d0049

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, v1, v0, v0, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public final B(Ljava/lang/Object;Z)V
    .locals 5

    .line 1
    instance-of v0, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 8
    .line 9
    iget-object v1, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 12
    .line 13
    invoke-virtual {v2, v1}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    iget-object v4, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 24
    .line 25
    invoke-virtual {v4, v1, v3}, Lcom/maxmpz/audioplayer/rest/RestProvider;->insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v3, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 30
    .line 31
    iget-object v4, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 32
    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v3, v4, v2, p1, v1}, Lׅ/uy1;->Х(Landroid/content/Context;Lׅ/ae1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Landroid/net/Uri;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    if-nez p2, :cond_1

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    const-string p1, "arg1"

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    const-string v1, "arg2"

    .line 52
    .line 53
    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    const v0, 0x7f0d015b

    .line 58
    .line 59
    .line 60
    invoke-static {v4, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f0d0049

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1, p1, p2, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method

.method public final H(IILjava/lang/Object;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroid/content/ContentValues;

    .line 20
    .line 21
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "folder_files.played_times"

    .line 25
    .line 26
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v2, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 36
    .line 37
    .line 38
    const-string v3, "folder_files.total_played_times"

    .line 39
    .line 40
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 45
    .line 46
    .line 47
    const-string v3, "folder_files.played_fully_at"

    .line 48
    .line 49
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 54
    .line 55
    .line 56
    const v3, 0x7f0d0049

    .line 57
    .line 58
    .line 59
    const v5, 0x7f0d015b

    .line 60
    .line 61
    .line 62
    iget-object v6, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 63
    .line 64
    iget-object v7, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 65
    .line 66
    if-eqz p3, :cond_1

    .line 67
    .line 68
    invoke-virtual {p0, p3}, Lׅ/ar;->p(Ljava/lang/Object;)Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    iget-wide p1, p1, Lcom/maxmpz/widget/player/data/IdAndPath;->B:J

    .line 75
    .line 76
    const-wide/16 v8, 0x0

    .line 77
    .line 78
    cmp-long p3, p1, v8

    .line 79
    .line 80
    if-eqz p3, :cond_2

    .line 81
    .line 82
    const-wide/16 v8, -0x2

    .line 83
    .line 84
    cmp-long p3, p1, v8

    .line 85
    .line 86
    if-nez p3, :cond_0

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    filled-new-array {p1}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const-string p2, "_id=?"

    .line 98
    .line 99
    invoke-virtual {v7, v1, v2, p2, p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-lez p1, :cond_2

    .line 104
    .line 105
    invoke-static {v6, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-interface {p1, v3, v4, v4, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_1
    const/4 p3, 0x1

    .line 118
    if-ne p1, p3, :cond_2

    .line 119
    .line 120
    if-ne p2, p3, :cond_2

    .line 121
    .line 122
    const/4 p1, 0x0

    .line 123
    invoke-virtual {v7, v1, v2, p1, p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-lez p2, :cond_2

    .line 128
    .line 129
    invoke-static {v6, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-interface {p2, v3, v4, v4, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    :goto_0
    return-void
.end method

.method public final K()V
    .locals 10

    .line 1
    const v0, 0x7f0d0033

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v2, 0x7f0d00a2

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/m22;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    iget-object v2, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 23
    .line 24
    invoke-virtual {v2}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v2, v2, Lׅ/ue1;->H:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lׅ/xe1;

    .line 35
    .line 36
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    const-string v2, "genre_id"

    .line 41
    .line 42
    filled-new-array {v2}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    iget-wide v2, v0, Lׅ/m22;->В:J

    .line 47
    .line 48
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    filled-new-array {v0}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    const-string v8, "genre_id LIMIT 1"

    .line 57
    .line 58
    const/4 v9, 0x0

    .line 59
    iget-object v3, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 60
    .line 61
    const-string v6, "folder_file_id=?"

    .line 62
    .line 63
    invoke-virtual/range {v3 .. v9}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_1

    .line 68
    .line 69
    :try_start_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    int-to-long v3, v3

    .line 81
    const v5, 0x7f0d015d

    .line 82
    .line 83
    .line 84
    invoke-static {v1, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    const v4, 0x7f0d007d

    .line 93
    .line 94
    .line 95
    invoke-interface {v1, v4, v0, v0, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    move-object v1, v0

    .line 101
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    throw v1

    .line 110
    :cond_1
    :goto_1
    if-eqz v2, :cond_2

    .line 111
    .line 112
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 113
    .line 114
    .line 115
    :cond_2
    :goto_2
    return-void
.end method

.method public final P(JLׅ/r71;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ar;->р:Lׅ/jq;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/jq;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/ar;->р:Lׅ/jq;

    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0, p3}, Lׅ/jq;->B(Lׅ/r71;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v0, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "UPDATE eq_presets SET _data=\'\', updated_at=?, data_blob=? WHERE _id=?"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    const-wide/16 v3, 0x3e8

    .line 36
    .line 37
    div-long/2addr v1, v3

    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-virtual {v0, v3, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 40
    .line 41
    .line 42
    iget v1, p3, Lׅ/iv0;->B:I

    .line 43
    .line 44
    new-array v2, v1, [B

    .line 45
    .line 46
    iget-object p3, p3, Lׅ/iv0;->В:[B

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-static {p3, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 50
    .line 51
    .line 52
    const/4 p3, 0x2

    .line 53
    invoke-virtual {v0, p3, v2}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V

    .line 54
    .line 55
    .line 56
    const/4 p3, 0x3

    .line 57
    invoke-virtual {v0, p3, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    :try_start_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_1
    move-exception p2

    .line 75
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_0
    throw p1
.end method

.method public final X(ZJIILׅ/ah;Ljava/lang/Object;)Z
    .locals 10

    .line 1
    const/4 p4, 0x0

    .line 2
    iget-object v0, p0, Lׅ/ar;->Р:Lׅ/j;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return p4

    .line 7
    :cond_0
    move-object/from16 v9, p7

    .line 8
    .line 9
    check-cast v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, v0, Lׅ/j;->B:Lׅ/i;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    new-array v2, v1, [J

    .line 17
    .line 18
    aput-wide p2, v2, p4

    .line 19
    .line 20
    invoke-virtual {p1, v2, v1, v1}, Lׅ/i;->x([JII)Z

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lׅ/j;->B:Lׅ/i;

    .line 24
    .line 25
    iget v2, v0, Lׅ/j;->В:I

    .line 26
    .line 27
    const/16 v3, 0x20

    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    move-wide v4, p2

    .line 33
    invoke-virtual/range {v1 .. v9}, Lׅ/i;->o(IIJIILׅ/t;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return p4

    .line 37
    :cond_1
    iget-object p1, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 38
    .line 39
    const p2, 0x7f0d015b

    .line 40
    .line 41
    .line 42
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const p2, 0x7f0d0049

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, p2, p4, p4, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const p2, 0x7f0d04e7

    .line 53
    .line 54
    .line 55
    const/4 p3, 0x0

    .line 56
    invoke-interface {p1, p2, p4, p4, p3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return p4
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x7f0d007f

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0d030a

    .line 9
    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    iget-object v4, v0, Lׅ/ar;->K:Landroid/content/Context;

    .line 14
    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    move-object v1, v4

    .line 18
    check-cast v1, Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/app/Activity;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    move-object v4, v1

    .line 29
    :cond_0
    const/4 v9, 0x0

    .line 30
    const/4 v10, 0x0

    .line 31
    const-string v5, "dialogs.AddEqPresetActivity"

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    invoke-static/range {v4 .. v10}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    const v2, 0x7f0d0080

    .line 39
    .line 40
    .line 41
    if-ne v1, v2, :cond_3

    .line 42
    .line 43
    move-object v1, v4

    .line 44
    check-cast v1, Lcom/maxmpz/widget/StateBus;

    .line 45
    .line 46
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/app/Activity;

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    move-object v4, v1

    .line 55
    :cond_2
    const/4 v9, 0x0

    .line 56
    const/4 v10, 0x0

    .line 57
    const-string v5, "dialogs.AddReverbPresetActivity"

    .line 58
    .line 59
    const/4 v7, 0x0

    .line 60
    invoke-static/range {v4 .. v10}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    const v2, 0x7f0d0518

    .line 65
    .line 66
    .line 67
    iget-object v3, v0, Lׅ/ar;->B:Lׅ/v8;

    .line 68
    .line 69
    iget-object v5, v0, Lׅ/ar;->x:Lׅ/bf1;

    .line 70
    .line 71
    const-wide/16 v9, 0x0

    .line 72
    .line 73
    const v7, 0x7f0d0119

    .line 74
    .line 75
    .line 76
    const v11, 0x7f0d0035

    .line 77
    .line 78
    .line 79
    if-ne v1, v2, :cond_4

    .line 80
    .line 81
    invoke-static {v4, v11}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 86
    .line 87
    .line 88
    move-result-wide v1

    .line 89
    cmp-long v4, v1, v9

    .line 90
    .line 91
    if-eqz v4, :cond_c

    .line 92
    .line 93
    new-instance v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 94
    .line 95
    invoke-virtual {v5}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v5}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-direct {v4, v5, v1, v2}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;J)V

    .line 104
    .line 105
    .line 106
    const v1, 0x7f0d0467

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v1, v6, v6, v4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_4
    const v2, 0x7f0d0517

    .line 118
    .line 119
    .line 120
    if-ne v1, v2, :cond_6

    .line 121
    .line 122
    invoke-static {v4, v11}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 127
    .line 128
    .line 129
    move-result-wide v12

    .line 130
    cmp-long v2, v12, v9

    .line 131
    .line 132
    if-eqz v2, :cond_c

    .line 133
    .line 134
    const v2, 0x7f0d0118

    .line 135
    .line 136
    .line 137
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    if-eqz v1, :cond_5

    .line 142
    .line 143
    :goto_0
    move-object v14, v1

    .line 144
    goto :goto_1

    .line 145
    :cond_5
    const-string v1, ""

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :goto_1
    invoke-virtual {v5}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 153
    .line 154
    .line 155
    move-result-object v15

    .line 156
    const-string v1, "eq_presets.name"

    .line 157
    .line 158
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v16

    .line 162
    iget-object v11, v0, Lׅ/ar;->K:Landroid/content/Context;

    .line 163
    .line 164
    invoke-static/range {v11 .. v16}, Lׅ/yn1;->о(Landroid/content/Context;JLjava/lang/String;Landroid/net/Uri;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_6
    const v2, 0x7f0d0514

    .line 169
    .line 170
    .line 171
    const/4 v12, 0x1

    .line 172
    const v13, 0x7f0d015b

    .line 173
    .line 174
    .line 175
    if-ne v1, v2, :cond_8

    .line 176
    .line 177
    invoke-static {v4, v11}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 182
    .line 183
    .line 184
    move-result-wide v1

    .line 185
    cmp-long v3, v1, v9

    .line 186
    .line 187
    if-eqz v3, :cond_c

    .line 188
    .line 189
    invoke-virtual {v5}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v3}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    new-array v7, v12, [J

    .line 198
    .line 199
    const/4 v3, 0x0

    .line 200
    aput-wide v1, v7, v3

    .line 201
    .line 202
    new-instance v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 203
    .line 204
    new-instance v9, Landroid/os/Bundle;

    .line 205
    .line 206
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 207
    .line 208
    .line 209
    const/16 v10, 0x10

    .line 210
    .line 211
    const/4 v8, 0x0

    .line 212
    invoke-direct/range {v5 .. v10}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 213
    .line 214
    .line 215
    invoke-static {v4, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    new-instance v2, Lׅ/k21;

    .line 220
    .line 221
    const/4 v3, 0x2

    .line 222
    invoke-direct {v2, v5, v3, v4}, Lׅ/k21;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    const-string v2, "__DataAPI"

    .line 233
    .line 234
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    if-nez v1, :cond_7

    .line 239
    .line 240
    goto/16 :goto_2

    .line 241
    .line 242
    :cond_7
    check-cast v1, Lׅ/yq;

    .line 243
    .line 244
    new-instance v2, Lׅ/nc;

    .line 245
    .line 246
    const/4 v3, 0x4

    .line 247
    invoke-direct {v2, v1, v3, v4}, Lׅ/nc;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    iget-object v1, v1, Lׅ/yq;->А:Lׅ/e10;

    .line 251
    .line 252
    invoke-virtual {v1}, Lׅ/e10;->B()Lׅ/hd;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iput-object v1, v2, Lׅ/ez0;->X:Lׅ/a10;

    .line 257
    .line 258
    new-instance v1, Lׅ/t71;

    .line 259
    .line 260
    invoke-direct {v1, v7}, Lׅ/t71;-><init>([J)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v1}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 264
    .line 265
    .line 266
    return-void

    .line 267
    :cond_8
    const v2, 0x7f0d0516

    .line 268
    .line 269
    .line 270
    if-ne v1, v2, :cond_9

    .line 271
    .line 272
    invoke-static {v4, v11}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 277
    .line 278
    .line 279
    move-result-wide v1

    .line 280
    cmp-long v3, v1, v9

    .line 281
    .line 282
    if-eqz v3, :cond_c

    .line 283
    .line 284
    invoke-virtual {v5}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    invoke-static {v4, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    new-instance v3, Lׅ/k21;

    .line 297
    .line 298
    const/4 v5, 0x3

    .line 299
    invoke-direct {v3, v1, v5, v4}, Lׅ/k21;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 303
    .line 304
    .line 305
    const v1, 0x7f0d015c

    .line 306
    .line 307
    .line 308
    invoke-static {v4, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    new-instance v2, Lׅ/dz0;

    .line 313
    .line 314
    const-string v3, "*/*"

    .line 315
    .line 316
    invoke-direct {v2, v3}, Lׅ/dz0;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    const v3, 0x7f0d03e9

    .line 320
    .line 321
    .line 322
    invoke-interface {v1, v3, v6, v6, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :cond_9
    const v2, 0x7f0d0519

    .line 327
    .line 328
    .line 329
    if-ne v1, v2, :cond_d

    .line 330
    .line 331
    sget-object v1, Lׅ/tn;->В:Lׅ/tn;

    .line 332
    .line 333
    invoke-virtual {v1, v4}, Lׅ/tn;->А(Landroid/content/Context;)[Ljava/lang/CharSequence;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    if-eqz v1, :cond_a

    .line 338
    .line 339
    aget-object v8, v1, v6

    .line 340
    .line 341
    :cond_a
    if-eqz v8, :cond_c

    .line 342
    .line 343
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    if-nez v1, :cond_b

    .line 348
    .line 349
    goto :goto_2

    .line 350
    :cond_b
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 351
    .line 352
    .line 353
    move-result-object v13

    .line 354
    new-instance v1, Landroid/os/Bundle;

    .line 355
    .line 356
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 357
    .line 358
    .line 359
    const-string v2, "search"

    .line 360
    .line 361
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    const-string v2, "assign_mode"

    .line 369
    .line 370
    invoke-virtual {v1, v2, v12}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 371
    .line 372
    .line 373
    const-string v2, "checked"

    .line 374
    .line 375
    invoke-virtual {v1, v2, v6}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 376
    .line 377
    .line 378
    const-string v2, "t/graphic"

    .line 379
    .line 380
    const-string v3, "t/parametric"

    .line 381
    .line 382
    const-string v4, "g/auto_eq"

    .line 383
    .line 384
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    const/4 v3, 0x0

    .line 389
    const/16 v4, 0x3e

    .line 390
    .line 391
    const-string v5, ","

    .line 392
    .line 393
    invoke-static {v2, v5, v3, v4}, Lkotlin/collections/ArraysKt;->о([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    const-string v3, "filters"

    .line 398
    .line 399
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    const/16 v17, 0x0

    .line 403
    .line 404
    const/16 v18, 0x0

    .line 405
    .line 406
    const-string v14, "dialogs.EqPresetsActivity"

    .line 407
    .line 408
    const/4 v15, 0x0

    .line 409
    const/16 v16, 0x0

    .line 410
    .line 411
    move-object/from16 v19, v1

    .line 412
    .line 413
    invoke-static/range {v13 .. v19}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 414
    .line 415
    .line 416
    :cond_c
    :goto_2
    return-void

    .line 417
    :cond_d
    move/from16 v2, p3

    .line 418
    .line 419
    move/from16 v4, p4

    .line 420
    .line 421
    move-object/from16 v5, p5

    .line 422
    .line 423
    invoke-virtual {v3, v1, v2, v4, v5}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 428
    .line 429
    .line 430
    return-void
.end method

.method public final p(Ljava/lang/Object;)Lcom/maxmpz/widget/player/data/IdAndPath;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v0, Lׅ/ar;->K:Landroid/content/Context;

    .line 9
    .line 10
    const v3, 0x7f0d0033

    .line 11
    .line 12
    .line 13
    invoke-static {v1, v3}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const v3, 0x7f0d00a2

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lׅ/m22;

    .line 25
    .line 26
    if-eqz v1, :cond_c

    .line 27
    .line 28
    new-instance v2, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 29
    .line 30
    iget-wide v3, v1, Lׅ/m22;->В:J

    .line 31
    .line 32
    iget-object v1, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 33
    .line 34
    invoke-direct {v2, v1, v3, v4}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 35
    .line 36
    .line 37
    return-object v2

    .line 38
    :cond_0
    instance-of v3, v1, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 39
    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    check-cast v1, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 43
    .line 44
    return-object v1

    .line 45
    :cond_1
    instance-of v3, v1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 46
    .line 47
    const-string v4, "folder_files._id"

    .line 48
    .line 49
    iget-object v5, v0, Lׅ/ar;->x:Lׅ/bf1;

    .line 50
    .line 51
    const/4 v6, 0x1

    .line 52
    const-string v7, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    check-cast v1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 58
    .line 59
    iget-object v3, v1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 60
    .line 61
    array-length v3, v3

    .line 62
    if-lez v3, :cond_c

    .line 63
    .line 64
    iget-object v3, v1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 65
    .line 66
    invoke-virtual {v5, v3}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    instance-of v5, v3, Lׅ/ie1;

    .line 71
    .line 72
    if-eqz v5, :cond_c

    .line 73
    .line 74
    check-cast v3, Lׅ/ie1;

    .line 75
    .line 76
    filled-new-array {v4, v7}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iget-object v5, v0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 81
    .line 82
    invoke-virtual {v3, v5, v1, v4, v6}, Lׅ/je1;->D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_c

    .line 87
    .line 88
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_2

    .line 93
    .line 94
    new-instance v2, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 95
    .line 96
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-direct {v2, v5, v3, v4}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 105
    .line 106
    .line 107
    :cond_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 108
    .line 109
    .line 110
    return-object v2

    .line 111
    :cond_3
    instance-of v3, v1, Ljava/lang/Long;

    .line 112
    .line 113
    if-eqz v3, :cond_5

    .line 114
    .line 115
    check-cast v1, Ljava/lang/Long;

    .line 116
    .line 117
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 118
    .line 119
    .line 120
    move-result-wide v3

    .line 121
    invoke-virtual {v5}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const/4 v5, -0x1

    .line 126
    invoke-virtual {v1, v5, v3, v4}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    filled-new-array {v7}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    const/4 v14, 0x0

    .line 139
    const/4 v15, 0x0

    .line 140
    iget-object v9, v0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 141
    .line 142
    const/4 v12, 0x0

    .line 143
    const/4 v13, 0x0

    .line 144
    invoke-virtual/range {v9 .. v15}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    if-eqz v1, :cond_c

    .line 149
    .line 150
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-eqz v5, :cond_4

    .line 155
    .line 156
    new-instance v2, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 157
    .line 158
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-direct {v2, v5, v3, v4}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 163
    .line 164
    .line 165
    :cond_4
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 166
    .line 167
    .line 168
    return-object v2

    .line 169
    :cond_5
    instance-of v3, v1, Ljava/lang/String;

    .line 170
    .line 171
    if-eqz v3, :cond_a

    .line 172
    .line 173
    move-object v9, v1

    .line 174
    check-cast v9, Ljava/lang/String;

    .line 175
    .line 176
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-eqz v1, :cond_6

    .line 181
    .line 182
    goto/16 :goto_1

    .line 183
    .line 184
    :cond_6
    new-array v15, v6, [I

    .line 185
    .line 186
    const/16 v12, 0xa

    .line 187
    .line 188
    const-wide/16 v13, 0x0

    .line 189
    .line 190
    const/4 v10, 0x0

    .line 191
    const/4 v11, -0x1

    .line 192
    invoke-static/range {v9 .. v15}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 193
    .line 194
    .line 195
    move-result-wide v10

    .line 196
    new-instance v1, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    new-instance v3, Ljava/util/ArrayList;

    .line 202
    .line 203
    const/4 v12, 0x2

    .line 204
    invoke-direct {v3, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 205
    .line 206
    .line 207
    const-wide/16 v12, 0x0

    .line 208
    .line 209
    cmp-long v14, v10, v12

    .line 210
    .line 211
    if-eqz v14, :cond_7

    .line 212
    .line 213
    aget v12, v15, v8

    .line 214
    .line 215
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 216
    .line 217
    .line 218
    move-result v13

    .line 219
    if-ne v12, v13, :cond_7

    .line 220
    .line 221
    const-string v9, "folder_files._id=?"

    .line 222
    .line 223
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v9

    .line 230
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    goto :goto_0

    .line 234
    :cond_7
    invoke-static {v1, v3, v9, v8}, Lׅ/je1;->Z0(Ljava/lang/StringBuilder;Ljava/util/ArrayList;Ljava/lang/String;Z)Z

    .line 235
    .line 236
    .line 237
    move-result v9

    .line 238
    if-nez v9, :cond_8

    .line 239
    .line 240
    goto :goto_1

    .line 241
    :cond_8
    :goto_0
    filled-new-array {v4, v7}, [Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    invoke-virtual {v5}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    invoke-virtual {v4}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v13

    .line 257
    new-array v1, v8, [Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    move-object v14, v1

    .line 264
    check-cast v14, [Ljava/lang/String;

    .line 265
    .line 266
    const/4 v15, 0x0

    .line 267
    const/16 v16, 0x0

    .line 268
    .line 269
    iget-object v10, v0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 270
    .line 271
    invoke-virtual/range {v10 .. v16}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    if-eqz v1, :cond_c

    .line 276
    .line 277
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    if-eqz v3, :cond_9

    .line 282
    .line 283
    new-instance v2, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 284
    .line 285
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 286
    .line 287
    .line 288
    move-result-wide v3

    .line 289
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    invoke-direct {v2, v5, v3, v4}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 294
    .line 295
    .line 296
    :cond_9
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 297
    .line 298
    .line 299
    return-object v2

    .line 300
    :cond_a
    instance-of v3, v1, Landroid/net/Uri;

    .line 301
    .line 302
    if-eqz v3, :cond_c

    .line 303
    .line 304
    move-object v10, v1

    .line 305
    check-cast v10, Landroid/net/Uri;

    .line 306
    .line 307
    filled-new-array {v4, v7}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v11

    .line 311
    const/4 v14, 0x0

    .line 312
    const/4 v15, 0x0

    .line 313
    iget-object v9, v0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 314
    .line 315
    const/4 v12, 0x0

    .line 316
    const/4 v13, 0x0

    .line 317
    invoke-virtual/range {v9 .. v15}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    if-eqz v1, :cond_c

    .line 322
    .line 323
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    if-eqz v3, :cond_b

    .line 328
    .line 329
    new-instance v2, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 330
    .line 331
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 332
    .line 333
    .line 334
    move-result-wide v3

    .line 335
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    invoke-direct {v2, v5, v3, v4}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 340
    .line 341
    .line 342
    :cond_b
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 343
    .line 344
    .line 345
    :cond_c
    :goto_1
    return-object v2
.end method

.method public final x(IILjava/lang/Object;)V
    .locals 51

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    instance-of v4, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 8
    .line 9
    if-nez v4, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 13
    .line 14
    iget-object v4, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 15
    .line 16
    iget-object v5, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 17
    .line 18
    array-length v5, v5

    .line 19
    if-nez v5, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const-string v5, "_id"

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    const-wide/16 v7, 0x0

    .line 29
    .line 30
    const/4 v9, 0x1

    .line 31
    const/4 v10, 0x0

    .line 32
    cmp-long v11, v5, v7

    .line 33
    .line 34
    if-nez v11, :cond_2

    .line 35
    .line 36
    const-string v5, "_ids"

    .line 37
    .line 38
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getLongArray(Ljava/lang/String;)[J

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    if-eqz v5, :cond_4

    .line 43
    .line 44
    array-length v6, v5

    .line 45
    if-nez v6, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    new-array v11, v9, [J

    .line 49
    .line 50
    aput-wide v5, v11, v10

    .line 51
    .line 52
    move-object v5, v11

    .line 53
    :cond_3
    iget-object v6, v3, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 54
    .line 55
    iget-object v11, v1, Lׅ/ar;->x:Lׅ/bf1;

    .line 56
    .line 57
    invoke-virtual {v11, v6}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    instance-of v12, v6, Lׅ/bg1;

    .line 62
    .line 63
    if-nez v12, :cond_5

    .line 64
    .line 65
    :cond_4
    :goto_0
    return-void

    .line 66
    :cond_5
    check-cast v6, Lׅ/bg1;

    .line 67
    .line 68
    iget-object v12, v1, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 69
    .line 70
    invoke-virtual {v12}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    new-instance v14, Lׅ/x41;

    .line 75
    .line 76
    sget-object v15, Lׅ/p20;->b1:Lׅ/mt1;

    .line 77
    .line 78
    iget-boolean v15, v15, Lׅ/hh;->А:Z

    .line 79
    .line 80
    invoke-direct {v14, v15}, Lׅ/x41;-><init>(Z)V

    .line 81
    .line 82
    .line 83
    const v15, 0x7f0d0033

    .line 84
    .line 85
    .line 86
    iget-object v10, v1, Lׅ/ar;->K:Landroid/content/Context;

    .line 87
    .line 88
    invoke-static {v10, v15}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 89
    .line 90
    .line 91
    move-result-object v15

    .line 92
    const v9, 0x7f0d00a8

    .line 93
    .line 94
    .line 95
    invoke-interface {v15, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    invoke-static {v9}, Lׅ/mr;->X(I)Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    move-wide/from16 v16, v7

    .line 104
    .line 105
    const v7, 0x7f0d00a2

    .line 106
    .line 107
    .line 108
    invoke-interface {v15, v7}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    check-cast v7, Lׅ/m22;

    .line 113
    .line 114
    const-string v8, "playing_list_uri"

    .line 115
    .line 116
    const-string v15, "playing_entry_id"

    .line 117
    .line 118
    if-eqz v7, :cond_6

    .line 119
    .line 120
    iget-object v1, v7, Lׅ/m22;->Z:Lׅ/ie1;

    .line 121
    .line 122
    instance-of v1, v1, Lׅ/hh1;

    .line 123
    .line 124
    if-eqz v1, :cond_6

    .line 125
    .line 126
    move/from16 v18, v9

    .line 127
    .line 128
    move-object v1, v10

    .line 129
    invoke-virtual {v7}, Lׅ/m22;->X()J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    invoke-virtual {v4, v15, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 134
    .line 135
    .line 136
    iget-object v7, v7, Lׅ/m22;->j:Landroid/net/Uri;

    .line 137
    .line 138
    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    invoke-virtual {v4, v8, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    move/from16 v18, v9

    .line 147
    .line 148
    move-object v1, v10

    .line 149
    :goto_1
    const/4 v7, 0x0

    .line 150
    const/4 v9, 0x0

    .line 151
    :goto_2
    array-length v10, v5

    .line 152
    move-object/from16 v19, v1

    .line 153
    .line 154
    if-ge v7, v10, :cond_28

    .line 155
    .line 156
    aget-wide v22, v5, v7

    .line 157
    .line 158
    invoke-virtual {v11}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    sget-object v20, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 166
    .line 167
    cmp-long v26, v22, v16

    .line 168
    .line 169
    if-nez v26, :cond_7

    .line 170
    .line 171
    move-object/from16 v34, v3

    .line 172
    .line 173
    move-object/from16 v27, v4

    .line 174
    .line 175
    move-object/from16 v35, v5

    .line 176
    .line 177
    move-object/from16 v36, v6

    .line 178
    .line 179
    move/from16 v37, v7

    .line 180
    .line 181
    move-object/from16 v20, v8

    .line 182
    .line 183
    move-object/from16 v28, v11

    .line 184
    .line 185
    move-object/from16 v29, v12

    .line 186
    .line 187
    move-object/from16 v30, v13

    .line 188
    .line 189
    move-object/from16 v31, v14

    .line 190
    .line 191
    move-object/from16 v33, v15

    .line 192
    .line 193
    move-wide/from16 v7, v22

    .line 194
    .line 195
    const/4 v1, -0x1

    .line 196
    :goto_3
    move/from16 v23, v9

    .line 197
    .line 198
    const/4 v9, 0x1

    .line 199
    goto/16 :goto_1e

    .line 200
    .line 201
    :cond_7
    move-wide/from16 v1, v16

    .line 202
    .line 203
    invoke-virtual {v4, v15, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 204
    .line 205
    .line 206
    move-result-wide v24

    .line 207
    cmp-long v21, v24, v1

    .line 208
    .line 209
    if-eqz v21, :cond_b

    .line 210
    .line 211
    invoke-virtual {v4, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    if-eqz v1, :cond_8

    .line 216
    .line 217
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    goto :goto_4

    .line 222
    :cond_8
    const/4 v1, 0x0

    .line 223
    :goto_4
    if-eqz v1, :cond_9

    .line 224
    .line 225
    iget-object v2, v10, Lׅ/ge;->B:Lׅ/bf1;

    .line 226
    .line 227
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    move-object/from16 v27, v4

    .line 231
    .line 232
    invoke-virtual {v1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-static {v2, v4}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-static {v2}, Lׅ/pl2;->I(Lׅ/ph1;)Lׅ/ae1;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-virtual {v10}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_a

    .line 253
    .line 254
    invoke-virtual {v10}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    const/4 v2, 0x1

    .line 262
    invoke-static {v2, v1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 263
    .line 264
    .line 265
    move-result-wide v28

    .line 266
    cmp-long v1, v28, v22

    .line 267
    .line 268
    if-nez v1, :cond_a

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_9
    move-object/from16 v27, v4

    .line 272
    .line 273
    :cond_a
    const-wide/16 v24, 0x0

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_b
    move-object/from16 v27, v4

    .line 277
    .line 278
    :goto_5
    const-string v33, "folder_files.offset_ms"

    .line 279
    .line 280
    const-string v34, "folder_files.file_path"

    .line 281
    .line 282
    const-string v28, "folder_files._id"

    .line 283
    .line 284
    const-string v29, "path"

    .line 285
    .line 286
    const-string v30, "folder_files.name"

    .line 287
    .line 288
    const-string v31, "cue_folder_id"

    .line 289
    .line 290
    const-string v32, "folders.is_cue"

    .line 291
    .line 292
    filled-new-array/range {v28 .. v34}, [Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    const/4 v2, -0x1

    .line 297
    invoke-interface {v6, v12, v3, v1, v2}, Lׅ/bg1;->D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    if-nez v1, :cond_c

    .line 302
    .line 303
    move-object/from16 v34, v3

    .line 304
    .line 305
    move-object/from16 v35, v5

    .line 306
    .line 307
    move-object/from16 v36, v6

    .line 308
    .line 309
    move/from16 v37, v7

    .line 310
    .line 311
    move-object/from16 v20, v8

    .line 312
    .line 313
    move-object/from16 v28, v11

    .line 314
    .line 315
    move-object/from16 v29, v12

    .line 316
    .line 317
    move-object/from16 v30, v13

    .line 318
    .line 319
    move-object/from16 v31, v14

    .line 320
    .line 321
    move-object/from16 v33, v15

    .line 322
    .line 323
    move-wide/from16 v7, v22

    .line 324
    .line 325
    const/4 v1, -0x1

    .line 326
    :goto_6
    const-wide/16 v16, 0x0

    .line 327
    .line 328
    goto/16 :goto_3

    .line 329
    .line 330
    :cond_c
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    if-nez v2, :cond_d

    .line 335
    .line 336
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 337
    .line 338
    .line 339
    move-object/from16 v34, v3

    .line 340
    .line 341
    move-object/from16 v35, v5

    .line 342
    .line 343
    move-object/from16 v36, v6

    .line 344
    .line 345
    move/from16 v37, v7

    .line 346
    .line 347
    move-object/from16 v20, v8

    .line 348
    .line 349
    move-object/from16 v28, v11

    .line 350
    .line 351
    move-object/from16 v29, v12

    .line 352
    .line 353
    move-object/from16 v30, v13

    .line 354
    .line 355
    move-object/from16 v31, v14

    .line 356
    .line 357
    move-object/from16 v33, v15

    .line 358
    .line 359
    move-wide/from16 v7, v22

    .line 360
    .line 361
    const/4 v1, 0x0

    .line 362
    goto :goto_6

    .line 363
    :cond_d
    invoke-virtual {v12}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    const-string v10, "INSERT INTO playlist_entries (playlist_id, folder_file_id, sort, folder_path, file_name, cue_offset_ms, shuffle_order) VALUES (?, ?, ?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 371
    .line 372
    invoke-virtual {v4, v10}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 373
    .line 374
    .line 375
    move-result-object v10

    .line 376
    move-object/from16 v34, v3

    .line 377
    .line 378
    const-string v3, "SELECT _id FROM playlist_entries WHERE playlist_id=? AND folder_file_id=?"

    .line 379
    .line 380
    invoke-virtual {v4, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    move-object/from16 v35, v5

    .line 385
    .line 386
    const-string v5, "DELETE FROM playlist_entries WHERE playlist_id=? AND folder_file_id=?"

    .line 387
    .line 388
    invoke-virtual {v4, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 389
    .line 390
    .line 391
    move-result-object v5

    .line 392
    move-object/from16 v36, v6

    .line 393
    .line 394
    const-string v6, "UPDATE folder_files SET in_playlist=EXISTS(SELECT 1 FROM playlist_entries WHERE folder_file_id=folder_files._id) WHERE folder_files._id=? AND in_playlist IS NOT EXISTS(SELECT 1 FROM playlist_entries WHERE folder_file_id=folder_files._id)"

    .line 395
    .line 396
    invoke-virtual {v4, v6}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 397
    .line 398
    .line 399
    move-result-object v6

    .line 400
    invoke-static/range {v22 .. v23}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v20

    .line 404
    filled-new-array/range {v20 .. v20}, [Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v31

    .line 408
    const-wide/16 v32, 0x0

    .line 409
    .line 410
    const-string v29, "RestPlaylists"

    .line 411
    .line 412
    const-string v30, "SELECT COUNT(playlist_entries._id) FROM playlist_entries WHERE playlist_id=?"

    .line 413
    .line 414
    move-object/from16 v28, v4

    .line 415
    .line 416
    move/from16 v37, v7

    .line 417
    .line 418
    move-object v4, v8

    .line 419
    invoke-static/range {v28 .. v33}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 420
    .line 421
    .line 422
    move-result-wide v7

    .line 423
    long-to-int v8, v7

    .line 424
    invoke-virtual/range {v28 .. v28}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 425
    .line 426
    .line 427
    if-eqz v18, :cond_e

    .line 428
    .line 429
    const-wide/16 v16, 0x0

    .line 430
    .line 431
    cmp-long v7, v24, v16

    .line 432
    .line 433
    if-eqz v7, :cond_e

    .line 434
    .line 435
    move/from16 v21, v8

    .line 436
    .line 437
    move-object/from16 v20, v28

    .line 438
    .line 439
    :try_start_0
    invoke-static/range {v20 .. v25}, Lׅ/gh1;->a1(Landroid/database/sqlite/SQLiteDatabase;IJJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 440
    .line 441
    .line 442
    move-object/from16 v7, v20

    .line 443
    .line 444
    move-object/from16 v20, v4

    .line 445
    .line 446
    move-object v4, v7

    .line 447
    move-wide/from16 v7, v22

    .line 448
    .line 449
    goto :goto_9

    .line 450
    :catchall_0
    move-exception v0

    .line 451
    move-object/from16 v4, v20

    .line 452
    .line 453
    :goto_7
    move-object/from16 v48, v1

    .line 454
    .line 455
    :goto_8
    move-object/from16 v46, v3

    .line 456
    .line 457
    goto/16 :goto_20

    .line 458
    .line 459
    :cond_e
    move-object/from16 v20, v4

    .line 460
    .line 461
    move-wide/from16 v7, v22

    .line 462
    .line 463
    move-object/from16 v4, v28

    .line 464
    .line 465
    :goto_9
    const-wide/16 v21, 0x1

    .line 466
    .line 467
    const-wide/16 v38, -0x1

    .line 468
    .line 469
    move/from16 v23, v9

    .line 470
    .line 471
    const/4 v9, 0x1

    .line 472
    if-ne v0, v9, :cond_f

    .line 473
    .line 474
    :try_start_1
    const-string v2, "SELECT IFNULL(MAX(_id), -1) FROM playlist_entries WHERE playlist_id=?"

    .line 475
    .line 476
    invoke-virtual {v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 477
    .line 478
    .line 479
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 480
    :try_start_2
    invoke-virtual {v2, v9, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 484
    .line 485
    .line 486
    move-result-wide v24
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 487
    :try_start_3
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 488
    .line 489
    .line 490
    move-object/from16 v28, v11

    .line 491
    .line 492
    move-object/from16 v29, v12

    .line 493
    .line 494
    move-object/from16 v30, v13

    .line 495
    .line 496
    move-object/from16 v31, v14

    .line 497
    .line 498
    move-wide/from16 v13, v24

    .line 499
    .line 500
    const/4 v2, 0x0

    .line 501
    const-wide/16 v11, 0x0

    .line 502
    .line 503
    const-wide/16 v24, 0x0

    .line 504
    .line 505
    goto/16 :goto_e

    .line 506
    .line 507
    :catchall_1
    move-exception v0

    .line 508
    goto :goto_7

    .line 509
    :catchall_2
    move-exception v0

    .line 510
    move-object v7, v0

    .line 511
    :try_start_4
    throw v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 512
    :catchall_3
    move-exception v0

    .line 513
    :try_start_5
    invoke-static {v2, v7}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 514
    .line 515
    .line 516
    throw v0

    .line 517
    :cond_f
    const-string v9, "SELECT IFNULL(MAX(sort), -1), COUNT(playlist_entries._id) FROM playlist_entries WHERE playlist_id=?"

    .line 518
    .line 519
    invoke-virtual {v4, v9}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 520
    .line 521
    .line 522
    move-result-object v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 523
    move-object/from16 v28, v4

    .line 524
    .line 525
    const/4 v4, 0x1

    .line 526
    :try_start_6
    invoke-virtual {v9, v4, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v9}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 530
    .line 531
    .line 532
    move-result-wide v40
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_a

    .line 533
    cmp-long v4, v40, v38

    .line 534
    .line 535
    if-gez v4, :cond_10

    .line 536
    .line 537
    move-wide/from16 v42, v38

    .line 538
    .line 539
    goto :goto_a

    .line 540
    :cond_10
    move-wide/from16 v42, v40

    .line 541
    .line 542
    :goto_a
    :try_start_7
    invoke-interface {v9}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    .line 543
    .line 544
    .line 545
    const/4 v4, 0x2

    .line 546
    if-ne v0, v4, :cond_12

    .line 547
    .line 548
    const-wide/16 v16, 0x0

    .line 549
    .line 550
    cmp-long v4, v24, v16

    .line 551
    .line 552
    if-eqz v4, :cond_11

    .line 553
    .line 554
    :try_start_8
    const-string v29, "RestPlaylists"

    .line 555
    .line 556
    const-string v30, "SELECT sort FROM playlist_entries WHERE _id=?"

    .line 557
    .line 558
    invoke-static/range {v24 .. v25}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v4

    .line 562
    filled-new-array {v4}, [Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v31

    .line 566
    const-wide/16 v32, 0x0

    .line 567
    .line 568
    invoke-static/range {v28 .. v33}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 569
    .line 570
    .line 571
    move-result-wide v24
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 572
    move-object/from16 v4, v28

    .line 573
    .line 574
    :goto_b
    move-object/from16 v28, v11

    .line 575
    .line 576
    move-object/from16 v29, v12

    .line 577
    .line 578
    goto :goto_c

    .line 579
    :catchall_4
    move-exception v0

    .line 580
    move-object/from16 v4, v28

    .line 581
    .line 582
    goto/16 :goto_7

    .line 583
    .line 584
    :cond_11
    move-object/from16 v4, v28

    .line 585
    .line 586
    move-wide/from16 v24, v38

    .line 587
    .line 588
    goto :goto_b

    .line 589
    :goto_c
    sub-long v11, v40, v24

    .line 590
    .line 591
    move-object/from16 v30, v13

    .line 592
    .line 593
    move-object/from16 v31, v14

    .line 594
    .line 595
    const-wide/16 v13, 0x0

    .line 596
    .line 597
    :try_start_9
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 598
    .line 599
    .line 600
    move-result-wide v11

    .line 601
    add-long v11, v11, v21

    .line 602
    .line 603
    int-to-long v13, v2

    .line 604
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->max(JJ)J

    .line 605
    .line 606
    .line 607
    move-result-wide v11

    .line 608
    add-long v11, v24, v11

    .line 609
    .line 610
    goto :goto_d

    .line 611
    :cond_12
    move-object/from16 v29, v12

    .line 612
    .line 613
    move-object/from16 v30, v13

    .line 614
    .line 615
    move-object/from16 v31, v14

    .line 616
    .line 617
    move-object/from16 v4, v28

    .line 618
    .line 619
    move-object/from16 v28, v11

    .line 620
    .line 621
    const-wide/16 v11, 0x0

    .line 622
    .line 623
    const-wide/16 v24, 0x0

    .line 624
    .line 625
    :goto_d
    move-wide/from16 v13, v38

    .line 626
    .line 627
    move-wide/from16 v38, v42

    .line 628
    .line 629
    const/4 v2, 0x0

    .line 630
    :goto_e
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 631
    .line 632
    .line 633
    move-result v9

    .line 634
    move/from16 v32, v9

    .line 635
    .line 636
    if-eqz v32, :cond_20

    .line 637
    .line 638
    move-object/from16 v33, v15

    .line 639
    .line 640
    const/4 v9, 0x1

    .line 641
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v15

    .line 645
    move-wide/from16 v40, v13

    .line 646
    .line 647
    const/4 v9, 0x2

    .line 648
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v13

    .line 652
    const/4 v9, 0x6

    .line 653
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 654
    .line 655
    .line 656
    move-result-object v14

    .line 657
    const/4 v9, 0x0

    .line 658
    invoke-interface {v1, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 659
    .line 660
    .line 661
    move-result v43

    .line 662
    if-nez v43, :cond_15

    .line 663
    .line 664
    if-eqz v13, :cond_15

    .line 665
    .line 666
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 667
    .line 668
    .line 669
    move-result v9

    .line 670
    if-nez v9, :cond_13

    .line 671
    .line 672
    goto :goto_f

    .line 673
    :cond_13
    sget-object v9, Lׅ/a20;->P:Lׅ/mt1;

    .line 674
    .line 675
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 676
    .line 677
    if-nez v9, :cond_14

    .line 678
    .line 679
    const/4 v9, 0x3

    .line 680
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 681
    .line 682
    .line 683
    move-result v43

    .line 684
    if-nez v43, :cond_15

    .line 685
    .line 686
    :cond_14
    move-object/from16 v43, v13

    .line 687
    .line 688
    move-object/from16 v44, v14

    .line 689
    .line 690
    const/4 v9, 0x0

    .line 691
    goto :goto_10

    .line 692
    :cond_15
    :goto_f
    move-object/from16 v48, v1

    .line 693
    .line 694
    move-object/from16 v46, v3

    .line 695
    .line 696
    move-wide/from16 v49, v11

    .line 697
    .line 698
    goto/16 :goto_1a

    .line 699
    .line 700
    :goto_10
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 701
    .line 702
    .line 703
    move-result-wide v13

    .line 704
    const/4 v9, 0x4

    .line 705
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 706
    .line 707
    .line 708
    move-result v45

    .line 709
    if-eqz v45, :cond_16

    .line 710
    .line 711
    const/16 v45, 0x1

    .line 712
    .line 713
    goto :goto_11

    .line 714
    :cond_16
    const/16 v45, 0x0

    .line 715
    .line 716
    :goto_11
    const/4 v9, 0x5

    .line 717
    move-wide/from16 v46, v11

    .line 718
    .line 719
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 720
    .line 721
    .line 722
    move-result-wide v11

    .line 723
    const/4 v9, 0x1

    .line 724
    invoke-virtual {v10, v9, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 725
    .line 726
    .line 727
    move-object/from16 v48, v1

    .line 728
    .line 729
    move/from16 v1, p2

    .line 730
    .line 731
    if-eq v1, v9, :cond_18

    .line 732
    .line 733
    const/4 v9, 0x2

    .line 734
    if-eq v1, v9, :cond_17

    .line 735
    .line 736
    goto :goto_14

    .line 737
    :cond_17
    const/4 v9, 0x1

    .line 738
    :cond_18
    :try_start_a
    invoke-virtual {v3, v9, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 739
    .line 740
    .line 741
    const/4 v9, 0x2

    .line 742
    invoke-virtual {v3, v9, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 743
    .line 744
    .line 745
    :try_start_b
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 746
    .line 747
    .line 748
    if-ne v1, v9, :cond_19

    .line 749
    .line 750
    const/4 v9, 0x1

    .line 751
    invoke-virtual {v5, v9, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 752
    .line 753
    .line 754
    const/4 v9, 0x2

    .line 755
    invoke-virtual {v5, v9, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 759
    .line 760
    .line 761
    move-result v9

    .line 762
    add-int/2addr v2, v9

    .line 763
    const/4 v9, 0x1

    .line 764
    invoke-virtual {v6, v9, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 765
    .line 766
    .line 767
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 768
    .line 769
    .line 770
    goto :goto_12

    .line 771
    :catchall_5
    move-exception v0

    .line 772
    goto/16 :goto_8

    .line 773
    .line 774
    :catch_0
    nop

    .line 775
    goto :goto_13

    .line 776
    :cond_19
    :goto_12
    move-object/from16 v15, v33

    .line 777
    .line 778
    move-wide/from16 v13, v40

    .line 779
    .line 780
    move-wide/from16 v11, v46

    .line 781
    .line 782
    move-object/from16 v1, v48

    .line 783
    .line 784
    goto/16 :goto_e

    .line 785
    .line 786
    :goto_13
    const/4 v9, 0x2

    .line 787
    :goto_14
    if-ne v0, v9, :cond_1b

    .line 788
    .line 789
    :try_start_c
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 790
    .line 791
    .line 792
    move-result-wide v38

    .line 793
    const-wide/16 v16, 0x0

    .line 794
    .line 795
    cmp-long v9, v24, v16

    .line 796
    .line 797
    if-ltz v9, :cond_1a

    .line 798
    .line 799
    move v9, v2

    .line 800
    sub-long v1, v46, v24

    .line 801
    .line 802
    long-to-double v1, v1

    .line 803
    mul-double v38, v38, v1

    .line 804
    .line 805
    invoke-static/range {v38 .. v39}, Ljava/lang/Math;->floor(D)D

    .line 806
    .line 807
    .line 808
    move-result-wide v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 809
    double-to-long v1, v1

    .line 810
    add-long v1, v1, v24

    .line 811
    .line 812
    move-wide/from16 v49, v46

    .line 813
    .line 814
    move-object/from16 v46, v3

    .line 815
    .line 816
    goto :goto_15

    .line 817
    :cond_1a
    move v9, v2

    .line 818
    move-wide/from16 v1, v46

    .line 819
    .line 820
    move-object/from16 v46, v3

    .line 821
    .line 822
    long-to-float v3, v1

    .line 823
    const/high16 v47, 0x3f800000    # 1.0f

    .line 824
    .line 825
    add-float v3, v3, v47

    .line 826
    .line 827
    move-wide/from16 v49, v1

    .line 828
    .line 829
    float-to-double v1, v3

    .line 830
    mul-double v38, v38, v1

    .line 831
    .line 832
    :try_start_d
    invoke-static/range {v38 .. v39}, Ljava/lang/Math;->floor(D)D

    .line 833
    .line 834
    .line 835
    move-result-wide v1

    .line 836
    double-to-long v1, v1

    .line 837
    sub-long v1, v1, v21

    .line 838
    .line 839
    :goto_15
    const/4 v3, 0x2

    .line 840
    goto :goto_16

    .line 841
    :catchall_6
    move-exception v0

    .line 842
    goto/16 :goto_20

    .line 843
    .line 844
    :cond_1b
    move v9, v2

    .line 845
    move-wide/from16 v49, v46

    .line 846
    .line 847
    move-object/from16 v46, v3

    .line 848
    .line 849
    add-long v38, v38, v21

    .line 850
    .line 851
    move-wide/from16 v1, v38

    .line 852
    .line 853
    goto :goto_15

    .line 854
    :goto_16
    invoke-virtual {v10, v3, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 855
    .line 856
    .line 857
    const/4 v3, 0x3

    .line 858
    invoke-virtual {v10, v3, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 859
    .line 860
    .line 861
    if-nez v15, :cond_1c

    .line 862
    .line 863
    const/4 v3, 0x4

    .line 864
    invoke-virtual {v10, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 865
    .line 866
    .line 867
    goto :goto_17

    .line 868
    :cond_1c
    const/4 v3, 0x4

    .line 869
    invoke-virtual {v10, v3, v15}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 870
    .line 871
    .line 872
    :goto_17
    if-eqz v44, :cond_1d

    .line 873
    .line 874
    invoke-virtual {v10, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 875
    .line 876
    .line 877
    move-object/from16 v3, v44

    .line 878
    .line 879
    const/4 v13, 0x5

    .line 880
    invoke-virtual {v10, v13, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 881
    .line 882
    .line 883
    goto :goto_18

    .line 884
    :cond_1d
    move-object/from16 v3, v43

    .line 885
    .line 886
    const/4 v13, 0x5

    .line 887
    invoke-virtual {v10, v13, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 888
    .line 889
    .line 890
    :goto_18
    if-eqz v45, :cond_1e

    .line 891
    .line 892
    const/4 v3, 0x6

    .line 893
    invoke-virtual {v10, v3, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 894
    .line 895
    .line 896
    goto :goto_19

    .line 897
    :cond_1e
    const/4 v3, 0x6

    .line 898
    invoke-virtual {v10, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 899
    .line 900
    .line 901
    :goto_19
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 902
    .line 903
    .line 904
    move-result-wide v11

    .line 905
    const-wide/16 v16, 0x0

    .line 906
    .line 907
    cmp-long v3, v11, v16

    .line 908
    .line 909
    if-lez v3, :cond_1f

    .line 910
    .line 911
    add-int/lit8 v3, v9, 0x1

    .line 912
    .line 913
    move-wide/from16 v38, v1

    .line 914
    .line 915
    move v2, v3

    .line 916
    :goto_1a
    move-object/from16 v15, v33

    .line 917
    .line 918
    move-wide/from16 v13, v40

    .line 919
    .line 920
    move-object/from16 v3, v46

    .line 921
    .line 922
    move-object/from16 v1, v48

    .line 923
    .line 924
    move-wide/from16 v11, v49

    .line 925
    .line 926
    goto/16 :goto_e

    .line 927
    .line 928
    :cond_1f
    move-wide/from16 v38, v1

    .line 929
    .line 930
    move v2, v9

    .line 931
    goto :goto_1a

    .line 932
    :cond_20
    move-object/from16 v48, v1

    .line 933
    .line 934
    move-object/from16 v46, v3

    .line 935
    .line 936
    move-wide/from16 v40, v13

    .line 937
    .line 938
    move-object/from16 v33, v15

    .line 939
    .line 940
    const/4 v9, 0x1

    .line 941
    if-lez v2, :cond_25

    .line 942
    .line 943
    if-eq v0, v9, :cond_22

    .line 944
    .line 945
    const/4 v9, 0x2

    .line 946
    if-eq v0, v9, :cond_21

    .line 947
    .line 948
    :goto_1b
    const-wide/16 v16, 0x0

    .line 949
    .line 950
    goto :goto_1c

    .line 951
    :cond_21
    const-string v1, "DROP TABLE IF EXISTS temp_playlist_entries_seq"

    .line 952
    .line 953
    invoke-virtual {v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 954
    .line 955
    .line 956
    const-string v1, "CREATE TEMPORARY TABLE temp_playlist_entries_seq (_id INTEGER, sort INTEGER PRIMARY KEY AUTOINCREMENT)"

    .line 957
    .line 958
    invoke-virtual {v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 959
    .line 960
    .line 961
    const-string v1, "INSERT INTO temp_playlist_entries_seq SELECT _id, NULL FROM playlist_entries WHERE playlist_id=? ORDER BY sort"

    .line 962
    .line 963
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 964
    .line 965
    .line 966
    move-result-object v3

    .line 967
    filled-new-array {v3}, [Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v3

    .line 971
    invoke-virtual {v4, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 972
    .line 973
    .line 974
    const-string v1, "UPDATE playlist_entries SET sort=(SELECT sort-1 FROM temp_playlist_entries_seq where temp_playlist_entries_seq._id=playlist_entries._id) WHERE playlist_id=?"

    .line 975
    .line 976
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object v3

    .line 980
    filled-new-array {v3}, [Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v3

    .line 984
    invoke-virtual {v4, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 985
    .line 986
    .line 987
    const-string v1, "DROP TABLE temp_playlist_entries_seq"

    .line 988
    .line 989
    invoke-virtual {v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 990
    .line 991
    .line 992
    goto :goto_1b

    .line 993
    :cond_22
    const-wide/16 v16, 0x0

    .line 994
    .line 995
    cmp-long v1, v40, v16

    .line 996
    .line 997
    if-ltz v1, :cond_23

    .line 998
    .line 999
    const-string v1, "UPDATE playlist_entries SET sort=sort+? WHERE playlist_id=? AND _id<=?"

    .line 1000
    .line 1001
    invoke-virtual {v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 1005
    int-to-long v11, v2

    .line 1006
    const/4 v9, 0x1

    .line 1007
    :try_start_e
    invoke-virtual {v1, v9, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1008
    .line 1009
    .line 1010
    const/4 v9, 0x2

    .line 1011
    invoke-virtual {v1, v9, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1012
    .line 1013
    .line 1014
    move-wide/from16 v11, v40

    .line 1015
    .line 1016
    const/4 v3, 0x3

    .line 1017
    invoke-virtual {v1, v3, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1018
    .line 1019
    .line 1020
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 1021
    .line 1022
    .line 1023
    :try_start_f
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 1024
    .line 1025
    .line 1026
    goto :goto_1c

    .line 1027
    :catchall_7
    move-exception v0

    .line 1028
    move-object v2, v0

    .line 1029
    :try_start_10
    throw v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 1030
    :catchall_8
    move-exception v0

    .line 1031
    :try_start_11
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1032
    .line 1033
    .line 1034
    throw v0

    .line 1035
    :cond_23
    :goto_1c
    const-string v1, " _id=?"

    .line 1036
    .line 1037
    const-string v3, "UPDATE playlists SET mtime=CASE mtime WHEN 0 THEN 0 ELSE mtime+1 END, updated_at=? WHERE "

    .line 1038
    .line 1039
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v1

    .line 1043
    invoke-virtual {v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v1

    .line 1047
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1048
    .line 1049
    .line 1050
    move-result-wide v11

    .line 1051
    const-wide/16 v13, 0x3e8

    .line 1052
    .line 1053
    div-long/2addr v11, v13

    .line 1054
    const/4 v9, 0x1

    .line 1055
    invoke-virtual {v1, v9, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1056
    .line 1057
    .line 1058
    if-eqz v26, :cond_24

    .line 1059
    .line 1060
    const/4 v3, 0x2

    .line 1061
    invoke-virtual {v1, v3, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1062
    .line 1063
    .line 1064
    :cond_24
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 1068
    .line 1069
    .line 1070
    goto :goto_1d

    .line 1071
    :cond_25
    const-wide/16 v16, 0x0

    .line 1072
    .line 1073
    :goto_1d
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1074
    .line 1075
    .line 1076
    invoke-interface/range {v48 .. v48}, Landroid/database/Cursor;->close()V

    .line 1077
    .line 1078
    .line 1079
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual/range {v46 .. v46}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1083
    .line 1084
    .line 1085
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1089
    .line 1090
    .line 1091
    if-lez v2, :cond_26

    .line 1092
    .line 1093
    invoke-static {v4, v7, v8}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 1094
    .line 1095
    .line 1096
    :cond_26
    move v1, v2

    .line 1097
    :goto_1e
    add-int v2, v23, v1

    .line 1098
    .line 1099
    move-object/from16 v11, v19

    .line 1100
    .line 1101
    if-lez v1, :cond_27

    .line 1102
    .line 1103
    move-object/from16 v1, v30

    .line 1104
    .line 1105
    move-object/from16 v3, v31

    .line 1106
    .line 1107
    invoke-virtual {v3, v11, v1, v7, v8}, Lׅ/x41;->В(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 1108
    .line 1109
    .line 1110
    goto :goto_1f

    .line 1111
    :cond_27
    move-object/from16 v1, v30

    .line 1112
    .line 1113
    move-object/from16 v3, v31

    .line 1114
    .line 1115
    :goto_1f
    add-int/lit8 v7, v37, 0x1

    .line 1116
    .line 1117
    move-object v13, v1

    .line 1118
    move v9, v2

    .line 1119
    move-object v14, v3

    .line 1120
    move-object v1, v11

    .line 1121
    move-object/from16 v8, v20

    .line 1122
    .line 1123
    move-object/from16 v4, v27

    .line 1124
    .line 1125
    move-object/from16 v11, v28

    .line 1126
    .line 1127
    move-object/from16 v12, v29

    .line 1128
    .line 1129
    move-object/from16 v15, v33

    .line 1130
    .line 1131
    move-object/from16 v3, v34

    .line 1132
    .line 1133
    move-object/from16 v5, v35

    .line 1134
    .line 1135
    move-object/from16 v6, v36

    .line 1136
    .line 1137
    goto/16 :goto_2

    .line 1138
    .line 1139
    :catchall_9
    move-exception v0

    .line 1140
    move-object/from16 v48, v1

    .line 1141
    .line 1142
    move-object/from16 v46, v3

    .line 1143
    .line 1144
    move-object/from16 v4, v28

    .line 1145
    .line 1146
    goto :goto_20

    .line 1147
    :catchall_a
    move-exception v0

    .line 1148
    move-object/from16 v48, v1

    .line 1149
    .line 1150
    move-object/from16 v46, v3

    .line 1151
    .line 1152
    move-object/from16 v4, v28

    .line 1153
    .line 1154
    move-object v1, v0

    .line 1155
    :try_start_12
    throw v1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 1156
    :catchall_b
    move-exception v0

    .line 1157
    :try_start_13
    invoke-static {v9, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1158
    .line 1159
    .line 1160
    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    .line 1161
    :goto_20
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1162
    .line 1163
    .line 1164
    invoke-interface/range {v48 .. v48}, Landroid/database/Cursor;->close()V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual/range {v46 .. v46}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1171
    .line 1172
    .line 1173
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1177
    .line 1178
    .line 1179
    throw v0

    .line 1180
    :cond_28
    move/from16 v23, v9

    .line 1181
    .line 1182
    move-object/from16 v28, v11

    .line 1183
    .line 1184
    move-object/from16 v11, v19

    .line 1185
    .line 1186
    const/4 v3, 0x2

    .line 1187
    const v0, 0x7f0d015b

    .line 1188
    .line 1189
    .line 1190
    invoke-static {v11, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v0

    .line 1194
    if-gtz v23, :cond_29

    .line 1195
    .line 1196
    const/4 v1, 0x2

    .line 1197
    goto :goto_21

    .line 1198
    :cond_29
    const/4 v1, 0x0

    .line 1199
    :goto_21
    invoke-virtual/range {v28 .. v28}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v2

    .line 1203
    invoke-virtual {v2}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v2

    .line 1207
    const v3, 0x7f0d0049

    .line 1208
    .line 1209
    .line 1210
    const/4 v9, 0x0

    .line 1211
    invoke-interface {v0, v3, v1, v9, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1212
    .line 1213
    .line 1214
    return-void
.end method

.method public final y(ILjava/lang/Object;)V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    instance-of v3, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1f

    .line 12
    .line 13
    :cond_0
    check-cast v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 14
    .line 15
    iget-object v3, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 16
    .line 17
    iget-object v4, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 18
    .line 19
    array-length v4, v4

    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    goto/16 :goto_1f

    .line 23
    .line 24
    :cond_1
    iget-object v4, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 25
    .line 26
    iget-object v5, v1, Lׅ/ar;->x:Lׅ/bf1;

    .line 27
    .line 28
    invoke-virtual {v5, v4}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    instance-of v6, v4, Lׅ/bg1;

    .line 33
    .line 34
    if-nez v6, :cond_2

    .line 35
    .line 36
    goto/16 :goto_1f

    .line 37
    .line 38
    :cond_2
    const v6, 0x7f0d0033

    .line 39
    .line 40
    .line 41
    iget-object v7, v1, Lׅ/ar;->K:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v7, v6}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const-string v8, "clean_and_play"

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    invoke-virtual {v3, v8, v9}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    const v10, 0x7f0d00a2

    .line 55
    .line 56
    .line 57
    invoke-interface {v6, v10}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    check-cast v10, Lׅ/m22;

    .line 62
    .line 63
    const-string v11, "playing_entry_id"

    .line 64
    .line 65
    if-eqz v10, :cond_3

    .line 66
    .line 67
    iget-object v14, v10, Lׅ/m22;->Z:Lׅ/ie1;

    .line 68
    .line 69
    instance-of v14, v14, Lׅ/jh1;

    .line 70
    .line 71
    if-eqz v14, :cond_3

    .line 72
    .line 73
    if-nez v8, :cond_3

    .line 74
    .line 75
    invoke-virtual {v10}, Lׅ/m22;->X()J

    .line 76
    .line 77
    .line 78
    move-result-wide v14

    .line 79
    invoke-virtual {v3, v11, v14, v15}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    const-wide/16 v14, 0x0

    .line 84
    .line 85
    :goto_0
    const-string v10, "as_next"

    .line 86
    .line 87
    invoke-virtual {v3, v10, v9}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 88
    .line 89
    .line 90
    move-result v16

    .line 91
    const/4 v12, 0x2

    .line 92
    if-eqz v16, :cond_4

    .line 93
    .line 94
    sget-object v13, Lׅ/p20;->T:Lׅ/mt1;

    .line 95
    .line 96
    iget-boolean v13, v13, Lׅ/hh;->А:Z

    .line 97
    .line 98
    if-eqz v13, :cond_4

    .line 99
    .line 100
    sget-object v13, Lׅ/p20;->R:Lׅ/pt1;

    .line 101
    .line 102
    invoke-virtual {v13, v12}, Lׅ/zf0;->у(I)V

    .line 103
    .line 104
    .line 105
    :cond_4
    iget-object v13, v1, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 106
    .line 107
    const/4 v12, 0x1

    .line 108
    if-nez v8, :cond_5

    .line 109
    .line 110
    sget-object v9, Lׅ/a20;->c:Lׅ/mt1;

    .line 111
    .line 112
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 113
    .line 114
    if-eqz v9, :cond_8

    .line 115
    .line 116
    :cond_5
    sget-object v9, Lׅ/a20;->c:Lׅ/mt1;

    .line 117
    .line 118
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 119
    .line 120
    if-eqz v9, :cond_6

    .line 121
    .line 122
    sget-object v9, Lׅ/p20;->R:Lׅ/pt1;

    .line 123
    .line 124
    iget v9, v9, Lׅ/zf0;->А:I

    .line 125
    .line 126
    if-ne v9, v12, :cond_6

    .line 127
    .line 128
    const/4 v9, 0x1

    .line 129
    goto :goto_1

    .line 130
    :cond_6
    const/4 v9, 0x0

    .line 131
    :goto_1
    invoke-virtual {v5}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 132
    .line 133
    .line 134
    move-result-object v19

    .line 135
    if-eqz v9, :cond_7

    .line 136
    .line 137
    const-wide/16 v14, 0x0

    .line 138
    .line 139
    :cond_7
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {v13, v14, v15}, Lׅ/jh1;->v1(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Z

    .line 143
    .line 144
    .line 145
    :cond_8
    if-nez v8, :cond_9

    .line 146
    .line 147
    const v9, 0x7f0d00a8

    .line 148
    .line 149
    .line 150
    invoke-interface {v6, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    invoke-static {v6}, Lׅ/mr;->X(I)Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-eqz v6, :cond_9

    .line 159
    .line 160
    const/4 v6, 0x1

    .line 161
    goto :goto_2

    .line 162
    :cond_9
    const/4 v6, 0x0

    .line 163
    :goto_2
    check-cast v4, Lׅ/bg1;

    .line 164
    .line 165
    invoke-virtual {v5}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    const/4 v14, 0x0

    .line 173
    invoke-virtual {v3, v10, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    const/4 v14, 0x0

    .line 178
    const/4 v15, -0x1

    .line 179
    invoke-interface {v4, v13, v2, v14, v15}, Lׅ/bg1;->D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    if-nez v2, :cond_a

    .line 184
    .line 185
    :goto_3
    move-object/from16 v40, v3

    .line 186
    .line 187
    move-object/from16 v26, v5

    .line 188
    .line 189
    move-object/from16 v39, v7

    .line 190
    .line 191
    move/from16 v32, v8

    .line 192
    .line 193
    goto/16 :goto_1d

    .line 194
    .line 195
    :cond_a
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-nez v4, :cond_b

    .line 200
    .line 201
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 202
    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_b
    move-object/from16 v26, v5

    .line 206
    .line 207
    const-wide/16 v14, 0x0

    .line 208
    .line 209
    invoke-virtual {v3, v11, v14, v15}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 210
    .line 211
    .line 212
    move-result-wide v4

    .line 213
    cmp-long v11, v4, v14

    .line 214
    .line 215
    if-eqz v11, :cond_c

    .line 216
    .line 217
    const/4 v14, 0x0

    .line 218
    goto :goto_4

    .line 219
    :cond_c
    const/4 v14, 0x1

    .line 220
    :goto_4
    invoke-virtual {v13}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 221
    .line 222
    .line 223
    move-result-object v15

    .line 224
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 228
    .line 229
    .line 230
    if-eqz v14, :cond_10

    .line 231
    .line 232
    invoke-virtual {v9}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 233
    .line 234
    .line 235
    move-result-object v20

    .line 236
    const-string v9, "COUNT(*)"

    .line 237
    .line 238
    filled-new-array {v9}, [Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v21

    .line 242
    const/16 v24, 0x0

    .line 243
    .line 244
    const/16 v25, 0x0

    .line 245
    .line 246
    const-string v22, "folder_files.played_at < queue.created_at"

    .line 247
    .line 248
    const/16 v23, 0x0

    .line 249
    .line 250
    move-object/from16 v19, v13

    .line 251
    .line 252
    invoke-virtual/range {v19 .. v25}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 253
    .line 254
    .line 255
    move-result-object v9

    .line 256
    if-eqz v9, :cond_e

    .line 257
    .line 258
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 259
    .line 260
    .line 261
    move-result v14

    .line 262
    if-eqz v14, :cond_d

    .line 263
    .line 264
    const/4 v14, 0x0

    .line 265
    invoke-interface {v9, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 266
    .line 267
    .line 268
    move-result v19

    .line 269
    goto :goto_5

    .line 270
    :cond_d
    const/16 v19, 0x0

    .line 271
    .line 272
    :goto_5
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 273
    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_e
    const/16 v19, 0x0

    .line 277
    .line 278
    :goto_6
    if-nez v19, :cond_10

    .line 279
    .line 280
    sget-object v9, Lׅ/a20;->c:Lׅ/mt1;

    .line 281
    .line 282
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 283
    .line 284
    if-nez v9, :cond_f

    .line 285
    .line 286
    sget-object v9, Lׅ/a20;->с:Lׅ/mt1;

    .line 287
    .line 288
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 289
    .line 290
    if-nez v9, :cond_10

    .line 291
    .line 292
    :cond_f
    move v14, v8

    .line 293
    const-wide/16 v8, 0x0

    .line 294
    .line 295
    invoke-static {v13, v8, v9}, Lׅ/jh1;->v1(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Z

    .line 296
    .line 297
    .line 298
    goto :goto_7

    .line 299
    :cond_10
    move v14, v8

    .line 300
    const-wide/16 v8, 0x0

    .line 301
    .line 302
    :goto_7
    const-string v12, "SELECT COUNT(*) FROM queue"

    .line 303
    .line 304
    const-string v1, "RestQueue"

    .line 305
    .line 306
    move/from16 v27, v10

    .line 307
    .line 308
    move/from16 v28, v11

    .line 309
    .line 310
    invoke-static {v1, v15, v12, v8, v9}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 311
    .line 312
    .line 313
    move-result-wide v10

    .line 314
    long-to-int v8, v10

    .line 315
    const-wide/16 v9, 0x1

    .line 316
    .line 317
    if-eqz v6, :cond_11

    .line 318
    .line 319
    if-lez v8, :cond_11

    .line 320
    .line 321
    const-string v8, "DROP TABLE IF EXISTS temp_queue_shuffle_order"

    .line 322
    .line 323
    invoke-virtual {v15, v8}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v8

    .line 330
    filled-new-array {v8}, [Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    const-string v11, "CREATE TEMP TABLE temp_queue_shuffle_order AS SELECT queue._id FROM queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id  WHERE queue._id=? OR folder_files.played_at >= queue.created_at OR queue.created_at=0 ORDER BY queue.shuffle_order, queue.sort"

    .line 335
    .line 336
    invoke-virtual {v15, v11, v8}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    const-string v8, "SELECT COUNT(*) FROM temp_queue_shuffle_order"

    .line 340
    .line 341
    const-wide/16 v11, 0x0

    .line 342
    .line 343
    invoke-static {v1, v15, v8, v11, v12}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 344
    .line 345
    .line 346
    move-result-wide v19

    .line 347
    add-long v11, v19, v9

    .line 348
    .line 349
    const-string v8, "UPDATE queue SET shuffle_order=ABS(MAX(shuffle_order, -9223372036854775807))"

    .line 350
    .line 351
    invoke-virtual {v15, v8}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    new-instance v8, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    move-wide/from16 v29, v9

    .line 357
    .line 358
    const-string v9, "UPDATE queue SET shuffle_order=(SELECT rowid-"

    .line 359
    .line 360
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v8, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    const-string v9, " FROM temp_queue_shuffle_order WHERE temp_queue_shuffle_order._id=queue._id) WHERE _id IN (SELECT _id FROM temp_queue_shuffle_order)"

    .line 367
    .line 368
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v8

    .line 375
    invoke-virtual {v15, v8}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_11
    move-wide/from16 v29, v9

    .line 380
    .line 381
    :goto_8
    const-string v8, "queue.folder_file_id"

    .line 382
    .line 383
    invoke-static {v8}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v8

    .line 387
    const-string v9, "queue.sort"

    .line 388
    .line 389
    invoke-static {v9}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v9

    .line 393
    const-string v10, "queue.created_at"

    .line 394
    .line 395
    invoke-static {v10}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v10

    .line 399
    const-string v11, "queue.shuffle_order"

    .line 400
    .line 401
    invoke-static {v11}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v11

    .line 405
    if-eqz v27, :cond_12

    .line 406
    .line 407
    const-string v12, "?"

    .line 408
    .line 409
    :goto_9
    move-object/from16 v31, v13

    .line 410
    .line 411
    goto :goto_a

    .line 412
    :cond_12
    const-string v12, "ABS(MAX(-9223372036854775807, RANDOM()))"

    .line 413
    .line 414
    goto :goto_9

    .line 415
    :goto_a
    const-string v13, "\n            INSERT INTO queue ("

    .line 416
    .line 417
    move/from16 v32, v14

    .line 418
    .line 419
    const-string v14, ",\n                                            "

    .line 420
    .line 421
    invoke-static {v13, v8, v14, v9, v14}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    move-result-object v8

    .line 425
    const-string v9, "\n                                        ) VALUES ( ?, ?, ?, "

    .line 426
    .line 427
    invoke-static {v8, v10, v14, v11, v9}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    const-string v9, " )"

    .line 434
    .line 435
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v8

    .line 442
    invoke-virtual {v15, v8}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 443
    .line 444
    .line 445
    move-result-object v8

    .line 446
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 447
    .line 448
    .line 449
    move-result-wide v9

    .line 450
    const-string v11, "SELECT IFNULL(MAX(sort), -1) FROM queue"

    .line 451
    .line 452
    invoke-virtual {v15, v11}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 453
    .line 454
    .line 455
    move-result-object v11

    .line 456
    :try_start_0
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 457
    .line 458
    .line 459
    move-result-wide v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 460
    invoke-interface {v11}, Ljava/io/Closeable;->close()V

    .line 461
    .line 462
    .line 463
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 464
    .line 465
    .line 466
    move-result v11

    .line 467
    const-wide/16 v33, -0x1

    .line 468
    .line 469
    const-wide/16 v35, 0x0

    .line 470
    .line 471
    if-eqz v27, :cond_15

    .line 472
    .line 473
    cmp-long v14, v12, v33

    .line 474
    .line 475
    if-lez v14, :cond_15

    .line 476
    .line 477
    const-string v14, "UPDATE queue SET sort=sort+? WHERE sort > ?"

    .line 478
    .line 479
    invoke-virtual {v15, v14}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 480
    .line 481
    .line 482
    move-result-object v14

    .line 483
    if-eqz v28, :cond_13

    .line 484
    .line 485
    :try_start_1
    const-string v20, "RestQueue"

    .line 486
    .line 487
    const-string v21, "SELECT sort FROM queue WHERE _id=?"

    .line 488
    .line 489
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v6

    .line 493
    filled-new-array {v6}, [Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v22

    .line 497
    const-wide/high16 v23, -0x8000000000000000L

    .line 498
    .line 499
    move-object/from16 v19, v15

    .line 500
    .line 501
    invoke-static/range {v19 .. v24}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 502
    .line 503
    .line 504
    move-result-wide v20

    .line 505
    :goto_b
    move-object/from16 v39, v7

    .line 506
    .line 507
    move-wide/from16 v37, v12

    .line 508
    .line 509
    move-wide/from16 v12, v20

    .line 510
    .line 511
    goto :goto_d

    .line 512
    :goto_c
    move-object v1, v0

    .line 513
    goto :goto_10

    .line 514
    :cond_13
    invoke-static {v15, v6}, Lׅ/jh1;->w1(Landroid/database/sqlite/SQLiteDatabase;Z)J

    .line 515
    .line 516
    .line 517
    move-result-wide v20

    .line 518
    goto :goto_b

    .line 519
    :goto_d
    sub-long v6, v37, v12

    .line 520
    .line 521
    move-object/from16 v40, v3

    .line 522
    .line 523
    move-wide/from16 v41, v4

    .line 524
    .line 525
    const-wide/16 v3, 0x0

    .line 526
    .line 527
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 528
    .line 529
    .line 530
    move-result-wide v5

    .line 531
    const-wide/high16 v3, -0x8000000000000000L

    .line 532
    .line 533
    cmp-long v7, v12, v3

    .line 534
    .line 535
    if-eqz v7, :cond_14

    .line 536
    .line 537
    const-string v20, "RestQueue"

    .line 538
    .line 539
    const-string v21, "SELECT shuffle_order FROM queue WHERE sort=?"

    .line 540
    .line 541
    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    filled-new-array {v3}, [Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object v22

    .line 549
    move-object/from16 v19, v15

    .line 550
    .line 551
    move-wide/from16 v23, v35

    .line 552
    .line 553
    invoke-static/range {v19 .. v24}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 554
    .line 555
    .line 556
    move-result-wide v35

    .line 557
    int-to-long v3, v11

    .line 558
    const/4 v7, 0x1

    .line 559
    invoke-virtual {v14, v7, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 560
    .line 561
    .line 562
    const/4 v3, 0x2

    .line 563
    invoke-virtual {v14, v3, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v14}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 567
    .line 568
    .line 569
    add-long v3, v12, v29

    .line 570
    .line 571
    move-wide/from16 v33, v12

    .line 572
    .line 573
    goto :goto_e

    .line 574
    :catchall_0
    move-exception v0

    .line 575
    goto :goto_c

    .line 576
    :cond_14
    move-object/from16 v19, v15

    .line 577
    .line 578
    move-wide/from16 v3, v29

    .line 579
    .line 580
    :goto_e
    add-long v5, v5, v29

    .line 581
    .line 582
    int-to-long v11, v11

    .line 583
    invoke-static {v5, v6, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 584
    .line 585
    .line 586
    move-result-wide v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 587
    add-long/2addr v5, v3

    .line 588
    const/4 v7, 0x0

    .line 589
    invoke-static {v14, v7}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 590
    .line 591
    .line 592
    move-object/from16 v15, v19

    .line 593
    .line 594
    :goto_f
    move-wide/from16 v11, v35

    .line 595
    .line 596
    goto :goto_14

    .line 597
    :goto_10
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 598
    :catchall_1
    move-exception v0

    .line 599
    invoke-static {v14, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 600
    .line 601
    .line 602
    throw v0

    .line 603
    :cond_15
    move-object/from16 v40, v3

    .line 604
    .line 605
    move-wide/from16 v41, v4

    .line 606
    .line 607
    move-object/from16 v39, v7

    .line 608
    .line 609
    move-wide/from16 v37, v12

    .line 610
    .line 611
    move-object/from16 v19, v15

    .line 612
    .line 613
    if-eqz v27, :cond_16

    .line 614
    .line 615
    int-to-long v5, v11

    .line 616
    move-object/from16 v15, v19

    .line 617
    .line 618
    move-wide/from16 v3, v29

    .line 619
    .line 620
    goto :goto_f

    .line 621
    :cond_16
    cmp-long v3, v37, v33

    .line 622
    .line 623
    if-gez v3, :cond_17

    .line 624
    .line 625
    :goto_11
    const/4 v3, 0x2

    .line 626
    goto :goto_12

    .line 627
    :cond_17
    move-wide/from16 v33, v37

    .line 628
    .line 629
    goto :goto_11

    .line 630
    :goto_12
    if-ne v0, v3, :cond_19

    .line 631
    .line 632
    if-eqz v28, :cond_18

    .line 633
    .line 634
    invoke-static/range {v41 .. v42}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    filled-new-array {v3}, [Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v22

    .line 642
    const-wide/high16 v23, -0x8000000000000000L

    .line 643
    .line 644
    const-string v20, "RestQueue"

    .line 645
    .line 646
    const-string v21, "SELECT sort FROM queue WHERE _id=?"

    .line 647
    .line 648
    invoke-static/range {v19 .. v24}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 649
    .line 650
    .line 651
    move-result-wide v3

    .line 652
    move-object/from16 v15, v19

    .line 653
    .line 654
    goto :goto_13

    .line 655
    :cond_18
    move-object/from16 v15, v19

    .line 656
    .line 657
    invoke-static {v15, v6}, Lׅ/jh1;->w1(Landroid/database/sqlite/SQLiteDatabase;Z)J

    .line 658
    .line 659
    .line 660
    move-result-wide v3

    .line 661
    goto :goto_13

    .line 662
    :cond_19
    move-object/from16 v15, v19

    .line 663
    .line 664
    const-wide/16 v3, 0x0

    .line 665
    .line 666
    :goto_13
    sub-long v12, v37, v3

    .line 667
    .line 668
    const-wide/16 v5, 0x0

    .line 669
    .line 670
    invoke-static {v5, v6, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 671
    .line 672
    .line 673
    move-result-wide v12

    .line 674
    cmp-long v5, v3, v29

    .line 675
    .line 676
    if-gez v5, :cond_1a

    .line 677
    .line 678
    move-wide/from16 v3, v29

    .line 679
    .line 680
    :cond_1a
    add-long v12, v12, v29

    .line 681
    .line 682
    int-to-long v5, v11

    .line 683
    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 684
    .line 685
    .line 686
    move-result-wide v5

    .line 687
    add-long/2addr v5, v3

    .line 688
    goto :goto_f

    .line 689
    :goto_14
    const/4 v14, 0x0

    .line 690
    :cond_1b
    :goto_15
    :try_start_3
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 691
    .line 692
    .line 693
    move-result v7

    .line 694
    if-eqz v7, :cond_21

    .line 695
    .line 696
    const/4 v7, 0x1

    .line 697
    invoke-interface {v2, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 698
    .line 699
    .line 700
    move-result v13

    .line 701
    if-eqz v13, :cond_1c

    .line 702
    .line 703
    goto :goto_15

    .line 704
    :cond_1c
    sget-object v7, Lׅ/a20;->P:Lׅ/mt1;

    .line 705
    .line 706
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 707
    .line 708
    const/4 v13, 0x3

    .line 709
    if-nez v7, :cond_1d

    .line 710
    .line 711
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 712
    .line 713
    .line 714
    move-result v7

    .line 715
    if-nez v7, :cond_1b

    .line 716
    .line 717
    :cond_1d
    move/from16 v19, v14

    .line 718
    .line 719
    const/4 v7, 0x0

    .line 720
    goto :goto_16

    .line 721
    :catchall_2
    move-exception v0

    .line 722
    goto/16 :goto_20

    .line 723
    .line 724
    :goto_16
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 725
    .line 726
    .line 727
    move-result-wide v13

    .line 728
    const/4 v7, 0x1

    .line 729
    invoke-virtual {v8, v7, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 730
    .line 731
    .line 732
    const/4 v7, 0x2

    .line 733
    if-ne v0, v7, :cond_1e

    .line 734
    .line 735
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 736
    .line 737
    .line 738
    move-result-wide v13

    .line 739
    move-wide/from16 v21, v5

    .line 740
    .line 741
    sub-long v5, v21, v3

    .line 742
    .line 743
    long-to-double v5, v5

    .line 744
    mul-double v13, v13, v5

    .line 745
    .line 746
    long-to-double v5, v3

    .line 747
    add-double/2addr v13, v5

    .line 748
    invoke-static {v13, v14}, Ljava/lang/Math;->round(D)J

    .line 749
    .line 750
    .line 751
    move-result-wide v5

    .line 752
    :goto_17
    const/4 v7, 0x2

    .line 753
    goto :goto_18

    .line 754
    :cond_1e
    move-wide/from16 v21, v5

    .line 755
    .line 756
    add-long v33, v33, v29

    .line 757
    .line 758
    move-wide/from16 v5, v33

    .line 759
    .line 760
    goto :goto_17

    .line 761
    :goto_18
    invoke-virtual {v8, v7, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 762
    .line 763
    .line 764
    const/4 v7, 0x3

    .line 765
    invoke-virtual {v8, v7, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 766
    .line 767
    .line 768
    if-eqz v27, :cond_1f

    .line 769
    .line 770
    const/4 v7, 0x4

    .line 771
    invoke-virtual {v8, v7, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 772
    .line 773
    .line 774
    :cond_1f
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 775
    .line 776
    .line 777
    move-result-wide v13

    .line 778
    const-wide/16 v17, 0x0

    .line 779
    .line 780
    cmp-long v7, v13, v17

    .line 781
    .line 782
    if-lez v7, :cond_20

    .line 783
    .line 784
    add-int/lit8 v14, v19, 0x1

    .line 785
    .line 786
    move-wide/from16 v33, v5

    .line 787
    .line 788
    :goto_19
    move-wide/from16 v5, v21

    .line 789
    .line 790
    goto :goto_15

    .line 791
    :cond_20
    move-wide/from16 v33, v5

    .line 792
    .line 793
    move/from16 v14, v19

    .line 794
    .line 795
    goto :goto_19

    .line 796
    :cond_21
    move/from16 v19, v14

    .line 797
    .line 798
    if-lez v19, :cond_23

    .line 799
    .line 800
    const/4 v3, 0x2

    .line 801
    if-ne v0, v3, :cond_22

    .line 802
    .line 803
    const-string v0, "DROP TABLE IF EXISTS temp_queue_seq"

    .line 804
    .line 805
    invoke-virtual {v15, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    const-string v0, "CREATE TEMPORARY TABLE temp_queue_seq (_id INTEGER, sort INTEGER PRIMARY KEY AUTOINCREMENT)"

    .line 809
    .line 810
    invoke-virtual {v15, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 811
    .line 812
    .line 813
    const-string v0, "INSERT INTO temp_queue_seq SELECT _id, NULL FROM queue ORDER BY sort"

    .line 814
    .line 815
    invoke-virtual {v15, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    const-string v0, "UPDATE queue SET sort=(SELECT sort-1 FROM temp_queue_seq WHERE temp_queue_seq._id=queue._id)"

    .line 819
    .line 820
    invoke-virtual {v15, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 821
    .line 822
    .line 823
    const-string v0, "DROP TABLE temp_queue_seq"

    .line 824
    .line 825
    invoke-virtual {v15, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 826
    .line 827
    .line 828
    :cond_22
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 829
    .line 830
    .line 831
    :cond_23
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 832
    .line 833
    .line 834
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 835
    .line 836
    .line 837
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 838
    .line 839
    .line 840
    if-lez v19, :cond_24

    .line 841
    .line 842
    if-eqz v28, :cond_24

    .line 843
    .line 844
    if-eqz v28, :cond_24

    .line 845
    .line 846
    invoke-virtual/range {v31 .. v31}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 851
    .line 852
    .line 853
    const-string v2, "UPDATE queue SET created_at=0 WHERE _id=?"

    .line 854
    .line 855
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 856
    .line 857
    .line 858
    move-result-object v2

    .line 859
    move-wide/from16 v3, v41

    .line 860
    .line 861
    const/4 v7, 0x1

    .line 862
    invoke-virtual {v2, v7, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 863
    .line 864
    .line 865
    :try_start_4
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 866
    .line 867
    .line 868
    :goto_1a
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 869
    .line 870
    .line 871
    goto :goto_1c

    .line 872
    :catchall_3
    move-exception v0

    .line 873
    goto :goto_1b

    .line 874
    :catch_0
    move-exception v0

    .line 875
    :try_start_5
    const-string v3, ""

    .line 876
    .line 877
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 878
    .line 879
    .line 880
    goto :goto_1a

    .line 881
    :goto_1b
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 882
    .line 883
    .line 884
    throw v0

    .line 885
    :cond_24
    :goto_1c
    move/from16 v15, v19

    .line 886
    .line 887
    :goto_1d
    if-lez v15, :cond_26

    .line 888
    .line 889
    const v0, 0x7f0d0034

    .line 890
    .line 891
    .line 892
    move-object/from16 v1, v39

    .line 893
    .line 894
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 895
    .line 896
    .line 897
    move-result-object v0

    .line 898
    const v2, 0x7f0d00d1

    .line 899
    .line 900
    .line 901
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 902
    .line 903
    const/4 v14, 0x0

    .line 904
    invoke-interface {v0, v2, v14, v14, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 905
    .line 906
    .line 907
    const v2, 0x7f0d015b

    .line 908
    .line 909
    .line 910
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 911
    .line 912
    .line 913
    move-result-object v2

    .line 914
    const v3, 0x7f0d0049

    .line 915
    .line 916
    .line 917
    invoke-virtual/range {v26 .. v26}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 918
    .line 919
    .line 920
    move-result-object v4

    .line 921
    invoke-interface {v2, v3, v14, v14, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 922
    .line 923
    .line 924
    if-eqz v32, :cond_25

    .line 925
    .line 926
    const-string v2, "play_in_shuffle_mode"

    .line 927
    .line 928
    move-object/from16 v3, v40

    .line 929
    .line 930
    invoke-virtual {v3, v2, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 931
    .line 932
    .line 933
    move-result v2

    .line 934
    invoke-virtual/range {v26 .. v26}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 935
    .line 936
    .line 937
    move-result-object v4

    .line 938
    invoke-virtual {v4}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 939
    .line 940
    .line 941
    move-result-object v4

    .line 942
    invoke-virtual {v4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 943
    .line 944
    .line 945
    move-result-object v4

    .line 946
    const-string v5, "shf"

    .line 947
    .line 948
    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v2

    .line 952
    invoke-virtual {v4, v5, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 953
    .line 954
    .line 955
    move-result-object v2

    .line 956
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 957
    .line 958
    .line 959
    move-result-object v2

    .line 960
    const v4, 0x7f0d00ca

    .line 961
    .line 962
    .line 963
    invoke-interface {v0, v4, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 964
    .line 965
    .line 966
    goto :goto_1e

    .line 967
    :cond_25
    move-object/from16 v3, v40

    .line 968
    .line 969
    :goto_1e
    const-string v0, "no_toast"

    .line 970
    .line 971
    invoke-virtual {v3, v0, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 972
    .line 973
    .line 974
    move-result v0

    .line 975
    if-nez v0, :cond_26

    .line 976
    .line 977
    invoke-virtual/range {v26 .. v26}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 978
    .line 979
    .line 980
    move-result-object v0

    .line 981
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    const v2, 0x7f0d015d

    .line 986
    .line 987
    .line 988
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 989
    .line 990
    .line 991
    move-result-object v2

    .line 992
    new-instance v3, Lׅ/n12;

    .line 993
    .line 994
    const v4, 0x7f080044

    .line 995
    .line 996
    .line 997
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v4

    .line 1001
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1002
    .line 1003
    const-string v6, "<a href=\'msg/bus_gui/cmd_nav_to_lib?uri="

    .line 1004
    .line 1005
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v0

    .line 1012
    invoke-static {v0}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v0

    .line 1016
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1017
    .line 1018
    .line 1019
    const-string v0, "\'>"

    .line 1020
    .line 1021
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1022
    .line 1023
    .line 1024
    const v0, 0x7f0804a7

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1032
    .line 1033
    .line 1034
    const-string v0, "</a>"

    .line 1035
    .line 1036
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v0

    .line 1043
    invoke-direct {v3, v4, v0}, Lׅ/n12;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1044
    .line 1045
    .line 1046
    const v0, 0x7f0d0056

    .line 1047
    .line 1048
    .line 1049
    const v1, 0x7f01013a

    .line 1050
    .line 1051
    .line 1052
    const/16 v4, 0x7d0

    .line 1053
    .line 1054
    invoke-interface {v2, v0, v1, v4, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1055
    .line 1056
    .line 1057
    :cond_26
    :goto_1f
    return-void

    .line 1058
    :goto_20
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1059
    .line 1060
    .line 1061
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 1062
    .line 1063
    .line 1064
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1065
    .line 1066
    .line 1067
    throw v0

    .line 1068
    :catchall_4
    move-exception v0

    .line 1069
    move-object v1, v0

    .line 1070
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 1071
    :catchall_5
    move-exception v0

    .line 1072
    invoke-static {v11, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1073
    .line 1074
    .line 1075
    throw v0
.end method

.method public final А(Ljava/lang/Object;)V
    .locals 12

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f080522

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v3, p1, Ljava/lang/String;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    check-cast p1, Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    const-string v1, "dialog_default_text_versioning"

    .line 29
    .line 30
    invoke-virtual {v0, v1, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    move-object v1, p1

    .line 34
    :cond_0
    new-instance p1, Landroid/content/ContentValues;

    .line 35
    .line 36
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v5

    .line 43
    const-wide/16 v7, 0x3e8

    .line 44
    .line 45
    div-long/2addr v5, v7

    .line 46
    const-string v3, "playlists.created_at"

    .line 47
    .line 48
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-virtual {p1, v3, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 57
    .line 58
    .line 59
    const-string v3, "playlists.mtime"

    .line 60
    .line 61
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 70
    .line 71
    .line 72
    const-string v3, "playlists.dur_meta"

    .line 73
    .line 74
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const-string v5, "-:--"

    .line 79
    .line 80
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const v3, 0x7f08003a

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    const-string v5, "dialog_title"

    .line 91
    .line 92
    invoke-virtual {v0, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v3, "playlists.playlist"

    .line 96
    .line 97
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    const-string v5, "dialog_edit_field"

    .line 102
    .line 103
    invoke-virtual {v0, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string v3, "dialog_default_text"

    .line 107
    .line 108
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const v1, 0x7f08003b

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const-string v3, "dialog_message"

    .line 119
    .line 120
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    new-instance v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 124
    .line 125
    iget-object v1, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 126
    .line 127
    invoke-virtual {v1}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    new-array v3, v4, [J

    .line 136
    .line 137
    invoke-direct {v9, v1, v3, p1, v0}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 138
    .line 139
    .line 140
    move-object p1, v2

    .line 141
    check-cast p1, Lcom/maxmpz/widget/StateBus;

    .line 142
    .line 143
    const v0, 0x7f0d030a

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    check-cast p1, Landroid/app/Activity;

    .line 151
    .line 152
    if-eqz p1, :cond_1

    .line 153
    .line 154
    move-object v5, p1

    .line 155
    goto :goto_0

    .line 156
    :cond_1
    move-object v5, v2

    .line 157
    :goto_0
    const/4 v10, 0x0

    .line 158
    const/4 v11, 0x0

    .line 159
    const-string v6, "dialogs.EditNameActivity"

    .line 160
    .line 161
    const/4 v7, 0x0

    .line 162
    const/4 v8, 0x0

    .line 163
    invoke-static/range {v5 .. v11}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method public final К()V
    .locals 8

    .line 1
    const v0, 0x7f0d0033

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v2, 0x7f0d00a2

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/m22;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    sget-object v2, Lׅ/a20;->l:Lׅ/mt1;

    .line 23
    .line 24
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 25
    .line 26
    const-wide/16 v3, 0x0

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v5, "SELECT multi_artists.artist_id FROM multi_artists INNER JOIN artists ON artists._id=multi_artists.artist_id  WHERE multi_artists.file_id=? AND artists.is_unsplit=0 ORDER BY multi_artists._id"

    .line 37
    .line 38
    invoke-virtual {v2, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    :try_start_0
    iget-wide v5, v0, Lׅ/m22;->В:J

    .line 43
    .line 44
    const/4 v7, 0x1

    .line 45
    invoke-virtual {v2, v7, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 46
    .line 47
    .line 48
    :try_start_1
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 49
    .line 50
    .line 51
    move-result-wide v5
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception v5

    .line 54
    :try_start_2
    const-string v6, "DataCmdExecutor"

    .line 55
    .line 56
    const-string v7, ""

    .line 57
    .line 58
    invoke-static {v6, v7, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    goto :goto_2

    .line 64
    :catch_0
    :goto_0
    move-wide v5, v3

    .line 65
    :goto_1
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 66
    .line 67
    .line 68
    goto :goto_4

    .line 69
    :goto_2
    if-eqz v2, :cond_1

    .line 70
    .line 71
    :try_start_3
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :catchall_2
    move-exception v1

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    :goto_3
    throw v0

    .line 80
    :cond_2
    move-wide v5, v3

    .line 81
    :goto_4
    cmp-long v2, v5, v3

    .line 82
    .line 83
    if-nez v2, :cond_3

    .line 84
    .line 85
    iget-wide v5, v0, Lׅ/m22;->A:J

    .line 86
    .line 87
    :cond_3
    const v0, 0x7f0d015d

    .line 88
    .line 89
    .line 90
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v1, 0x7f0d007a

    .line 95
    .line 96
    .line 97
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const/4 v3, 0x0

    .line 102
    invoke-interface {v0, v1, v3, v3, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final Н(II[Ljava/lang/Object;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    const-string v2, "path"

    .line 6
    .line 7
    array-length v3, v0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    if-lt v3, v5, :cond_0

    .line 11
    .line 12
    aget-object v3, v0, v4

    .line 13
    .line 14
    instance-of v6, v3, Landroid/net/Uri;

    .line 15
    .line 16
    if-eqz v6, :cond_0

    .line 17
    .line 18
    check-cast v3, Landroid/net/Uri;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    :goto_0
    array-length v6, v0

    .line 23
    const/4 v7, 0x2

    .line 24
    if-lt v6, v7, :cond_1

    .line 25
    .line 26
    aget-object v0, v0, v5

    .line 27
    .line 28
    instance-of v6, v0, Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v6, :cond_1

    .line 31
    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const-string v0, "unknown"

    .line 36
    .line 37
    :goto_1
    new-instance v6, Landroid/os/Bundle;

    .line 38
    .line 39
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v7, "cause"

    .line 43
    .line 44
    invoke-virtual {v6, v7, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    if-eqz v3, :cond_5

    .line 48
    .line 49
    iget-object v0, v1, Lׅ/ar;->x:Lׅ/bf1;

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    instance-of v8, v7, Lׅ/pe1;

    .line 56
    .line 57
    const-wide/16 v9, 0x0

    .line 58
    .line 59
    if-nez v8, :cond_3

    .line 60
    .line 61
    instance-of v8, v7, Lׅ/te1;

    .line 62
    .line 63
    if-eqz v8, :cond_2

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move-wide v7, v9

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    :goto_2
    invoke-interface {v7, v3}, Lׅ/rg1;->х(Landroid/net/Uri;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v7

    .line 72
    :goto_3
    cmp-long v11, v7, v9

    .line 73
    .line 74
    if-eqz v11, :cond_5

    .line 75
    .line 76
    :try_start_0
    iget-object v12, v1, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 77
    .line 78
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object v13

    .line 86
    filled-new-array {v2}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v14

    .line 90
    const-string v15, "_id=?"

    .line 91
    .line 92
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    filled-new-array {v0}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v16

    .line 100
    const/16 v17, 0x0

    .line 101
    .line 102
    const/16 v18, 0x0

    .line 103
    .line 104
    invoke-virtual/range {v12 .. v18}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 105
    .line 106
    .line 107
    move-result-object v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 108
    if-eqz v9, :cond_4

    .line 109
    .line 110
    :try_start_1
    invoke-interface {v9}, Landroid/database/Cursor;->moveToFirst()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_4

    .line 115
    .line 116
    invoke-interface {v9, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    if-nez v10, :cond_4

    .line 127
    .line 128
    invoke-virtual {v6, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :catchall_0
    move-exception v0

    .line 133
    move-object v2, v0

    .line 134
    :try_start_2
    invoke-interface {v9}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :catchall_1
    move-exception v0

    .line 139
    :try_start_3
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    :goto_4
    throw v2

    .line 143
    :catchall_2
    move-exception v0

    .line 144
    goto :goto_6

    .line 145
    :cond_4
    :goto_5
    if-eqz v9, :cond_5

    .line 146
    .line 147
    invoke-interface {v9}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 148
    .line 149
    .line 150
    goto :goto_7

    .line 151
    :goto_6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    const-string v9, "handleRequestRescan uri="

    .line 154
    .line 155
    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v3, " folderId="

    .line 162
    .line 163
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    const-string v3, "DataCmdExecutor"

    .line 174
    .line 175
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 176
    .line 177
    .line 178
    :cond_5
    :goto_7
    if-nez p1, :cond_6

    .line 179
    .line 180
    const/4 v0, 0x1

    .line 181
    :goto_8
    move/from16 v2, p2

    .line 182
    .line 183
    goto :goto_9

    .line 184
    :cond_6
    const/4 v0, 0x0

    .line 185
    goto :goto_8

    .line 186
    :goto_9
    if-ne v2, v5, :cond_7

    .line 187
    .line 188
    const/4 v2, 0x1

    .line 189
    goto :goto_a

    .line 190
    :cond_7
    const/4 v2, 0x0

    .line 191
    :goto_a
    if-eqz v0, :cond_8

    .line 192
    .line 193
    const-string v0, "fastScan"

    .line 194
    .line 195
    invoke-virtual {v6, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 196
    .line 197
    .line 198
    :cond_8
    if-eqz v2, :cond_9

    .line 199
    .line 200
    const-string v0, "resolvePlaylists"

    .line 201
    .line 202
    invoke-virtual {v6, v0, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 203
    .line 204
    .line 205
    :cond_9
    iget-object v0, v1, Lׅ/ar;->K:Landroid/content/Context;

    .line 206
    .line 207
    const v2, 0x7f0d015c

    .line 208
    .line 209
    .line 210
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    const v2, 0x7f0d0040

    .line 215
    .line 216
    .line 217
    invoke-interface {v0, v2, v4, v4, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method public final Р(Ljava/lang/Object;Z)Z
    .locals 10

    .line 1
    instance-of v0, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    check-cast p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 9
    .line 10
    iget-object v2, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 11
    .line 12
    iget-object v3, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 13
    .line 14
    iget-object v4, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 15
    .line 16
    invoke-virtual {v4, v2}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    new-instance v5, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v6, "where"

    .line 26
    .line 27
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-nez v7, :cond_0

    .line 36
    .line 37
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v6, " "

    .line 41
    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, "whereArgs"

    .line 46
    .line 47
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v6, 0x0

    .line 53
    :goto_0
    iget-object v7, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 54
    .line 55
    const-string v8, "_id"

    .line 56
    .line 57
    array-length v9, v7

    .line 58
    invoke-static {v5, v8, v7, v1, v9}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 59
    .line 60
    .line 61
    if-eqz v4, :cond_3

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/content/ContentValues;->size()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-lez v7, :cond_3

    .line 70
    .line 71
    iget-object v7, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 72
    .line 73
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v7, v2, v0, v5, v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iget-object v2, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 82
    .line 83
    iget-object v5, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 84
    .line 85
    if-eqz v2, :cond_1

    .line 86
    .line 87
    invoke-virtual {v2, v5, p1, v0}, Lׅ/uy1;->x(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V

    .line 88
    .line 89
    .line 90
    :cond_1
    if-nez p2, :cond_2

    .line 91
    .line 92
    if-lez v0, :cond_2

    .line 93
    .line 94
    const-string p1, "arg1"

    .line 95
    .line 96
    invoke-virtual {v3, p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    const-string p2, "arg2"

    .line 101
    .line 102
    invoke-virtual {v3, p2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    const v2, 0x7f0d015b

    .line 107
    .line 108
    .line 109
    invoke-static {v5, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    const v3, 0x7f0d0049

    .line 114
    .line 115
    .line 116
    invoke-interface {v2, v3, p1, p2, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_2
    if-lez v0, :cond_3

    .line 120
    .line 121
    const/4 p1, 0x1

    .line 122
    return p1

    .line 123
    :cond_3
    return v1
.end method

.method public final Х(I)V
    .locals 12

    .line 1
    new-instance v0, Lcom/maxmpz/preference/PrefSearchIndexer;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/preference/PrefSearchIndexer;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    const-string v3, "PrefSearchIndexer"

    .line 11
    .line 12
    const-string v4, "DELETE FROM pref_search"

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    const/4 v6, 0x0

    .line 16
    iget-object v7, v0, Lׅ/de;->В:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v8, v0, Lcom/maxmpz/preference/PrefSearchIndexer;->х:Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    const-string v9, "DELETE FROM pref_search_fts WHERE docid IN (SELECT _id FROM pref_search"

    .line 23
    .line 24
    const-string v10, " WHERE pref_uri LIKE \'"

    .line 25
    .line 26
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 27
    .line 28
    .line 29
    :try_start_0
    invoke-static {v7, p1}, Lׅ/h0;->O(Landroid/content/Context;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    new-instance v11, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v11, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v7, "?%\'"

    .line 42
    .line 43
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    new-instance v10, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v9, ")"

    .line 59
    .line 60
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    invoke-virtual {v8, v9}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    new-instance v9, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v9, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v5}, Lׅ/de;->setPartialReindex(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, p1}, Lcom/maxmpz/preference/PrefSearchIndexer;->x(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    .line 94
    :goto_0
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catchall_0
    move-exception p1

    .line 99
    :try_start_1
    invoke-static {v3, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :goto_1
    invoke-virtual {v0}, Lcom/maxmpz/preference/PrefSearchIndexer;->X()V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_9

    .line 107
    .line 108
    :catchall_1
    move-exception p1

    .line 109
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :cond_0
    if-nez p1, :cond_4

    .line 114
    .line 115
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 120
    .line 121
    const-string v9, "__ThemeManager"

    .line 122
    .line 123
    invoke-virtual {p1, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    check-cast v9, Lׅ/sv1;

    .line 128
    .line 129
    iget-object v9, v9, Lׅ/sv1;->у:Ljava/lang/String;

    .line 130
    .line 131
    sget-object v10, Lׅ/p20;->S1:Lׅ/yf0;

    .line 132
    .line 133
    iget v10, v10, Lׅ/zf0;->А:I

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X()I

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eq v10, v11, :cond_1

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_1
    sget-object v10, Lׅ/p20;->T1:Lׅ/yx1;

    .line 143
    .line 144
    iget-object v10, v10, Lׅ/zx1;->А:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {v10, v9}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result v10

    .line 150
    if-nez v10, :cond_3

    .line 151
    .line 152
    :goto_2
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    check-cast v7, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 157
    .line 158
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 159
    .line 160
    .line 161
    :try_start_2
    invoke-virtual {v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    const-string v4, "DELETE FROM pref_search_fts"

    .line 165
    .line 166
    invoke-virtual {v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v7}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->x()[I

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    array-length v7, v4

    .line 174
    const/4 v10, 0x0

    .line 175
    :goto_3
    if-ge v10, v7, :cond_2

    .line 176
    .line 177
    aget v11, v4, v10

    .line 178
    .line 179
    invoke-virtual {v0, v11}, Lcom/maxmpz/preference/PrefSearchIndexer;->x(I)V

    .line 180
    .line 181
    .line 182
    add-int/lit8 v10, v10, 0x1

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :catchall_2
    move-exception v4

    .line 186
    goto :goto_5

    .line 187
    :cond_2
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 188
    .line 189
    .line 190
    :goto_4
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 191
    .line 192
    .line 193
    goto :goto_6

    .line 194
    :goto_5
    :try_start_3
    invoke-static {v3, v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 195
    .line 196
    .line 197
    goto :goto_4

    .line 198
    :goto_6
    invoke-virtual {v0}, Lcom/maxmpz/preference/PrefSearchIndexer;->X()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X()I

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    sget-object v0, Lׅ/p20;->S1:Lׅ/yf0;

    .line 206
    .line 207
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 208
    .line 209
    .line 210
    sget-object p1, Lׅ/p20;->T1:Lׅ/yx1;

    .line 211
    .line 212
    invoke-virtual {p1, v9}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    sget-object p1, Lׅ/p20;->Н:Lׅ/p20;

    .line 216
    .line 217
    invoke-virtual {p1, v6}, Lׅ/m30;->c(Z)V

    .line 218
    .line 219
    .line 220
    sput-boolean v5, Lcom/maxmpz/preference/PrefSearchIndexer;->x:Z

    .line 221
    .line 222
    goto :goto_9

    .line 223
    :catchall_3
    move-exception p1

    .line 224
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 225
    .line 226
    .line 227
    throw p1

    .line 228
    :cond_3
    sget-boolean p1, Lcom/maxmpz/preference/PrefSearchIndexer;->x:Z

    .line 229
    .line 230
    if-nez p1, :cond_4

    .line 231
    .line 232
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 233
    .line 234
    .line 235
    :try_start_4
    const-string p1, "DELETE FROM pref_search_fts WHERE docid IN (SELECT _id FROM pref_search WHERE pref_uri LIKE \'ui_theme_opts?%\')"

    .line 236
    .line 237
    invoke-virtual {v8, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    const-string p1, "DELETE FROM pref_search WHERE pref_uri LIKE \'ui_theme_opts?%\'"

    .line 241
    .line 242
    invoke-virtual {v8, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v5}, Lׅ/de;->setPartialReindex(Z)V

    .line 246
    .line 247
    .line 248
    const p1, 0x7f160035

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, p1}, Lcom/maxmpz/preference/PrefSearchIndexer;->x(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 255
    .line 256
    .line 257
    :goto_7
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 258
    .line 259
    .line 260
    goto :goto_8

    .line 261
    :catchall_4
    move-exception p1

    .line 262
    :try_start_5
    invoke-static {v3, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 263
    .line 264
    .line 265
    goto :goto_7

    .line 266
    :goto_8
    invoke-virtual {v0}, Lcom/maxmpz/preference/PrefSearchIndexer;->X()V

    .line 267
    .line 268
    .line 269
    sput-boolean v5, Lcom/maxmpz/preference/PrefSearchIndexer;->x:Z

    .line 270
    .line 271
    :goto_9
    const p1, 0x7f0d015b

    .line 272
    .line 273
    .line 274
    invoke-static {v1, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    const v0, 0x7f0d03c9

    .line 279
    .line 280
    .line 281
    const/4 v1, 0x0

    .line 282
    invoke-interface {p1, v0, v6, v6, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :catchall_5
    move-exception p1

    .line 287
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 288
    .line 289
    .line 290
    throw p1

    .line 291
    :cond_4
    return-void
.end method

.method public final р(Ljava/lang/Object;)V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    const-string v3, "artist_tag"

    .line 8
    .line 9
    const-string v4, "title_tag"

    .line 10
    .line 11
    const-string v5, "name_without_number"

    .line 12
    .line 13
    const-string v6, "album_tag"

    .line 14
    .line 15
    iget-object v7, v1, Lׅ/ar;->Р:Lׅ/j;

    .line 16
    .line 17
    if-nez v7, :cond_1

    .line 18
    .line 19
    :cond_0
    :goto_0
    move-object v4, v1

    .line 20
    goto/16 :goto_17

    .line 21
    .line 22
    :cond_1
    instance-of v8, v0, [Ljava/lang/String;

    .line 23
    .line 24
    if-nez v8, :cond_2

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    check-cast v0, [Ljava/lang/String;

    .line 28
    .line 29
    array-length v8, v0

    .line 30
    const/4 v9, 0x4

    .line 31
    if-ge v8, v9, :cond_3

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    const v8, 0x7f0d0033

    .line 35
    .line 36
    .line 37
    iget-object v10, v1, Lׅ/ar;->K:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v10, v8}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    const v11, 0x7f0d00a2

    .line 44
    .line 45
    .line 46
    invoke-interface {v8, v11}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    check-cast v8, Lׅ/m22;

    .line 51
    .line 52
    if-nez v8, :cond_4

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    iget-wide v11, v8, Lׅ/m22;->В:J

    .line 56
    .line 57
    iget v13, v8, Lׅ/m22;->e:I

    .line 58
    .line 59
    invoke-static {v13}, Lׅ/ww0;->k(I)Z

    .line 60
    .line 61
    .line 62
    move-result v13

    .line 63
    if-nez v13, :cond_5

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    const/4 v13, 0x0

    .line 67
    aget-object v14, v0, v13

    .line 68
    .line 69
    const/4 v15, 0x1

    .line 70
    const/16 p1, 0x4

    .line 71
    .line 72
    aget-object v9, v0, v15

    .line 73
    .line 74
    const/16 v16, 0x2

    .line 75
    .line 76
    aget-object v15, v0, v16

    .line 77
    .line 78
    const/16 v17, 0x0

    .line 79
    .line 80
    const/16 v18, 0x3

    .line 81
    .line 82
    aget-object v13, v0, v18

    .line 83
    .line 84
    move-wide/from16 v19, v11

    .line 85
    .line 86
    aget-object v11, v0, p1

    .line 87
    .line 88
    const/4 v12, 0x5

    .line 89
    aget-object v12, v0, v12

    .line 90
    .line 91
    if-eqz v14, :cond_0

    .line 92
    .line 93
    iget-object v0, v8, Lׅ/m22;->у:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0, v14}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_6

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_6
    invoke-static {v15}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_7

    .line 107
    .line 108
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_7

    .line 113
    .line 114
    invoke-static {v13}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_7

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_7
    iget-object v0, v1, Lׅ/ar;->x:Lׅ/bf1;

    .line 122
    .line 123
    invoke-virtual {v0}, Lׅ/bf1;->getStreamFiles()Lׅ/gi1;

    .line 124
    .line 125
    .line 126
    move-result-object v26

    .line 127
    invoke-static {v15}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    move-object/from16 p1, v10

    .line 132
    .line 133
    const-string v10, " - "

    .line 134
    .line 135
    if-nez v0, :cond_8

    .line 136
    .line 137
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_8

    .line 142
    .line 143
    const-string v0, "-"

    .line 144
    .line 145
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_a

    .line 150
    .line 151
    :cond_8
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    move-object v15, v14

    .line 158
    goto :goto_1

    .line 159
    :cond_9
    move-object v15, v9

    .line 160
    :cond_a
    :goto_1
    invoke-static {v13}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    const/16 v21, 0x0

    .line 165
    .line 166
    if-eqz v0, :cond_d

    .line 167
    .line 168
    if-ne v15, v14, :cond_b

    .line 169
    .line 170
    move-object/from16 v27, v7

    .line 171
    .line 172
    move-object/from16 v7, v21

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_b
    invoke-static {v14}, Lׅ/ww0;->e(Ljava/lang/String;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_c

    .line 180
    .line 181
    invoke-static {v14}, Lׅ/ww0;->h(Ljava/lang/String;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-nez v0, :cond_c

    .line 186
    .line 187
    invoke-static {v14}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v27, v7

    .line 192
    .line 193
    move-object v7, v0

    .line 194
    goto :goto_2

    .line 195
    :cond_c
    move-object/from16 v27, v7

    .line 196
    .line 197
    move-object v7, v14

    .line 198
    goto :goto_2

    .line 199
    :cond_d
    move-object/from16 v27, v7

    .line 200
    .line 201
    move-object v7, v13

    .line 202
    :goto_2
    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    move-object/from16 v35, v8

    .line 207
    .line 208
    iget-object v8, v1, Lׅ/ar;->H:[Ljava/lang/String;

    .line 209
    .line 210
    aput-object v0, v8, v17

    .line 211
    .line 212
    :try_start_0
    iget-object v0, v1, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 213
    .line 214
    invoke-virtual/range {v26 .. v26}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 215
    .line 216
    .line 217
    move-result-object v29

    .line 218
    filled-new-array {v5, v4, v3, v6}, [Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v30

    .line 222
    const-string v31, "folder_files._id=?"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    .line 223
    .line 224
    const/16 v33, 0x0

    .line 225
    .line 226
    const/16 v34, 0x0

    .line 227
    .line 228
    move-object/from16 v28, v0

    .line 229
    .line 230
    move-object/from16 v32, v8

    .line 231
    .line 232
    :try_start_1
    invoke-virtual/range {v28 .. v34}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 233
    .line 234
    .line 235
    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_7

    .line 236
    move-object/from16 v36, v32

    .line 237
    .line 238
    if-eqz v8, :cond_e

    .line 239
    .line 240
    :try_start_2
    invoke-interface {v8}, Landroid/database/Cursor;->moveToFirst()Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-eqz v0, :cond_e

    .line 245
    .line 246
    const/4 v1, 0x0

    .line 247
    invoke-interface {v8, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v22
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 251
    const/4 v1, 0x1

    .line 252
    :try_start_3
    invoke-interface {v8, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v23
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 256
    const/4 v0, 0x2

    .line 257
    :try_start_4
    invoke-interface {v8, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 261
    const/4 v0, 0x3

    .line 262
    :try_start_5
    invoke-interface {v8, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 266
    move-object/from16 v16, v1

    .line 267
    .line 268
    move-object v1, v0

    .line 269
    goto :goto_5

    .line 270
    :catchall_0
    move-exception v0

    .line 271
    move-object/from16 v16, v1

    .line 272
    .line 273
    move-object v1, v0

    .line 274
    goto :goto_3

    .line 275
    :catchall_1
    move-exception v0

    .line 276
    move-object v1, v0

    .line 277
    move-object/from16 v16, v21

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :catchall_2
    move-exception v0

    .line 281
    move-object v1, v0

    .line 282
    move-object/from16 v16, v21

    .line 283
    .line 284
    move-object/from16 v23, v16

    .line 285
    .line 286
    goto :goto_3

    .line 287
    :catchall_3
    move-exception v0

    .line 288
    move-object v1, v0

    .line 289
    move-object/from16 v16, v21

    .line 290
    .line 291
    move-object/from16 v22, v16

    .line 292
    .line 293
    move-object/from16 v23, v22

    .line 294
    .line 295
    :goto_3
    :try_start_6
    invoke-interface {v8}, Landroid/database/Cursor;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 296
    .line 297
    .line 298
    goto :goto_4

    .line 299
    :catchall_4
    move-exception v0

    .line 300
    :try_start_7
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    :goto_4
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 304
    :catchall_5
    move-exception v0

    .line 305
    move-object/from16 v1, v21

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_e
    move-object/from16 v1, v21

    .line 309
    .line 310
    move-object/from16 v16, v1

    .line 311
    .line 312
    move-object/from16 v22, v16

    .line 313
    .line 314
    move-object/from16 v23, v22

    .line 315
    .line 316
    :goto_5
    if-eqz v8, :cond_f

    .line 317
    .line 318
    :try_start_8
    invoke-interface {v8}, Landroid/database/Cursor;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 319
    .line 320
    .line 321
    goto :goto_6

    .line 322
    :catchall_6
    move-exception v0

    .line 323
    goto :goto_8

    .line 324
    :cond_f
    :goto_6
    move-object/from16 v18, v5

    .line 325
    .line 326
    move-object/from16 v0, v16

    .line 327
    .line 328
    move-object/from16 v8, v22

    .line 329
    .line 330
    move-object/from16 v16, v2

    .line 331
    .line 332
    move-object/from16 v2, v23

    .line 333
    .line 334
    goto :goto_9

    .line 335
    :catchall_7
    move-exception v0

    .line 336
    move-object/from16 v36, v32

    .line 337
    .line 338
    :goto_7
    move-object/from16 v1, v21

    .line 339
    .line 340
    move-object/from16 v16, v1

    .line 341
    .line 342
    move-object/from16 v22, v16

    .line 343
    .line 344
    move-object/from16 v23, v22

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :catchall_8
    move-exception v0

    .line 348
    move-object/from16 v36, v8

    .line 349
    .line 350
    goto :goto_7

    .line 351
    :goto_8
    const-string v8, "DataCmdExecutor"

    .line 352
    .line 353
    invoke-static {v8, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 354
    .line 355
    .line 356
    goto :goto_6

    .line 357
    :goto_9
    new-instance v5, Ljava/util/ArrayList;

    .line 358
    .line 359
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 360
    .line 361
    .line 362
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 363
    .line 364
    .line 365
    move-result v22

    .line 366
    if-nez v22, :cond_10

    .line 367
    .line 368
    invoke-virtual {v15, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v22

    .line 372
    if-nez v22, :cond_10

    .line 373
    .line 374
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    :cond_10
    invoke-virtual {v15, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v22

    .line 381
    if-nez v22, :cond_11

    .line 382
    .line 383
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 384
    .line 385
    .line 386
    move-result v22

    .line 387
    if-nez v22, :cond_11

    .line 388
    .line 389
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v14

    .line 393
    if-nez v14, :cond_13

    .line 394
    .line 395
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    goto :goto_a

    .line 399
    :cond_11
    invoke-static {v7, v14}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 400
    .line 401
    .line 402
    move-result v22

    .line 403
    if-nez v22, :cond_13

    .line 404
    .line 405
    invoke-static {v15, v14}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 406
    .line 407
    .line 408
    move-result v22

    .line 409
    if-nez v22, :cond_13

    .line 410
    .line 411
    invoke-static {v14}, Lׅ/ww0;->e(Ljava/lang/String;)Z

    .line 412
    .line 413
    .line 414
    move-result v22

    .line 415
    if-nez v22, :cond_13

    .line 416
    .line 417
    invoke-static {v14}, Lׅ/ww0;->h(Ljava/lang/String;)Z

    .line 418
    .line 419
    .line 420
    move-result v22

    .line 421
    if-nez v22, :cond_12

    .line 422
    .line 423
    invoke-static {v14}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v14

    .line 427
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v22

    .line 431
    if-nez v22, :cond_13

    .line 432
    .line 433
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    goto :goto_a

    .line 437
    :cond_12
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    :cond_13
    :goto_a
    sget-object v14, Lׅ/a20;->k1:Lׅ/mt1;

    .line 441
    .line 442
    iget-boolean v14, v14, Lׅ/hh;->А:Z

    .line 443
    .line 444
    if-eqz v14, :cond_14

    .line 445
    .line 446
    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    :cond_14
    if-eqz v14, :cond_16

    .line 450
    .line 451
    new-instance v14, Ljava/lang/StringBuilder;

    .line 452
    .line 453
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 457
    .line 458
    .line 459
    move-result-object v5

    .line 460
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 461
    .line 462
    .line 463
    move-result v15

    .line 464
    if-eqz v15, :cond_15

    .line 465
    .line 466
    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v15

    .line 470
    check-cast v15, Ljava/lang/CharSequence;

    .line 471
    .line 472
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 476
    .line 477
    .line 478
    move-result v15

    .line 479
    if-eqz v15, :cond_15

    .line 480
    .line 481
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    goto :goto_b

    .line 485
    :cond_15
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v15

    .line 489
    move-object/from16 v5, v16

    .line 490
    .line 491
    goto :goto_d

    .line 492
    :cond_16
    new-instance v14, Ljava/lang/StringBuilder;

    .line 493
    .line 494
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 502
    .line 503
    .line 504
    move-result v16

    .line 505
    if-eqz v16, :cond_17

    .line 506
    .line 507
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v16

    .line 511
    move-object/from16 v22, v5

    .line 512
    .line 513
    move-object/from16 v5, v16

    .line 514
    .line 515
    check-cast v5, Ljava/lang/CharSequence;

    .line 516
    .line 517
    :goto_c
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    .line 521
    .line 522
    .line 523
    move-result v5

    .line 524
    if-eqz v5, :cond_17

    .line 525
    .line 526
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v5

    .line 533
    check-cast v5, Ljava/lang/CharSequence;

    .line 534
    .line 535
    goto :goto_c

    .line 536
    :cond_17
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v5

    .line 540
    :goto_d
    invoke-static {v0, v13}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 541
    .line 542
    .line 543
    move-result v0

    .line 544
    if-eqz v0, :cond_19

    .line 545
    .line 546
    invoke-static {v2, v15}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 547
    .line 548
    .line 549
    move-result v0

    .line 550
    if-nez v0, :cond_18

    .line 551
    .line 552
    goto :goto_e

    .line 553
    :cond_18
    const/4 v0, 0x0

    .line 554
    goto :goto_f

    .line 555
    :cond_19
    :goto_e
    const/4 v0, 0x1

    .line 556
    :goto_f
    invoke-static {v1, v5}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    if-eqz v8, :cond_1b

    .line 561
    .line 562
    if-nez v0, :cond_1b

    .line 563
    .line 564
    if-nez v1, :cond_1a

    .line 565
    .line 566
    goto :goto_10

    .line 567
    :cond_1a
    move-object/from16 v4, p0

    .line 568
    .line 569
    goto/16 :goto_17

    .line 570
    .line 571
    :cond_1b
    :goto_10
    new-instance v24, Landroid/content/ContentValues;

    .line 572
    .line 573
    invoke-direct/range {v24 .. v24}, Landroid/content/ContentValues;-><init>()V

    .line 574
    .line 575
    .line 576
    invoke-static {v11}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 577
    .line 578
    .line 579
    move-result v1

    .line 580
    if-eqz v1, :cond_1d

    .line 581
    .line 582
    invoke-static {v12}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 583
    .line 584
    .line 585
    move-result v1

    .line 586
    if-nez v1, :cond_1c

    .line 587
    .line 588
    goto :goto_11

    .line 589
    :cond_1c
    move-object/from16 v25, v21

    .line 590
    .line 591
    goto :goto_12

    .line 592
    :cond_1d
    :goto_11
    new-instance v1, Landroid/os/Bundle;

    .line 593
    .line 594
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 595
    .line 596
    .line 597
    const-string v2, "stream_genre"

    .line 598
    .line 599
    invoke-virtual {v1, v2, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    const-string v2, "stream_description"

    .line 603
    .line 604
    invoke-virtual {v1, v2, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    move-object/from16 v25, v1

    .line 608
    .line 609
    :goto_12
    new-instance v45, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 610
    .line 611
    invoke-virtual/range {v26 .. v26}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 612
    .line 613
    .line 614
    move-result-object v22

    .line 615
    const/4 v1, 0x1

    .line 616
    new-array v1, v1, [J

    .line 617
    .line 618
    const/16 v17, 0x0

    .line 619
    .line 620
    aput-wide v19, v1, v17

    .line 621
    .line 622
    move-object/from16 v23, v1

    .line 623
    .line 624
    move-object/from16 v21, v45

    .line 625
    .line 626
    invoke-direct/range {v21 .. v26}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;Lׅ/ie1;)V

    .line 627
    .line 628
    .line 629
    move-object/from16 v1, v24

    .line 630
    .line 631
    invoke-virtual {v1, v4, v15}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 635
    .line 636
    .line 637
    move-result v2

    .line 638
    if-nez v2, :cond_1e

    .line 639
    .line 640
    invoke-virtual {v1, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 641
    .line 642
    .line 643
    goto :goto_13

    .line 644
    :cond_1e
    invoke-virtual {v1, v6}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    :goto_13
    invoke-virtual {v1, v3, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    if-eqz v2, :cond_1f

    .line 655
    .line 656
    move-object/from16 v2, v18

    .line 657
    .line 658
    invoke-virtual {v1, v2, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    :cond_1f
    invoke-virtual/range {v26 .. v26}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 662
    .line 663
    .line 664
    move-result-object v2

    .line 665
    const-string v3, "_id=?"

    .line 666
    .line 667
    move-object/from16 v4, p0

    .line 668
    .line 669
    iget-object v5, v4, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 670
    .line 671
    move-object/from16 v6, v36

    .line 672
    .line 673
    invoke-virtual {v5, v2, v1, v3, v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 674
    .line 675
    .line 676
    move-result v1

    .line 677
    if-lez v1, :cond_23

    .line 678
    .line 679
    sget-object v1, Lׅ/a20;->g:Lׅ/mt1;

    .line 680
    .line 681
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 682
    .line 683
    if-nez v1, :cond_21

    .line 684
    .line 685
    if-eqz v8, :cond_20

    .line 686
    .line 687
    goto :goto_15

    .line 688
    :cond_20
    :goto_14
    move-object/from16 v8, v35

    .line 689
    .line 690
    goto :goto_16

    .line 691
    :cond_21
    :goto_15
    if-eqz v1, :cond_22

    .line 692
    .line 693
    if-eqz v0, :cond_22

    .line 694
    .line 695
    goto :goto_14

    .line 696
    :goto_16
    iget-wide v0, v8, Lׅ/m22;->В:J

    .line 697
    .line 698
    move-object/from16 v2, v27

    .line 699
    .line 700
    iget-object v3, v2, Lׅ/j;->B:Lׅ/i;

    .line 701
    .line 702
    iget v2, v2, Lׅ/j;->В:I

    .line 703
    .line 704
    const/16 v39, 0x2a0

    .line 705
    .line 706
    const/16 v42, 0x1

    .line 707
    .line 708
    const/16 v43, 0x0

    .line 709
    .line 710
    iget-object v5, v4, Lׅ/ar;->P:Lׅ/e;

    .line 711
    .line 712
    move-wide/from16 v40, v0

    .line 713
    .line 714
    move/from16 v38, v2

    .line 715
    .line 716
    move-object/from16 v37, v3

    .line 717
    .line 718
    move-object/from16 v44, v5

    .line 719
    .line 720
    invoke-virtual/range {v37 .. v45}, Lׅ/i;->o(IIJIILׅ/t;Ljava/lang/Object;)Z

    .line 721
    .line 722
    .line 723
    :cond_22
    move-object/from16 v0, v45

    .line 724
    .line 725
    const v1, 0x7f0d015b

    .line 726
    .line 727
    .line 728
    move-object/from16 v2, p1

    .line 729
    .line 730
    invoke-static {v2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 731
    .line 732
    .line 733
    move-result-object v1

    .line 734
    const v2, 0x7f0d0049

    .line 735
    .line 736
    .line 737
    const/4 v3, 0x0

    .line 738
    invoke-interface {v1, v2, v3, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 739
    .line 740
    .line 741
    :cond_23
    :goto_17
    return-void
.end method

.method public final у(Landroid/content/Intent;I)V
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "SkinSettingsJson"

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    const-string v9, "DataCmdExecutor"

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v2, "!uri for intent="

    .line 16
    .line 17
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static/range {p1 .. p1}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    const-string v0, "paused"

    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    move-object/from16 v3, p1

    .line 39
    .line 40
    invoke-virtual {v3, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v11, v1, Lׅ/ar;->x:Lׅ/bf1;

    .line 45
    .line 46
    iget-object v5, v11, Lׅ/bf1;->B:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v4}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    const v12, 0x7f0d00ca

    .line 57
    .line 58
    .line 59
    const v13, 0x7f0d0034

    .line 60
    .line 61
    .line 62
    iget-object v14, v1, Lׅ/ar;->K:Landroid/content/Context;

    .line 63
    .line 64
    const/4 v15, 0x1

    .line 65
    if-eqz v5, :cond_1

    .line 66
    .line 67
    and-int/lit8 v2, p2, 0x1

    .line 68
    .line 69
    if-eqz v2, :cond_38

    .line 70
    .line 71
    invoke-static {v14, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v2, v12, v0, v10, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_1
    invoke-virtual {v4}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sget-object v5, Lׅ/fe1;->x:[Ljava/lang/String;

    .line 84
    .line 85
    const-string v16, "json"

    .line 86
    .line 87
    sget-object v6, Lׅ/s41;->O:[Ljava/lang/String;

    .line 88
    .line 89
    const/16 v17, 0x3

    .line 90
    .line 91
    const/4 v12, -0x1

    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-static {v0, v6}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eq v7, v12, :cond_2

    .line 99
    .line 100
    const/4 v7, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    filled-new-array/range {v16 .. v16}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    invoke-static {v0, v7}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eq v7, v12, :cond_3

    .line 111
    .line 112
    const/4 v7, 0x2

    .line 113
    goto :goto_0

    .line 114
    :cond_3
    invoke-static {v0, v5}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eq v7, v12, :cond_4

    .line 119
    .line 120
    const/4 v7, 0x4

    .line 121
    goto :goto_0

    .line 122
    :cond_4
    sget-object v7, Lׅ/s10;->В:[Ljava/lang/String;

    .line 123
    .line 124
    invoke-static {v0, v7}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    if-eq v7, v12, :cond_5

    .line 129
    .line 130
    const/4 v7, 0x3

    .line 131
    goto :goto_0

    .line 132
    :cond_5
    const/4 v7, 0x0

    .line 133
    :goto_0
    if-nez v7, :cond_d

    .line 134
    .line 135
    invoke-virtual {v3}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    if-eqz v3, :cond_d

    .line 140
    .line 141
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 142
    .line 143
    .line 144
    move-result v20

    .line 145
    sparse-switch v20, :sswitch_data_0

    .line 146
    .line 147
    .line 148
    :goto_1
    const/4 v8, -0x1

    .line 149
    goto :goto_2

    .line 150
    :sswitch_0
    const-string v8, "text/plain"

    .line 151
    .line 152
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-nez v8, :cond_6

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_6
    const/4 v8, 0x4

    .line 160
    goto :goto_2

    .line 161
    :sswitch_1
    const-string v8, "audio/x-mpegurl"

    .line 162
    .line 163
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-nez v8, :cond_7

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_7
    const/4 v8, 0x3

    .line 171
    goto :goto_2

    .line 172
    :sswitch_2
    const-string v8, "application/json"

    .line 173
    .line 174
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    if-nez v8, :cond_8

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_8
    const/4 v8, 0x2

    .line 182
    goto :goto_2

    .line 183
    :sswitch_3
    const-string v8, "application/x-mpegurl"

    .line 184
    .line 185
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    if-nez v8, :cond_9

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_9
    const/4 v8, 0x1

    .line 193
    goto :goto_2

    .line 194
    :sswitch_4
    const-string v8, "audio/x-scpls"

    .line 195
    .line 196
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    if-nez v8, :cond_a

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_a
    const/4 v8, 0x0

    .line 204
    :goto_2
    packed-switch v8, :pswitch_data_0

    .line 205
    .line 206
    .line 207
    sget-object v8, Lׅ/s10;->В:[Ljava/lang/String;

    .line 208
    .line 209
    const-string v8, "application/poweramp-settings"

    .line 210
    .line 211
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    if-nez v8, :cond_b

    .line 216
    .line 217
    const-string v8, "application/x-poweramp-settings"

    .line 218
    .line 219
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    if-nez v8, :cond_b

    .line 224
    .line 225
    const-string v8, "application/poweramp-backup"

    .line 226
    .line 227
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-nez v8, :cond_b

    .line 232
    .line 233
    const-string v8, "application/x-poweramp-backup"

    .line 234
    .line 235
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    if-eqz v3, :cond_d

    .line 240
    .line 241
    :cond_b
    const/16 v21, 0x3

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :pswitch_0
    if-eqz v0, :cond_c

    .line 245
    .line 246
    sget-object v3, Lׅ/z30;->P:[Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v0, v3}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    if-eq v3, v12, :cond_c

    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_c
    const/16 v21, 0x4

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :pswitch_1
    const/16 v21, 0x2

    .line 259
    .line 260
    goto :goto_4

    .line 261
    :pswitch_2
    const/16 v21, 0x1

    .line 262
    .line 263
    goto :goto_4

    .line 264
    :cond_d
    :goto_3
    move/from16 v21, v7

    .line 265
    .line 266
    :goto_4
    const-string v3, ""

    .line 267
    .line 268
    const/4 v7, 0x0

    .line 269
    if-nez v21, :cond_14

    .line 270
    .line 271
    move-object v8, v3

    .line 272
    :try_start_0
    invoke-virtual {v14}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    move-object/from16 v22, v5

    .line 277
    .line 278
    sget-object v5, Lׅ/fk1;->А:[Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 279
    .line 280
    move-object/from16 v23, v7

    .line 281
    .line 282
    const/4 v7, 0x0

    .line 283
    move-object/from16 v24, v8

    .line 284
    .line 285
    const/4 v8, 0x0

    .line 286
    move-object/from16 v25, v6

    .line 287
    .line 288
    const/4 v6, 0x0

    .line 289
    move-object/from16 v15, v22

    .line 290
    .line 291
    move-object/from16 v13, v24

    .line 292
    .line 293
    move-object/from16 v12, v25

    .line 294
    .line 295
    :try_start_1
    invoke-virtual/range {v3 .. v8}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    if-eqz v3, :cond_13

    .line 300
    .line 301
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-eqz v5, :cond_12

    .line 306
    .line 307
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 311
    :try_start_2
    invoke-static {v7, v12}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    const/4 v6, -0x1

    .line 316
    if-eq v5, v6, :cond_e

    .line 317
    .line 318
    const/16 v17, 0x1

    .line 319
    .line 320
    goto :goto_6

    .line 321
    :cond_e
    filled-new-array/range {v16 .. v16}, [Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    invoke-static {v7, v5}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    if-eq v5, v6, :cond_f

    .line 330
    .line 331
    const/16 v17, 0x2

    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_f
    invoke-static {v7, v15}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-eq v5, v6, :cond_10

    .line 339
    .line 340
    const/16 v17, 0x4

    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_10
    sget-object v5, Lׅ/s10;->В:[Ljava/lang/String;

    .line 344
    .line 345
    invoke-static {v0, v5}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 346
    .line 347
    .line 348
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 349
    if-eq v0, v6, :cond_11

    .line 350
    .line 351
    goto :goto_6

    .line 352
    :cond_11
    move/from16 v17, v21

    .line 353
    .line 354
    goto :goto_6

    .line 355
    :catchall_0
    move-exception v0

    .line 356
    goto :goto_8

    .line 357
    :catchall_1
    move-exception v0

    .line 358
    :goto_5
    const/4 v7, 0x0

    .line 359
    goto :goto_8

    .line 360
    :cond_12
    move/from16 v17, v21

    .line 361
    .line 362
    const/4 v7, 0x0

    .line 363
    :goto_6
    :try_start_3
    invoke-interface {v3}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 364
    .line 365
    .line 366
    move/from16 v21, v17

    .line 367
    .line 368
    goto :goto_7

    .line 369
    :catchall_2
    move-exception v0

    .line 370
    move/from16 v21, v17

    .line 371
    .line 372
    goto :goto_8

    .line 373
    :cond_13
    const/4 v7, 0x0

    .line 374
    :goto_7
    move-object v9, v7

    .line 375
    move/from16 v12, v21

    .line 376
    .line 377
    goto :goto_9

    .line 378
    :catchall_3
    move-exception v0

    .line 379
    move-object v13, v8

    .line 380
    goto :goto_5

    .line 381
    :goto_8
    invoke-static {v9, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 382
    .line 383
    .line 384
    goto :goto_7

    .line 385
    :cond_14
    move-object v13, v3

    .line 386
    move/from16 v12, v21

    .line 387
    .line 388
    const/4 v9, 0x0

    .line 389
    :goto_9
    const v15, 0x7f0d0049

    .line 390
    .line 391
    .line 392
    const v3, 0x7f0d015b

    .line 393
    .line 394
    .line 395
    iget-object v7, v1, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 396
    .line 397
    const/4 v8, 0x1

    .line 398
    if-ne v12, v8, :cond_19

    .line 399
    .line 400
    const/4 v6, 0x2

    .line 401
    const-wide/16 v16, 0x0

    .line 402
    .line 403
    and-int/lit8 v0, p2, 0x2

    .line 404
    .line 405
    if-eqz v0, :cond_38

    .line 406
    .line 407
    new-instance v2, Lׅ/gk1;

    .line 408
    .line 409
    invoke-direct {v2}, Lׅ/gk1;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    new-array v0, v8, [J

    .line 417
    .line 418
    aput-wide v16, v0, v10

    .line 419
    .line 420
    new-instance v6, Lׅ/ls0;

    .line 421
    .line 422
    const/16 v7, 0xc

    .line 423
    .line 424
    invoke-direct {v6, v1, v5, v0, v7}, Lׅ/ls0;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 425
    .line 426
    .line 427
    const/4 v8, 0x0

    .line 428
    invoke-static {v14, v2, v6, v4, v8}, Lׅ/th;->f(Landroid/content/Context;Lׅ/gk1;Lׅ/mc1;Landroid/net/Uri;Landroid/content/Intent;)Lׅ/lc1;

    .line 429
    .line 430
    .line 431
    move-result-object v4

    .line 432
    new-instance v27, Lׅ/s41;

    .line 433
    .line 434
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 435
    .line 436
    .line 437
    move-result-wide v6

    .line 438
    const-wide/16 v8, 0x3e8

    .line 439
    .line 440
    div-long v31, v6, v8

    .line 441
    .line 442
    iget-object v6, v1, Lׅ/ar;->K:Landroid/content/Context;

    .line 443
    .line 444
    move-object/from16 v30, v2

    .line 445
    .line 446
    move-object/from16 v29, v5

    .line 447
    .line 448
    move-object/from16 v28, v6

    .line 449
    .line 450
    invoke-direct/range {v27 .. v32}, Lׅ/s41;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/gk1;J)V

    .line 451
    .line 452
    .line 453
    move-object/from16 v2, v27

    .line 454
    .line 455
    :try_start_4
    invoke-virtual/range {v29 .. v29}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 456
    .line 457
    .line 458
    iget v5, v4, Lׅ/lc1;->A:I

    .line 459
    .line 460
    if-lez v5, :cond_15

    .line 461
    .line 462
    aget-wide v4, v0, v10

    .line 463
    .line 464
    invoke-virtual {v2, v4, v5}, Lׅ/s41;->x(J)V

    .line 465
    .line 466
    .line 467
    :goto_a
    const/16 v19, 0x1

    .line 468
    .line 469
    goto :goto_c

    .line 470
    :catchall_4
    move-exception v0

    .line 471
    goto :goto_d

    .line 472
    :cond_15
    iget-object v0, v4, Lׅ/lc1;->B:Ljava/lang/String;

    .line 473
    .line 474
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 475
    .line 476
    .line 477
    move-result v5

    .line 478
    if-nez v5, :cond_17

    .line 479
    .line 480
    iget-object v4, v4, Lׅ/lc1;->В:Ljava/lang/String;

    .line 481
    .line 482
    invoke-virtual {v2, v0, v4}, Lׅ/s41;->X(Ljava/lang/String;Ljava/lang/String;)J

    .line 483
    .line 484
    .line 485
    move-result-wide v4

    .line 486
    cmp-long v0, v4, v16

    .line 487
    .line 488
    if-eqz v0, :cond_16

    .line 489
    .line 490
    goto :goto_a

    .line 491
    :cond_16
    :goto_b
    const/16 v19, 0x0

    .line 492
    .line 493
    goto :goto_c

    .line 494
    :cond_17
    move-wide/from16 v4, v16

    .line 495
    .line 496
    goto :goto_b

    .line 497
    :goto_c
    invoke-virtual/range {v29 .. v29}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 498
    .line 499
    .line 500
    invoke-virtual/range {v29 .. v29}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 501
    .line 502
    .line 503
    invoke-virtual/range {v30 .. v30}, Lׅ/gk1;->close()V

    .line 504
    .line 505
    .line 506
    if-eqz v19, :cond_18

    .line 507
    .line 508
    invoke-static {v14, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v11}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    invoke-interface {v0, v15, v10, v10, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 517
    .line 518
    .line 519
    const-wide/16 v2, 0x32

    .line 520
    .line 521
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V

    .line 522
    .line 523
    .line 524
    :cond_18
    cmp-long v0, v4, v16

    .line 525
    .line 526
    if-eqz v0, :cond_38

    .line 527
    .line 528
    const v2, 0x7f0d0034

    .line 529
    .line 530
    .line 531
    invoke-static {v14, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    invoke-virtual {v11}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 536
    .line 537
    .line 538
    move-result-object v2

    .line 539
    move-wide v3, v4

    .line 540
    const-wide/16 v5, 0x0

    .line 541
    .line 542
    const/4 v7, -0x1

    .line 543
    invoke-virtual/range {v2 .. v7}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 544
    .line 545
    .line 546
    move-result-object v2

    .line 547
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    const v3, 0x7f0d00ca

    .line 552
    .line 553
    .line 554
    invoke-interface {v0, v3, v10, v10, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_31

    .line 558
    .line 559
    :goto_d
    invoke-virtual/range {v29 .. v29}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 560
    .line 561
    .line 562
    invoke-virtual/range {v30 .. v30}, Lׅ/gk1;->close()V

    .line 563
    .line 564
    .line 565
    throw v0

    .line 566
    :cond_19
    const/4 v6, 0x2

    .line 567
    const/4 v8, 0x0

    .line 568
    const-wide/16 v16, 0x0

    .line 569
    .line 570
    const/4 v5, 0x4

    .line 571
    if-eq v12, v6, :cond_1b

    .line 572
    .line 573
    if-ne v12, v5, :cond_1a

    .line 574
    .line 575
    goto :goto_e

    .line 576
    :cond_1a
    const/16 v19, 0x1

    .line 577
    .line 578
    and-int/lit8 v0, p2, 0x1

    .line 579
    .line 580
    if-eqz v0, :cond_38

    .line 581
    .line 582
    const v2, 0x7f0d0034

    .line 583
    .line 584
    .line 585
    invoke-static {v14, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    const v3, 0x7f0d00ca

    .line 590
    .line 591
    .line 592
    invoke-interface {v0, v3, v10, v10, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 593
    .line 594
    .line 595
    goto/16 :goto_31

    .line 596
    .line 597
    :cond_1b
    :goto_e
    and-int/lit8 v0, p2, 0x4

    .line 598
    .line 599
    if-eqz v0, :cond_38

    .line 600
    .line 601
    new-instance v15, Lׅ/wq;

    .line 602
    .line 603
    invoke-direct {v15, v14, v5}, Lׅ/wq;-><init>(Landroid/content/Context;I)V

    .line 604
    .line 605
    .line 606
    const-string v5, "uri="

    .line 607
    .line 608
    const-string v10, "SkinSettingsOpenFileHandler"

    .line 609
    .line 610
    iget-object v6, v15, Lׅ/wq;->B:Landroid/content/Context;

    .line 611
    .line 612
    :try_start_5
    invoke-virtual {v6}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    invoke-virtual {v0, v4}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    if-nez v0, :cond_1d

    .line 621
    .line 622
    move-object/from16 v22, v9

    .line 623
    .line 624
    :cond_1c
    :goto_f
    const/4 v0, 0x0

    .line 625
    goto :goto_11

    .line 626
    :cond_1d
    new-instance v3, Lׅ/ci;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 627
    .line 628
    move-object/from16 v22, v9

    .line 629
    .line 630
    const-wide/16 v8, 0x2000

    .line 631
    .line 632
    :try_start_6
    invoke-direct {v3, v0, v8, v9}, Lׅ/ci;-><init>(Ljava/io/InputStream;J)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 633
    .line 634
    .line 635
    :try_start_7
    new-instance v8, Ljava/io/InputStreamReader;

    .line 636
    .line 637
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 638
    .line 639
    invoke-direct {v8, v3, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 640
    .line 641
    .line 642
    :try_start_8
    invoke-static {v8}, Lׅ/jv1;->Н(Ljava/io/InputStreamReader;)Z

    .line 643
    .line 644
    .line 645
    move-result v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 646
    :try_start_9
    invoke-virtual {v8}, Ljava/io/InputStreamReader;->close()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    .line 647
    .line 648
    .line 649
    goto :goto_11

    .line 650
    :catchall_5
    move-exception v0

    .line 651
    move-object v9, v0

    .line 652
    :try_start_a
    throw v9
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 653
    :catchall_6
    move-exception v0

    .line 654
    :try_start_b
    invoke-static {v8, v9}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 655
    .line 656
    .line 657
    throw v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0

    .line 658
    :catch_0
    :try_start_c
    iget-wide v8, v3, Lׅ/ci;->B:J

    .line 659
    .line 660
    cmp-long v0, v8, v16

    .line 661
    .line 662
    if-gtz v0, :cond_1c

    .line 663
    .line 664
    const-string v0, "peekIsSkinSettings no header within the budget bytes=8192"

    .line 665
    .line 666
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1

    .line 667
    .line 668
    .line 669
    goto :goto_f

    .line 670
    :catch_1
    move-exception v0

    .line 671
    goto :goto_10

    .line 672
    :catch_2
    move-exception v0

    .line 673
    move-object/from16 v22, v9

    .line 674
    .line 675
    :goto_10
    new-instance v3, Ljava/lang/StringBuilder;

    .line 676
    .line 677
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 681
    .line 682
    .line 683
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 688
    .line 689
    .line 690
    goto :goto_f

    .line 691
    :goto_11
    if-nez v0, :cond_1e

    .line 692
    .line 693
    move-object/from16 v31, v7

    .line 694
    .line 695
    move-object/from16 v16, v11

    .line 696
    .line 697
    move/from16 v32, v12

    .line 698
    .line 699
    move-object/from16 v17, v14

    .line 700
    .line 701
    const/4 v8, 0x0

    .line 702
    goto/16 :goto_2b

    .line 703
    .line 704
    :cond_1e
    if-nez v22, :cond_21

    .line 705
    .line 706
    :try_start_d
    invoke-virtual {v6}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 707
    .line 708
    .line 709
    move-result-object v3

    .line 710
    const-string v0, "_display_name"

    .line 711
    .line 712
    filled-new-array {v0}, [Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_4

    .line 716
    move-object v8, v7

    .line 717
    const/4 v7, 0x0

    .line 718
    move-object/from16 v16, v8

    .line 719
    .line 720
    const/4 v8, 0x0

    .line 721
    move-object/from16 v17, v6

    .line 722
    .line 723
    const/4 v6, 0x0

    .line 724
    move-object/from16 v1, v16

    .line 725
    .line 726
    move-object/from16 v16, v11

    .line 727
    .line 728
    move-object v11, v1

    .line 729
    move-object v9, v5

    .line 730
    move-object/from16 v1, v17

    .line 731
    .line 732
    const/16 v23, 0x0

    .line 733
    .line 734
    move-object v5, v0

    .line 735
    move-object/from16 v17, v14

    .line 736
    .line 737
    const/4 v14, 0x2

    .line 738
    :try_start_e
    invoke-virtual/range {v3 .. v8}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 739
    .line 740
    .line 741
    move-result-object v3
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_3

    .line 742
    if-eqz v3, :cond_20

    .line 743
    .line 744
    :try_start_f
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 745
    .line 746
    .line 747
    move-result v0

    .line 748
    if-eqz v0, :cond_1f

    .line 749
    .line 750
    const/4 v5, 0x0

    .line 751
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v7
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 755
    :try_start_10
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 756
    .line 757
    .line 758
    goto :goto_15

    .line 759
    :catch_3
    move-exception v0

    .line 760
    goto :goto_13

    .line 761
    :catchall_7
    move-exception v0

    .line 762
    move-object v5, v0

    .line 763
    goto :goto_12

    .line 764
    :cond_1f
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_3

    .line 765
    .line 766
    .line 767
    goto :goto_14

    .line 768
    :goto_12
    :try_start_11
    throw v5
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 769
    :catchall_8
    move-exception v0

    .line 770
    :try_start_12
    invoke-static {v3, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 771
    .line 772
    .line 773
    throw v0
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_3

    .line 774
    :catch_4
    move-exception v0

    .line 775
    move-object v9, v5

    .line 776
    move-object v1, v6

    .line 777
    move-object/from16 v16, v11

    .line 778
    .line 779
    move-object/from16 v17, v14

    .line 780
    .line 781
    const/4 v14, 0x2

    .line 782
    const/16 v23, 0x0

    .line 783
    .line 784
    move-object v11, v7

    .line 785
    :goto_13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 786
    .line 787
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 788
    .line 789
    .line 790
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 791
    .line 792
    .line 793
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object v3

    .line 797
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 798
    .line 799
    .line 800
    :cond_20
    :goto_14
    move-object/from16 v7, v23

    .line 801
    .line 802
    :goto_15
    if-nez v7, :cond_22

    .line 803
    .line 804
    invoke-virtual {v4}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v7

    .line 808
    if-nez v7, :cond_22

    .line 809
    .line 810
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v7

    .line 814
    goto :goto_16

    .line 815
    :cond_21
    move-object v9, v5

    .line 816
    move-object v1, v6

    .line 817
    move-object/from16 v16, v11

    .line 818
    .line 819
    move-object/from16 v17, v14

    .line 820
    .line 821
    const/4 v14, 0x2

    .line 822
    const/16 v23, 0x0

    .line 823
    .line 824
    move-object v11, v7

    .line 825
    move-object/from16 v7, v22

    .line 826
    .line 827
    :cond_22
    :goto_16
    const-string v0, "prepare skin not installed pak="

    .line 828
    .line 829
    new-instance v3, Lׅ/kv1;

    .line 830
    .line 831
    const v5, 0x7f0809b5

    .line 832
    .line 833
    .line 834
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v5

    .line 838
    invoke-direct {v3, v5}, Lׅ/kv1;-><init>(Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    :try_start_13
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 842
    .line 843
    .line 844
    move-result-object v5

    .line 845
    invoke-virtual {v5, v4}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 846
    .line 847
    .line 848
    move-result-object v5

    .line 849
    if-nez v5, :cond_23

    .line 850
    .line 851
    :goto_17
    move-object/from16 v30, v3

    .line 852
    .line 853
    move-object/from16 v33, v7

    .line 854
    .line 855
    move-object/from16 v31, v11

    .line 856
    .line 857
    move/from16 v32, v12

    .line 858
    .line 859
    goto/16 :goto_28

    .line 860
    .line 861
    :cond_23
    invoke-static {v5}, Lׅ/jv1;->р(Ljava/io/InputStream;)Ljava/lang/String;

    .line 862
    .line 863
    .line 864
    move-result-object v24

    .line 865
    if-nez v24, :cond_24

    .line 866
    .line 867
    goto :goto_17

    .line 868
    :cond_24
    invoke-static/range {v24 .. v24}, Lׅ/jv1;->H(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 869
    .line 870
    .line 871
    move-result-object v5

    .line 872
    if-nez v5, :cond_25

    .line 873
    .line 874
    move-object/from16 v5, v23

    .line 875
    .line 876
    goto :goto_18

    .line 877
    :cond_25
    invoke-static {v5}, Lׅ/jv1;->P(Lorg/json/JSONObject;)Lׅ/lc0;

    .line 878
    .line 879
    .line 880
    move-result-object v5

    .line 881
    :goto_18
    if-nez v5, :cond_26

    .line 882
    .line 883
    goto :goto_17

    .line 884
    :cond_26
    iget-object v6, v5, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 885
    .line 886
    check-cast v6, Ljava/lang/String;

    .line 887
    .line 888
    iget-object v8, v5, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 889
    .line 890
    check-cast v8, Ljava/lang/String;

    .line 891
    .line 892
    iget-object v14, v5, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 893
    .line 894
    check-cast v14, Ljava/lang/String;

    .line 895
    .line 896
    if-eqz v8, :cond_28

    .line 897
    .line 898
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 899
    .line 900
    .line 901
    move-result v25

    .line 902
    if-nez v25, :cond_27

    .line 903
    .line 904
    goto :goto_1a

    .line 905
    :cond_27
    :goto_19
    move-object/from16 v30, v3

    .line 906
    .line 907
    goto :goto_1b

    .line 908
    :catch_5
    move-exception v0

    .line 909
    move-object/from16 v33, v7

    .line 910
    .line 911
    move-object/from16 v31, v11

    .line 912
    .line 913
    move/from16 v32, v12

    .line 914
    .line 915
    goto/16 :goto_29

    .line 916
    .line 917
    :cond_28
    :goto_1a
    move-object v8, v14

    .line 918
    goto :goto_19

    .line 919
    :goto_1b
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 920
    .line 921
    .line 922
    move-result-object v3

    .line 923
    move-object/from16 v25, v8

    .line 924
    .line 925
    new-instance v8, Lׅ/kv1;
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_5

    .line 926
    .line 927
    move-object/from16 v31, v11

    .line 928
    .line 929
    move/from16 v32, v12

    .line 930
    .line 931
    const/4 v11, 0x1

    .line 932
    :try_start_14
    new-array v12, v11, [Ljava/lang/Object;

    .line 933
    .line 934
    const/16 v18, 0x0

    .line 935
    .line 936
    aput-object v25, v12, v18

    .line 937
    .line 938
    const v11, 0x7f0809b7

    .line 939
    .line 940
    .line 941
    invoke-virtual {v1, v11, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v11

    .line 945
    invoke-direct {v8, v11}, Lׅ/kv1;-><init>(Ljava/lang/String;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_6

    .line 946
    .line 947
    .line 948
    const/16 v11, 0x80

    .line 949
    .line 950
    :try_start_15
    invoke-virtual {v3, v14, v11}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 951
    .line 952
    .line 953
    move-result-object v0
    :try_end_15
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_15 .. :try_end_15} :catch_9
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_6

    .line 954
    :try_start_16
    new-instance v5, Ljava/util/ArrayList;

    .line 955
    .line 956
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 957
    .line 958
    .line 959
    new-instance v11, Lׅ/ka1;

    .line 960
    .line 961
    const/4 v12, 0x6

    .line 962
    invoke-direct {v11, v1, v12}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 963
    .line 964
    .line 965
    const/4 v12, 0x0

    .line 966
    invoke-virtual {v11, v3, v0, v5, v12}, Lׅ/ka1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;I)I

    .line 967
    .line 968
    .line 969
    new-instance v11, Ljava/util/ArrayList;

    .line 970
    .line 971
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 972
    .line 973
    .line 974
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 975
    .line 976
    .line 977
    move-result v12

    .line 978
    move-object/from16 v26, v8

    .line 979
    .line 980
    const/4 v8, 0x0

    .line 981
    :goto_1c
    if-ge v8, v12, :cond_2a

    .line 982
    .line 983
    move/from16 v27, v12

    .line 984
    .line 985
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 986
    .line 987
    .line 988
    move-result-object v12

    .line 989
    add-int/lit8 v8, v8, 0x1

    .line 990
    .line 991
    move-object/from16 v28, v5

    .line 992
    .line 993
    move-object v5, v12

    .line 994
    check-cast v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 995
    .line 996
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 997
    .line 998
    .line 999
    iget v5, v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 1000
    .line 1001
    if-eqz v5, :cond_29

    .line 1002
    .line 1003
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1004
    .line 1005
    .line 1006
    :cond_29
    move/from16 v12, v27

    .line 1007
    .line 1008
    move-object/from16 v5, v28

    .line 1009
    .line 1010
    goto :goto_1c

    .line 1011
    :catch_6
    move-exception v0

    .line 1012
    move-object/from16 v33, v7

    .line 1013
    .line 1014
    goto/16 :goto_29

    .line 1015
    .line 1016
    :cond_2a
    move-object/from16 v28, v5

    .line 1017
    .line 1018
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1019
    .line 1020
    .line 1021
    move-result v5

    .line 1022
    if-eqz v5, :cond_2b

    .line 1023
    .line 1024
    invoke-virtual/range {v28 .. v28}, Ljava/util/ArrayList;->size()I

    .line 1025
    .line 1026
    .line 1027
    move-result v0

    .line 1028
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1029
    .line 1030
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1031
    .line 1032
    .line 1033
    const-string v3, "prepare no skins in pak="

    .line 1034
    .line 1035
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1036
    .line 1037
    .line 1038
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1039
    .line 1040
    .line 1041
    const-string v3, " items="

    .line 1042
    .line 1043
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1044
    .line 1045
    .line 1046
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v0

    .line 1053
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1054
    .line 1055
    .line 1056
    move-object/from16 v33, v7

    .line 1057
    .line 1058
    :goto_1d
    move-object/from16 v3, v26

    .line 1059
    .line 1060
    goto/16 :goto_2a

    .line 1061
    .line 1062
    :cond_2b
    invoke-virtual {v3, v0}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v5

    .line 1066
    sget-object v0, Lׅ/q20;->H:Lׅ/fi0;

    .line 1067
    .line 1068
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 1069
    .line 1070
    sget-object v8, Lׅ/q20;->Р:Lׅ/ci0;

    .line 1071
    .line 1072
    iget v8, v8, Lׅ/zf0;->А:I

    .line 1073
    .line 1074
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 1075
    .line 1076
    .line 1077
    move-result v12
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_6

    .line 1078
    move-object/from16 v33, v7

    .line 1079
    .line 1080
    const/4 v7, 0x0

    .line 1081
    :goto_1e
    if-ge v7, v12, :cond_2d

    .line 1082
    .line 1083
    :try_start_17
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v26

    .line 1087
    add-int/lit8 v7, v7, 0x1

    .line 1088
    .line 1089
    move/from16 v27, v7

    .line 1090
    .line 1091
    move-object/from16 v7, v26

    .line 1092
    .line 1093
    check-cast v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 1094
    .line 1095
    if-eqz v6, :cond_2c

    .line 1096
    .line 1097
    invoke-static {v5, v7}, Lׅ/jv1;->C(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v7

    .line 1101
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1102
    .line 1103
    .line 1104
    move-result v7

    .line 1105
    if-eqz v7, :cond_2c

    .line 1106
    .line 1107
    move-object/from16 v7, v26

    .line 1108
    .line 1109
    goto :goto_1f

    .line 1110
    :catch_7
    move-exception v0

    .line 1111
    goto/16 :goto_29

    .line 1112
    .line 1113
    :cond_2c
    move/from16 v7, v27

    .line 1114
    .line 1115
    goto :goto_1e

    .line 1116
    :cond_2d
    move-object/from16 v7, v23

    .line 1117
    .line 1118
    :goto_1f
    check-cast v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 1119
    .line 1120
    if-nez v7, :cond_30

    .line 1121
    .line 1122
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 1123
    .line 1124
    .line 1125
    move-result v6

    .line 1126
    const/4 v7, 0x0

    .line 1127
    :goto_20
    if-ge v7, v6, :cond_2f

    .line 1128
    .line 1129
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v12

    .line 1133
    add-int/lit8 v7, v7, 0x1

    .line 1134
    .line 1135
    move-object/from16 v26, v5

    .line 1136
    .line 1137
    move-object v5, v12

    .line 1138
    check-cast v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 1139
    .line 1140
    move/from16 v27, v6

    .line 1141
    .line 1142
    iget-object v6, v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 1143
    .line 1144
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1145
    .line 1146
    .line 1147
    move-result v6

    .line 1148
    if-eqz v6, :cond_2e

    .line 1149
    .line 1150
    iget v5, v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 1151
    .line 1152
    if-ne v5, v8, :cond_2e

    .line 1153
    .line 1154
    move-object v7, v12

    .line 1155
    goto :goto_21

    .line 1156
    :cond_2e
    move-object/from16 v5, v26

    .line 1157
    .line 1158
    move/from16 v6, v27

    .line 1159
    .line 1160
    goto :goto_20

    .line 1161
    :cond_2f
    move-object/from16 v26, v5

    .line 1162
    .line 1163
    move-object/from16 v7, v23

    .line 1164
    .line 1165
    :goto_21
    check-cast v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 1166
    .line 1167
    if-nez v7, :cond_31

    .line 1168
    .line 1169
    const/4 v5, 0x0

    .line 1170
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v0

    .line 1174
    move-object v7, v0

    .line 1175
    check-cast v7, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 1176
    .line 1177
    goto :goto_22

    .line 1178
    :cond_30
    move-object/from16 v26, v5

    .line 1179
    .line 1180
    :cond_31
    :goto_22
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 1181
    .line 1182
    .line 1183
    move-result v0

    .line 1184
    if-eqz v0, :cond_33

    .line 1185
    .line 1186
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1187
    .line 1188
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1189
    .line 1190
    .line 1191
    const-string v2, "prepare unverified target="

    .line 1192
    .line 1193
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1194
    .line 1195
    .line 1196
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1197
    .line 1198
    .line 1199
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v0

    .line 1203
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1204
    .line 1205
    .line 1206
    new-instance v3, Lׅ/kv1;

    .line 1207
    .line 1208
    iget-object v0, v7, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 1209
    .line 1210
    if-nez v0, :cond_32

    .line 1211
    .line 1212
    move-object/from16 v8, v25

    .line 1213
    .line 1214
    :goto_23
    const/4 v11, 0x1

    .line 1215
    goto :goto_24

    .line 1216
    :cond_32
    move-object v8, v0

    .line 1217
    goto :goto_23

    .line 1218
    :goto_24
    new-array v0, v11, [Ljava/lang/Object;

    .line 1219
    .line 1220
    const/16 v18, 0x0

    .line 1221
    .line 1222
    aput-object v8, v0, v18

    .line 1223
    .line 1224
    const v2, 0x7f0809b8

    .line 1225
    .line 1226
    .line 1227
    invoke-virtual {v1, v2, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v0

    .line 1231
    invoke-direct {v3, v0}, Lׅ/kv1;-><init>(Ljava/lang/String;)V
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_7

    .line 1232
    .line 1233
    .line 1234
    goto/16 :goto_2a

    .line 1235
    .line 1236
    :cond_33
    const/4 v5, 0x0

    .line 1237
    :try_start_18
    invoke-virtual {v3, v14, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v0
    :try_end_18
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_18 .. :try_end_18} :catch_8
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_7

    .line 1241
    goto :goto_25

    .line 1242
    :catch_8
    move-exception v0

    .line 1243
    :try_start_19
    invoke-static {v2, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1244
    .line 1245
    .line 1246
    move-object/from16 v0, v23

    .line 1247
    .line 1248
    :goto_25
    if-eqz v0, :cond_34

    .line 1249
    .line 1250
    invoke-static {v0}, Lׅ/jv1;->o(Landroid/content/pm/PackageInfo;)J

    .line 1251
    .line 1252
    .line 1253
    move-result-wide v2

    .line 1254
    :goto_26
    move-wide/from16 v28, v2

    .line 1255
    .line 1256
    goto :goto_27

    .line 1257
    :cond_34
    const-wide/16 v2, -0x1

    .line 1258
    .line 1259
    goto :goto_26

    .line 1260
    :goto_27
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v27

    .line 1264
    move-object/from16 v25, v7

    .line 1265
    .line 1266
    invoke-static/range {v24 .. v29}, Lׅ/jv1;->Р(Ljava/lang/String;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Landroid/content/res/Resources;Landroid/content/res/Resources;J)Lׅ/vp0;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v0

    .line 1270
    move-object/from16 v7, v25

    .line 1271
    .line 1272
    move-object/from16 v2, v26

    .line 1273
    .line 1274
    move-wide/from16 v26, v28

    .line 1275
    .line 1276
    instance-of v3, v0, Lׅ/nv1;

    .line 1277
    .line 1278
    if-nez v3, :cond_35

    .line 1279
    .line 1280
    :goto_28
    move-object/from16 v3, v30

    .line 1281
    .line 1282
    goto :goto_2a

    .line 1283
    :cond_35
    new-instance v23, Lׅ/lv1;

    .line 1284
    .line 1285
    move-object/from16 v25, v0

    .line 1286
    .line 1287
    check-cast v25, Lׅ/nv1;

    .line 1288
    .line 1289
    invoke-static {v2, v7}, Lׅ/jv1;->C(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v28

    .line 1293
    move-object/from16 v24, v7

    .line 1294
    .line 1295
    invoke-direct/range {v23 .. v28}, Lׅ/lv1;-><init>(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lׅ/nv1;JLjava/lang/String;)V

    .line 1296
    .line 1297
    .line 1298
    move-object/from16 v3, v23

    .line 1299
    .line 1300
    goto :goto_2a

    .line 1301
    :catch_9
    move-object/from16 v33, v7

    .line 1302
    .line 1303
    move-object/from16 v26, v8

    .line 1304
    .line 1305
    iget-object v2, v5, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 1306
    .line 1307
    check-cast v2, Ljava/lang/String;

    .line 1308
    .line 1309
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1310
    .line 1311
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1312
    .line 1313
    .line 1314
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1315
    .line 1316
    .line 1317
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v0

    .line 1321
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_7

    .line 1322
    .line 1323
    .line 1324
    goto/16 :goto_1d

    .line 1325
    .line 1326
    :goto_29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1327
    .line 1328
    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1329
    .line 1330
    .line 1331
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1332
    .line 1333
    .line 1334
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v2

    .line 1338
    invoke-static {v10, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1339
    .line 1340
    .line 1341
    new-instance v3, Lׅ/kv1;

    .line 1342
    .line 1343
    const v2, 0x7f0803e3

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v1

    .line 1350
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v0

    .line 1354
    const-string v2, ": "

    .line 1355
    .line 1356
    invoke-static {v1, v2, v0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v0

    .line 1360
    invoke-direct {v3, v0}, Lׅ/kv1;-><init>(Ljava/lang/String;)V

    .line 1361
    .line 1362
    .line 1363
    :goto_2a
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 1364
    .line 1365
    new-instance v1, Lׅ/m;

    .line 1366
    .line 1367
    const/16 v2, 0x16

    .line 1368
    .line 1369
    move-object/from16 v7, v33

    .line 1370
    .line 1371
    invoke-direct {v1, v15, v3, v7, v2}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1372
    .line 1373
    .line 1374
    invoke-virtual {v0, v1}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 1375
    .line 1376
    .line 1377
    const/4 v8, 0x1

    .line 1378
    :goto_2b
    if-eqz v8, :cond_36

    .line 1379
    .line 1380
    goto :goto_31

    .line 1381
    :cond_36
    :try_start_1a
    invoke-virtual/range {v16 .. v16}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v0

    .line 1385
    move/from16 v1, v32

    .line 1386
    .line 1387
    const/4 v14, 0x2

    .line 1388
    if-ne v1, v14, :cond_37

    .line 1389
    .line 1390
    const/4 v8, 0x1

    .line 1391
    :goto_2c
    move-object/from16 v7, v22

    .line 1392
    .line 1393
    move-object/from16 v11, v31

    .line 1394
    .line 1395
    goto :goto_2d

    .line 1396
    :cond_37
    const/4 v8, 0x0

    .line 1397
    goto :goto_2c

    .line 1398
    :goto_2d
    invoke-virtual {v0, v11, v4, v7, v8}, Lׅ/fe1;->T0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Z)[Ljava/lang/CharSequence;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v0
    :try_end_1a
    .catch Ljava/lang/RuntimeException; {:try_start_1a .. :try_end_1a} :catch_b

    .line 1402
    move-object/from16 v2, v17

    .line 1403
    .line 1404
    const v1, 0x7f0d015b

    .line 1405
    .line 1406
    .line 1407
    :try_start_1b
    invoke-static {v2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v1

    .line 1411
    invoke-virtual/range {v16 .. v16}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v3

    .line 1415
    const v4, 0x7f0d0049

    .line 1416
    .line 1417
    .line 1418
    const/4 v5, 0x0

    .line 1419
    invoke-interface {v1, v4, v5, v5, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_1b
    .catch Ljava/lang/RuntimeException; {:try_start_1b .. :try_end_1b} :catch_a

    .line 1420
    .line 1421
    .line 1422
    const/4 v5, 0x0

    .line 1423
    goto :goto_30

    .line 1424
    :catch_a
    move-exception v0

    .line 1425
    :goto_2e
    const/4 v14, 0x2

    .line 1426
    goto :goto_2f

    .line 1427
    :catch_b
    move-exception v0

    .line 1428
    move-object/from16 v2, v17

    .line 1429
    .line 1430
    goto :goto_2e

    .line 1431
    :goto_2f
    new-array v1, v14, [Ljava/lang/CharSequence;

    .line 1432
    .line 1433
    const v3, 0x7f0803e3

    .line 1434
    .line 1435
    .line 1436
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v3

    .line 1440
    const/4 v5, 0x0

    .line 1441
    aput-object v3, v1, v5

    .line 1442
    .line 1443
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v0

    .line 1447
    const/16 v19, 0x1

    .line 1448
    .line 1449
    aput-object v0, v1, v19

    .line 1450
    .line 1451
    move-object v0, v1

    .line 1452
    :goto_30
    const v1, 0x7f0d015d

    .line 1453
    .line 1454
    .line 1455
    invoke-static {v2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v1

    .line 1459
    const v2, 0x7f0d0056

    .line 1460
    .line 1461
    .line 1462
    invoke-interface {v1, v2, v5, v5, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1463
    .line 1464
    .line 1465
    :cond_38
    :goto_31
    return-void

    .line 1466
    nop

    :sswitch_data_0
    .sparse-switch
        -0x45784127 -> :sswitch_4
        -0x3a5bd08a -> :sswitch_3
        -0x29cf5b9 -> :sswitch_2
        0xfbfd67c -> :sswitch_1
        0x30b78e68 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public final х(Ljava/lang/Object;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ar;->K:Landroid/content/Context;

    .line 2
    .line 3
    instance-of v1, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v4, p1

    .line 9
    check-cast v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 10
    .line 11
    iget-object p1, v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 12
    .line 13
    array-length p1, p1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object p1, p0, Lׅ/ar;->x:Lׅ/bf1;

    .line 18
    .line 19
    iget-object v1, v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    instance-of v1, p1, Lׅ/ag1;

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :cond_2
    move-object v2, p1

    .line 31
    check-cast v2, Lׅ/ag1;

    .line 32
    .line 33
    new-instance v5, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v6, Lׅ/gk1;

    .line 39
    .line 40
    invoke-direct {v6}, Lׅ/gk1;-><init>()V

    .line 41
    .line 42
    .line 43
    :try_start_0
    new-instance v7, Landroid/content/Intent;

    .line 44
    .line 45
    invoke-direct {v7}, Landroid/content/Intent;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v3, p0, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 49
    .line 50
    invoke-interface/range {v2 .. v7}, Lׅ/ag1;->u0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Ljava/util/ArrayList;Lׅ/gk1;Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {v6}, Lׅ/gk1;->close()V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    :try_start_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result p1
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    const/4 v1, 0x0

    .line 68
    const-string v2, "android.intent.extra.STREAM"

    .line 69
    .line 70
    const/4 v3, 0x1

    .line 71
    if-le p1, v3, :cond_4

    .line 72
    .line 73
    :try_start_2
    const-string p1, "android.intent.action.SEND_MULTIPLE"

    .line 74
    .line 75
    invoke-virtual {v7, p1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-le p1, v3, :cond_5

    .line 83
    .line 84
    invoke-virtual {v7, v2, v5}, Landroid/content/Intent;->putParcelableArrayListExtra(Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :catchall_0
    move-exception v0

    .line 89
    move-object p1, v0

    .line 90
    goto/16 :goto_4

    .line 91
    .line 92
    :catch_0
    move-exception v0

    .line 93
    move-object p1, v0

    .line 94
    goto :goto_3

    .line 95
    :cond_4
    const-string p1, "android.intent.action.SEND"

    .line 96
    .line 97
    invoke-virtual {v7, p1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-lez p1, :cond_5

    .line 105
    .line 106
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Landroid/os/Parcelable;

    .line 111
    .line 112
    invoke-virtual {v7, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 113
    .line 114
    .line 115
    :cond_5
    :goto_1
    const-string p1, "android.intent.extra.TITLE"

    .line 116
    .line 117
    invoke-virtual {v7, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    new-instance v2, Landroid/content/ClipData;

    .line 122
    .line 123
    invoke-virtual {v7}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    filled-new-array {v4}, [Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    new-instance v8, Landroid/content/ClipData$Item;

    .line 132
    .line 133
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Landroid/net/Uri;

    .line 138
    .line 139
    const/4 v9, 0x0

    .line 140
    invoke-direct {v8, v9, v9, v9, v1}, Landroid/content/ClipData$Item;-><init>(Ljava/lang/CharSequence;Ljava/lang/String;Landroid/content/Intent;Landroid/net/Uri;)V

    .line 141
    .line 142
    .line 143
    invoke-direct {v2, p1, v4, v8}, Landroid/content/ClipData;-><init>(Ljava/lang/CharSequence;[Ljava/lang/String;Landroid/content/ClipData$Item;)V

    .line 144
    .line 145
    .line 146
    const/4 p1, 0x1

    .line 147
    :goto_2
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-ge p1, v1, :cond_6

    .line 152
    .line 153
    new-instance v1, Landroid/content/ClipData$Item;

    .line 154
    .line 155
    invoke-virtual {v5, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    check-cast v4, Landroid/net/Uri;

    .line 160
    .line 161
    invoke-direct {v1, v9, v9, v9, v4}, Landroid/content/ClipData$Item;-><init>(Ljava/lang/CharSequence;Ljava/lang/String;Landroid/content/Intent;Landroid/net/Uri;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2, v1}, Landroid/content/ClipData;->addItem(Landroid/content/ClipData$Item;)V

    .line 165
    .line 166
    .line 167
    add-int/lit8 p1, p1, 0x1

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    invoke-virtual {v7, v2}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    const p1, 0x7f080963

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-static {v7, p1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    const/high16 v1, 0x10000000

    .line 188
    .line 189
    invoke-virtual {p1, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 196
    .line 197
    .line 198
    invoke-virtual {v6}, Lׅ/gk1;->close()V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :goto_3
    :try_start_3
    const-string v0, "DataCmdExecutor"

    .line 203
    .line 204
    const-string v1, ""

    .line 205
    .line 206
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 207
    .line 208
    .line 209
    invoke-virtual {v6}, Lׅ/gk1;->close()V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :goto_4
    invoke-virtual {v6}, Lׅ/gk1;->close()V

    .line 214
    .line 215
    .line 216
    throw p1
.end method
