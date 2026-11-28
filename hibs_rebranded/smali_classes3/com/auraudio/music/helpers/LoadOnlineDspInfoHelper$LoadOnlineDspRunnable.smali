.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;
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
    name = "LoadOnlineDspRunnable"
.end annotation


# instance fields
.field private mRespond:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;

.field private sleepTime:J

.field final synthetic this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;JLjava/lang/String;Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->sleepTime:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->url:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->mRespond:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->optimizeAndSaveDatas(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;ZLjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->respond(ZLjava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private optimizeAndSaveDatas(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->showNameList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge v0, v1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    iget-object v5, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 36
    .line 37
    invoke-static {v5}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v2, v3, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lcom/hiby/music/sdk/util/DspUtil;->addShowNameList(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    return-void
.end method

.method private respond(ZLjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->mRespond:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;->onRespond(ZLjava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->isConnectInternet(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    :try_start_0
    iget-wide v2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->sleepTime:J

    .line 16
    .line 17
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Ljava/net/URL;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->url:Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {v2, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/16 v3, 0x7d0

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 37
    .line 38
    .line 39
    new-instance v3, Ljava/io/BufferedReader;

    .line 40
    .line 41
    new-instance v4, Ljava/io/InputStreamReader;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-direct {v4, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    const-string v2, ""

    .line 54
    .line 55
    move-object v4, v2

    .line 56
    :goto_0
    :try_start_1
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    if-eqz v5, :cond_0

    .line 61
    .line 62
    new-instance v6, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    const-string v3, "DSP Info"

    .line 79
    .line 80
    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_1

    .line 88
    .line 89
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->respond(ZLjava/util/List;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    new-instance v2, Lcom/google/gson/Gson;

    .line 94
    .line 95
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 96
    .line 97
    .line 98
    new-instance v3, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$1;

    .line 99
    .line 100
    invoke-direct {v3, p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$1;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v2, v4, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Lcom/auraudio/music/tools/DspPluginInfo;

    .line 112
    .line 113
    const-string v3, "1"

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginInfo;->getResult()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-nez v3, :cond_2

    .line 124
    .line 125
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->respond(ZLjava/util/List;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 130
    .line 131
    const/4 v4, 0x1

    .line 132
    invoke-static {v3, v4}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$302(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Z)Z

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginInfo;->getData()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    if-eqz v2, :cond_3

    .line 140
    .line 141
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_3

    .line 146
    .line 147
    iget-object v3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 148
    .line 149
    invoke-static {v3}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$400(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-interface {v3, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 154
    .line 155
    .line 156
    invoke-direct {p0, v2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->optimizeAndSaveDatas(Ljava/util/List;)V

    .line 157
    .line 158
    .line 159
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->getInstance()Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    iget-object v5, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 164
    .line 165
    invoke-static {v5}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    invoke-virtual {v3, v2, v5}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->AddDataToDatabase(Ljava/util/List;Landroid/content/Context;)V

    .line 170
    .line 171
    .line 172
    :cond_3
    invoke-direct {p0, v4, v2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->respond(ZLjava/util/List;)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :catch_0
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->respond(ZLjava/util/List;)V

    .line 177
    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_4
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->getInstance()Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    new-instance v1, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;

    .line 185
    .line 186
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;-><init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->SetDownloadlistener(Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;)Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    iget-object v1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 194
    .line 195
    invoke-static {v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->getDataFromDatabase(Landroid/content/Context;)V

    .line 200
    .line 201
    .line 202
    :goto_1
    return-void
.end method
