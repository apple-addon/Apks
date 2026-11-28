.class public final Lׅ/kr;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/kr;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/kr;->y:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/kr;->A:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/kr;->X:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lׅ/kr;->x:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/kr;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/kr;->y:Ljava/lang/Object;

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/kr;->X:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    iget-object v5, p0, Lׅ/kr;->A:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v6, p0, Lׅ/kr;->x:Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    check-cast v6, Ljava/lang/String;

    .line 19
    .line 20
    check-cast v5, Ljava/lang/String;

    .line 21
    .line 22
    sget v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->F:I

    .line 23
    .line 24
    new-instance v0, Ljava/io/File;

    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-direct {v0, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-static {v5}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_mkdirs_for_file(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    new-array v4, v4, [Z

    .line 50
    .line 51
    aput-boolean v7, v4, v7

    .line 52
    .line 53
    check-cast v3, Lׅ/pn1;

    .line 54
    .line 55
    invoke-interface {v3, v4}, Lׅ/pn1;->X([Z)Landroid/graphics/Bitmap;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-nez v3, :cond_1

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    move-exception v0

    .line 66
    const-string v5, "SelectAlbumArtActivity"

    .line 67
    .line 68
    invoke-static {v5, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    aget-boolean v2, v4, v7

    .line 73
    .line 74
    invoke-static {v0, v3, v2}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->K(Ljava/io/File;Landroid/graphics/Bitmap;Z)V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_4

    .line 82
    .line 83
    new-instance v0, Ljava/io/File;

    .line 84
    .line 85
    invoke-virtual {v6}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_2

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 99
    .line 100
    .line 101
    :cond_2
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_mkdirs_for_file(Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    if-nez v3, :cond_3

    .line 109
    .line 110
    :try_start_1
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    aget-boolean v2, v4, v7

    .line 115
    .line 116
    invoke-static {v0, v3, v2}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->K(Ljava/io/File;Landroid/graphics/Bitmap;Z)V

    .line 117
    .line 118
    .line 119
    :catch_1
    :cond_4
    :goto_1
    check-cast v1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 120
    .line 121
    const v0, 0x7f0d015c

    .line 122
    .line 123
    .line 124
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const v2, 0x7f0d003c

    .line 129
    .line 130
    .line 131
    const/4 v3, 0x0

    .line 132
    invoke-interface {v0, v2, v7, v7, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, v1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 136
    .line 137
    new-instance v2, Lׅ/mn1;

    .line 138
    .line 139
    invoke-direct {v2, v1, v7}, Lׅ/mn1;-><init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 140
    .line 141
    .line 142
    const-wide/16 v3, 0x64

    .line 143
    .line 144
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :pswitch_0
    check-cast v1, Lׅ/cb0;

    .line 149
    .line 150
    check-cast v5, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 151
    .line 152
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    :try_start_2
    const-string v1, "__RestProvider"

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    const-string v1, "DbLoader"

    .line 173
    .line 174
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 175
    .line 176
    .line 177
    const/4 v4, 0x0

    .line 178
    :goto_2
    check-cast v3, Landroid/os/Handler;

    .line 179
    .line 180
    check-cast v6, Lׅ/re;

    .line 181
    .line 182
    new-instance v0, Lׅ/jr;

    .line 183
    .line 184
    invoke-direct {v0, v4, v6}, Lׅ/jr;-><init>(ZLׅ/re;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
