.class Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/DspUpgradeHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadPluginItem"
.end annotation


# instance fields
.field private info:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field private mMd5_code:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/DspUpgradeHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 7
    .line 8
    return-void
.end method

.method private savedataTolocal(Ljava/io/File;Ljava/io/File;Ljava/io/InputStream;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileOutputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x400

    .line 7
    .line 8
    new-array v1, v1, [B

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p3, v1}, Ljava/io/InputStream;->read([B)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, -0x1

    .line 15
    if-eq v2, v3, :cond_0

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v0, v1, v3, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/io/InputStream;->close()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->mkdir()Z

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_0
    :goto_0
    new-instance v0, Ljava/io/File;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, ".so.hiby"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Ljava/io/File;

    .line 55
    .line 56
    new-instance v2, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v3, ".so"

    .line 76
    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 100
    .line 101
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getUrl()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    new-instance v3, Ljava/net/URL;

    .line 113
    .line 114
    invoke-direct {v3, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const/16 v3, 0x7d0

    .line 122
    .line 123
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/net/URLConnection;->getContentLength()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-lez v3, :cond_1

    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    if-eqz v3, :cond_1

    .line 146
    .line 147
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-virtual {v4, v2}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->copyInputStream(Ljava/io/InputStream;)Ljava/io/ByteArrayOutputStream;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-eqz v2, :cond_1

    .line 156
    .line 157
    new-instance v4, Ljava/io/ByteArrayInputStream;

    .line 158
    .line 159
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-direct {v4, v5}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 164
    .line 165
    .line 166
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-virtual {v5, v3, v4}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->isTheFileIntegrited(Ljava/lang/String;Ljava/io/InputStream;)Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    new-instance v4, Ljava/io/ByteArrayInputStream;

    .line 175
    .line 176
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-direct {v4, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 181
    .line 182
    .line 183
    if-eqz v3, :cond_1

    .line 184
    .line 185
    iget-object v2, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 186
    .line 187
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 188
    .line 189
    invoke-static {v2, v3}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->access$000(Lcom/auraudio/music/helpers/DspUpgradeHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 193
    .line 194
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 195
    .line 196
    invoke-static {v2, v3}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->access$100(Lcom/auraudio/music/helpers/DspUpgradeHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 197
    .line 198
    .line 199
    invoke-direct {p0, v0, v1, v4}, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->savedataTolocal(Ljava/io/File;Ljava/io/File;Ljava/io/InputStream;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v1}, LG4/a;->W(Ljava/io/File;)V

    .line 203
    .line 204
    .line 205
    iget-object v0, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 206
    .line 207
    iget-object v1, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 208
    .line 209
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->access$200(Lcom/auraudio/music/helpers/DspUpgradeHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 213
    .line 214
    invoke-static {v0}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->access$300(Lcom/auraudio/music/helpers/DspUpgradeHelper;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :catch_0
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/helpers/DspUpgradeHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 219
    .line 220
    invoke-static {v0}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->access$400(Lcom/auraudio/music/helpers/DspUpgradeHelper;)V

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :goto_1
    throw v0

    .line 225
    :goto_2
    return-void
.end method
