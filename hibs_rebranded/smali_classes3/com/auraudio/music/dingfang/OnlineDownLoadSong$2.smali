.class Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/OnlineDownLoadSong$IDownloadCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->downloadAll(Landroid/content/Context;Lorg/json/JSONArray;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$downloadProgressCount:[I

.field final synthetic val$downloadSuccessCount:[I

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$musicsTotal:I


# direct methods
.method public constructor <init>([I[IILandroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$downloadSuccessCount:[I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$downloadProgressCount:[I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$musicsTotal:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private onAddTaskToQueueProgress()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$downloadProgressCount:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 5
    .line 6
    add-int/lit8 v2, v2, 0x1

    .line 7
    .line 8
    aput v2, v0, v1

    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$musicsTotal:I

    .line 11
    .line 12
    if-lt v2, v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$mContext:Landroid/content/Context;

    .line 15
    .line 16
    const v2, 0x7f13062c

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$downloadSuccessCount:[I

    .line 24
    .line 25
    aget v2, v2, v1

    .line 26
    .line 27
    const-string v3, ")"

    .line 28
    .line 29
    const v4, 0x7f130229

    .line 30
    .line 31
    .line 32
    const-string v5, "("

    .line 33
    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$mContext:Landroid/content/Context;

    .line 42
    .line 43
    const v2, 0x7f13020f

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$mContext:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iget v6, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$musicsTotal:I

    .line 74
    .line 75
    if-eq v2, v6, :cond_1

    .line 76
    .line 77
    new-instance v2, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$musicsTotal:I

    .line 89
    .line 90
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$downloadSuccessCount:[I

    .line 91
    .line 92
    aget v1, v5, v1

    .line 93
    .line 94
    sub-int/2addr v0, v1

    .line 95
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$mContext:Landroid/content/Context;

    .line 99
    .line 100
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$mContext:Landroid/content/Context;

    .line 115
    .line 116
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :cond_2
    return-void
.end method


# virtual methods
.method public onFailure()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->onAddTaskToQueueProgress()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->val$downloadSuccessCount:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v2, v0, v1

    .line 5
    .line 6
    add-int/lit8 v2, v2, 0x1

    .line 7
    .line 8
    aput v2, v0, v1

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$2;->onAddTaskToQueueProgress()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
