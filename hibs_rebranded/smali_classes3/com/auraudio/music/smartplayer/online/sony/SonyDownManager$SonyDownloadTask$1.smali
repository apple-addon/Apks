.class Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->startDownload()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

.field final synthetic val$key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->val$key:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 7

    .line 1
    :try_start_0
    check-cast p1, Lorg/json/JSONArray;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-virtual {p1, p2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string p2, "url"

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    const-string p1, "\\."

    .line 15
    .line 16
    invoke-virtual {v4, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    array-length p2, p1

    .line 21
    add-int/lit8 p2, p2, -0x1

    .line 22
    .line 23
    aget-object p1, p1, p2

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$500(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    const-string v0, "[\\s\\\\/:\\*\\?\\\"<>\\|]"

    .line 32
    .line 33
    const-string v1, " "

    .line 34
    .line 35
    invoke-virtual {p3, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$502(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    new-instance p2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p3, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p3, "/"

    .line 63
    .line 64
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 68
    .line 69
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$500(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p3, ".hsc"

    .line 77
    .line 78
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 86
    .line 87
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-virtual {p3, p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->setLocalPath(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 95
    .line 96
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getFormat()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_0

    .line 109
    .line 110
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 111
    .line 112
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->setFormat(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :catch_0
    move-exception p1

    .line 121
    goto :goto_1

    .line 122
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 123
    .line 124
    new-instance p2, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 125
    .line 126
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->val$key:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 133
    .line 134
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 135
    .line 136
    .line 137
    move-result-object p3

    .line 138
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLocalPath()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    new-instance v6, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;

    .line 143
    .line 144
    invoke-direct {v6, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;)V

    .line 145
    .line 146
    .line 147
    const/4 v1, 0x0

    .line 148
    move-object v0, p2

    .line 149
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;-><init>(ZLjava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$702(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 157
    .line 158
    .line 159
    :goto_2
    return-void
.end method
