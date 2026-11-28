.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadPluginItem"
.end annotation


# instance fields
.field downloadSuccess:Z

.field private infolist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->downloadSuccess:Z

    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->infolist:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method private download(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z
    .locals 10

    .line 1
    const-string v0, " isSuccess\uff1a "

    .line 2
    .line 3
    const-string v1, "download plug "

    .line 4
    .line 5
    const-string v2, "DownloadPluginItem"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v6, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 15
    .line 16
    invoke-static {v6}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    invoke-virtual {v6}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v6, "/Plugins"

    .line 32
    .line 33
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    new-instance v6, Ljava/io/File;

    .line 41
    .line 42
    invoke-direct {v6, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    if-nez v7, :cond_0

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/io/File;->mkdir()Z

    .line 52
    .line 53
    .line 54
    :cond_0
    new-instance v6, Ljava/io/File;

    .line 55
    .line 56
    new-instance v7, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    sget-object v5, Ljava/io/File;->separator:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v5, ".so"

    .line 77
    .line 78
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-direct {v6, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v5, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getUrl()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    new-instance v7, Ljava/net/URL;

    .line 112
    .line 113
    invoke-direct {v7, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const/16 v7, 0x7d0

    .line 121
    .line 122
    invoke-virtual {v5, v7}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5, v7}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v5}, Ljava/net/URLConnection;->getContentLength()I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    if-lez v7, :cond_1

    .line 133
    .line 134
    invoke-virtual {v5}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    if-eqz v7, :cond_1

    .line 143
    .line 144
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-virtual {v8, v5}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->copyInputStream(Ljava/io/InputStream;)Ljava/io/ByteArrayOutputStream;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    if-eqz v5, :cond_1

    .line 153
    .line 154
    new-instance v8, Ljava/io/ByteArrayInputStream;

    .line 155
    .line 156
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    invoke-direct {v8, v9}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-virtual {v9, v7, v8}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->isTheFileIntegrited(Ljava/lang/String;Ljava/io/InputStream;)Z

    .line 168
    .line 169
    .line 170
    move-result v7

    .line 171
    new-instance v8, Ljava/io/ByteArrayInputStream;

    .line 172
    .line 173
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-direct {v8, v5}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 178
    .line 179
    .line 180
    if-eqz v7, :cond_1

    .line 181
    .line 182
    invoke-direct {p0, v6, v8}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->savedataTolocal(Ljava/io/File;Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 183
    .line 184
    .line 185
    const/4 v3, 0x1

    .line 186
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 189
    .line 190
    .line 191
    :goto_0
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    return v3

    .line 215
    :catchall_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 241
    .line 242
    .line 243
    return v4

    .line 244
    :catch_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 247
    .line 248
    .line 249
    goto :goto_0
.end method

.method private savedataTolocal(Ljava/io/File;Ljava/io/InputStream;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 8
    .line 9
    .line 10
    :cond_0
    new-instance v0, Ljava/io/FileOutputStream;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x400

    .line 16
    .line 17
    new-array p1, p1, [B

    .line 18
    .line 19
    :goto_0
    invoke-virtual {p2, p1}, Ljava/io/InputStream;->read([B)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, -0x1

    .line 24
    if-eq v1, v2, :cond_1

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, p1, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/io/InputStream;->close()V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->infolist:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-lez v1, :cond_4

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->infolist:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ge v1, v3, :cond_1

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->infolist:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 31
    .line 32
    invoke-direct {p0, v3}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->download(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    iput-boolean v4, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->downloadSuccess:Z

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    new-instance v5, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v6, "CPU_ABI_"

    .line 59
    .line 60
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    sget-object v5, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v6, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 77
    .line 78
    invoke-static {v6}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v4, v3, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    iget-boolean v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->downloadSuccess:Z

    .line 86
    .line 87
    if-eqz v3, :cond_2

    .line 88
    .line 89
    add-int/lit8 v1, v1, 0x1

    .line 90
    .line 91
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->infolist:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-lt v1, v3, :cond_0

    .line 98
    .line 99
    :cond_2
    if-lez v2, :cond_3

    .line 100
    .line 101
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 106
    .line 107
    invoke-static {v2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-static {v2}, Lcom/hiby/music/sdk/util/DspUtil;->getSavePath(Landroid/content/Context;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v1, v2, v0}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspChainUpgrade(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 123
    .line 124
    invoke-static {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    new-instance v1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem$1;

    .line 129
    .line 130
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem$1;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 138
    .line 139
    invoke-static {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$800(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const/4 v1, 0x1

    .line 144
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;->IsCanNotSavePluginvalues(Z)V

    .line 145
    .line 146
    .line 147
    :cond_4
    :goto_0
    return-void
.end method
