.class Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/download/DownloadClient$DownloadStartListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->download(Landroid/content/Context;Lorg/json/JSONObject;IJZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$isNeedPrice:Z

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$musicInfo:Lorg/json/JSONObject;

.field final synthetic val$showHint:Z


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;Landroid/content/Context;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$musicInfo:Lorg/json/JSONObject;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$showHint:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$isNeedPrice:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V
    .locals 10

    .line 1
    move-object v1, p0

    .line 2
    const-wide/16 v2, -0x1

    .line 3
    .line 4
    cmp-long v0, p6, v2

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    iget-object v0, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$musicInfo:Lorg/json/JSONObject;

    .line 9
    .line 10
    const-string v2, "id"

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    move-wide v6, v2

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    move-wide/from16 v6, p6

    .line 23
    .line 24
    :goto_0
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    cmp-long v0, v6, v2

    .line 27
    .line 28
    if-lez v0, :cond_5

    .line 29
    .line 30
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    goto :goto_4

    .line 37
    :cond_1
    const v0, 0x7f130737

    .line 38
    .line 39
    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    iget-object v2, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$mContext:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    move-object v3, v2

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object v3, p1

    .line 51
    :goto_1
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget-object v2, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$mContext:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move-object v2, p3

    .line 65
    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v5, ""

    .line 71
    .line 72
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-static {v2}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v2, "/"

    .line 83
    .line 84
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_4

    .line 96
    .line 97
    iget-object v5, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$mContext:Landroid/content/Context;

    .line 98
    .line 99
    invoke-virtual {v5, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    goto :goto_3

    .line 104
    :cond_4
    move-object v0, p4

    .line 105
    :goto_3
    new-instance v5, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    iget-object v2, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$mContext:Landroid/content/Context;

    .line 128
    .line 129
    iget-boolean v8, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$showHint:Z

    .line 130
    .line 131
    iget-boolean v9, v1, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$6;->val$isNeedPrice:Z

    .line 132
    .line 133
    move-object v5, p2

    .line 134
    invoke-static/range {v2 .. v9}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->download(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZ)V

    .line 135
    .line 136
    .line 137
    :cond_5
    :goto_4
    return-void
.end method
