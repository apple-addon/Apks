.class Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/DspUpgradeNewHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadPluginItem"
.end annotation


# instance fields
.field private info:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field private mMd5_code:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/DspUpgradeNewHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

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
    sget-object v1, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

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
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->mkdir()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$000()Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "DownloadPluginItem -> lodcalFile mkdir success\uff01"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$000()Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "DownloadPluginItem -> lodcalFile mkdir fail\uff01"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    :goto_0
    new-instance v0, Ljava/io/File;

    .line 43
    .line 44
    sget-object v1, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/io/File;->mkdir()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$000()Lorg/apache/log4j/Logger;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "DownloadPluginItem -> savePathFile mkdir success\uff01"

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    invoke-static {}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$000()Lorg/apache/log4j/Logger;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "DownloadPluginItem -> savePathFile mkdir fail\uff01"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_1
    new-instance v0, Ljava/io/File;

    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    sget-object v2, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-object v2, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 93
    .line 94
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v2, ".so.hiby"

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-instance v1, Ljava/io/File;

    .line 114
    .line 115
    new-instance v2, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 126
    .line 127
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v3, ".so"

    .line 135
    .line 136
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    new-instance v2, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 159
    .line 160
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getUrl()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    new-instance v3, Ljava/net/URL;

    .line 172
    .line 173
    invoke-direct {v3, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    const/16 v3, 0x7d0

    .line 181
    .line 182
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/net/URLConnection;->getContentLength()I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-lez v3, :cond_4

    .line 193
    .line 194
    invoke-virtual {v2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 199
    .line 200
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    if-eqz v3, :cond_4

    .line 205
    .line 206
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-virtual {v4, v2}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->copyInputStream(Ljava/io/InputStream;)Ljava/io/ByteArrayOutputStream;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    if-eqz v2, :cond_4

    .line 215
    .line 216
    new-instance v4, Ljava/io/ByteArrayInputStream;

    .line 217
    .line 218
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-direct {v4, v5}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 223
    .line 224
    .line 225
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    invoke-virtual {v5, v3, v4}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->isTheFileIntegrited(Ljava/lang/String;Ljava/io/InputStream;)Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    new-instance v4, Ljava/io/ByteArrayInputStream;

    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-direct {v4, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 240
    .line 241
    .line 242
    if-eqz v3, :cond_4

    .line 243
    .line 244
    iget-object v2, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 245
    .line 246
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 247
    .line 248
    invoke-static {v2, v3}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$100(Lcom/auraudio/music/helpers/DspUpgradeNewHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 249
    .line 250
    .line 251
    iget-object v2, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 252
    .line 253
    iget-object v3, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 254
    .line 255
    invoke-static {v2, v3}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$200(Lcom/auraudio/music/helpers/DspUpgradeNewHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 256
    .line 257
    .line 258
    invoke-direct {p0, v0, v1, v4}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->savedataTolocal(Ljava/io/File;Ljava/io/File;Ljava/io/InputStream;)V

    .line 259
    .line 260
    .line 261
    invoke-static {v1}, LG4/a;->X(Ljava/io/File;)V

    .line 262
    .line 263
    .line 264
    iget-object v0, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 265
    .line 266
    iget-object v1, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 267
    .line 268
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$300(Lcom/auraudio/music/helpers/DspUpgradeNewHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 269
    .line 270
    .line 271
    iget-object v0, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 272
    .line 273
    invoke-static {v0}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$400(Lcom/auraudio/music/helpers/DspUpgradeNewHelper;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 274
    .line 275
    .line 276
    goto :goto_3

    .line 277
    :catch_0
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 278
    .line 279
    invoke-static {v0}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->access$500(Lcom/auraudio/music/helpers/DspUpgradeNewHelper;)V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :goto_2
    throw v0

    .line 284
    :goto_3
    return-void
.end method
