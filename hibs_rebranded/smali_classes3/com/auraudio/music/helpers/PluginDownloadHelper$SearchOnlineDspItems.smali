.class Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/PluginDownloadHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SearchOnlineDspItems"
.end annotation


# instance fields
.field private isShowLog:Z

.field private sleepTime:J

.field final synthetic this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/PluginDownloadHelper;JLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->isShowLog:Z

    .line 8
    .line 9
    iput-wide p2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->sleepTime:J

    .line 10
    .line 11
    iput-object p4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->url:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    const-string v0, "online_data_save_to local_for_dsp"

    .line 2
    .line 3
    :try_start_0
    iget-wide v1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->sleepTime:J

    .line 4
    .line 5
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/net/URL;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->url:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-boolean v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->isShowLog:Z
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    const-string v3, "PluginDownloadHelper"

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v4, "run: url: "

    .line 31
    .line 32
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->url:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception v0

    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :catch_1
    move-exception v0

    .line 52
    goto/16 :goto_2

    .line 53
    .line 54
    :catch_2
    move-exception v0

    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_0
    :goto_0
    const/16 v2, 0x7d0

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 63
    .line 64
    .line 65
    new-instance v2, Ljava/io/BufferedReader;

    .line 66
    .line 67
    new-instance v4, Ljava/io/InputStreamReader;

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v4, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 74
    .line 75
    .line 76
    invoke-direct {v2, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    .line 78
    .line 79
    const-string v1, ""

    .line 80
    .line 81
    move-object v4, v1

    .line 82
    :goto_1
    :try_start_2
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    if-eqz v5, :cond_1

    .line 87
    .line 88
    new-instance v6, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    goto :goto_1

    .line 104
    :cond_1
    iget-boolean v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->isShowLog:Z

    .line 105
    .line 106
    if-eqz v2, :cond_2

    .line 107
    .line 108
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v5, "result: "

    .line 114
    .line 115
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v2, v0, v5, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    iget-boolean v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->isShowLog:Z

    .line 141
    .line 142
    if-eqz v2, :cond_3

    .line 143
    .line 144
    new-instance v2, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    const-string v5, "run: localresult.equals(result): "

    .line 150
    .line 151
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    :cond_3
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_5

    .line 173
    .line 174
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-virtual {v1, v0, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 183
    .line 184
    .line 185
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_4

    .line 190
    .line 191
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 192
    .line 193
    invoke-static {v0, v4}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$000(Lcom/auraudio/music/helpers/PluginDownloadHelper;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 198
    .line 199
    invoke-static {v0, v4}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$100(Lcom/auraudio/music/helpers/PluginDownloadHelper;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 204
    .line 205
    sget-object v2, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;->DOWNLODA_FAILED:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;

    .line 206
    .line 207
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$200(Lcom/auraudio/music/helpers/PluginDownloadHelper;Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$SearchOnlineDspItems;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 218
    .line 219
    sget-object v1, Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;->DOWNLODA_FAILED:Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;

    .line 220
    .line 221
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$200(Lcom/auraudio/music/helpers/PluginDownloadHelper;Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V

    .line 222
    .line 223
    .line 224
    :cond_5
    :goto_4
    return-void
.end method
