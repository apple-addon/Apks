.class Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DlnaDeviceEx"
.end annotation


# instance fields
.field public audioContents:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            ">;"
        }
    .end annotation
.end field

.field public avtActionUrl:Ljava/lang/String;

.field private volatile bquit:Z

.field public cdsActionUrl:Ljava/lang/String;

.field public device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

.field dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

.field private fetchThread:Ljava/lang/Thread;

.field public imageContents:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            ">;"
        }
    .end annotation
.end field

.field private nLastAudioCounts:I

.field private nLastVedioCounts:I

.field private nWaterMarkAudio:I

.field private nWaterMarkVedio:I

.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

.field public videoContents:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->cdsActionUrl:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkAudio:I

    .line 19
    .line 20
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkVedio:I

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastAudioCounts:I

    .line 24
    .line 25
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastVedioCounts:I

    .line 26
    .line 27
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->fetchThread:Ljava/lang/Thread;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->avtActionUrl:Ljava/lang/String;

    .line 30
    .line 31
    iput-boolean v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->bquit:Z

    .line 32
    .line 33
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 36
    .line 37
    iget v0, p2, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->type:I

    .line 38
    .line 39
    sget v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMS:I

    .line 40
    .line 41
    if-ne v0, v1, :cond_0

    .line 42
    .line 43
    iget-object p2, p2, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 44
    .line 45
    sget-object v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->CDS_TYPEString:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1, p2, v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->cdsActionUrl:Ljava/lang/String;

    .line 52
    .line 53
    new-instance p1, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 59
    .line 60
    new-instance p1, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 66
    .line 67
    new-instance p1, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    sget v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->DEVICE_TYPE_DMR:I

    .line 76
    .line 77
    if-ne v0, v1, :cond_1

    .line 78
    .line 79
    iget-object p2, p2, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 80
    .line 81
    sget-object v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->AVT_TYPEString:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p1, p2, v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->avtActionUrl:Ljava/lang/String;

    .line 88
    .line 89
    new-instance p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;

    .line 90
    .line 91
    invoke-direct {p1}, Lcom/hiby/dlna/dlnaserver/RenderStatus;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    .line 95
    .line 96
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic access$700(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->bquit:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$800(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;Lcom/hiby/dlna/dlnaserver/ContentInfo;Ljava/util/ArrayList;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->browseDirectory(Lcom/hiby/dlna/dlnaserver/ContentInfo;Ljava/util/ArrayList;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$900(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;Lcom/hiby/dlna/dlnaserver/ContentInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->parseMetaDataInfo(Lcom/hiby/dlna/dlnaserver/ContentInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private browseDirectory(Lcom/hiby/dlna/dlnaserver/ContentInfo;Ljava/util/ArrayList;)I
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/ContentInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-le v1, v0, :cond_0

    .line 5
    .line 6
    move v2, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x5

    .line 9
    :goto_0
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    :goto_1
    iget v5, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 12
    .line 13
    if-ge v4, v5, :cond_6

    .line 14
    .line 15
    iget-boolean v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->bquit:Z

    .line 16
    .line 17
    if-nez v5, :cond_6

    .line 18
    .line 19
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 20
    .line 21
    iget-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->cdsActionUrl:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v7, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v5, v6, v7, v4, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$100(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;II)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    if-nez v5, :cond_2

    .line 30
    .line 31
    sub-int/2addr v0, v2

    .line 32
    add-int/2addr v4, v2

    .line 33
    if-le v0, v1, :cond_1

    .line 34
    .line 35
    :goto_2
    const/4 v2, 0x5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v2, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const/4 v6, 0x0

    .line 40
    :goto_3
    array-length v7, v5

    .line 41
    if-ge v6, v7, :cond_5

    .line 42
    .line 43
    aget-object v7, v5, v6

    .line 44
    .line 45
    iget v8, v7, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 46
    .line 47
    if-lez v8, :cond_3

    .line 48
    .line 49
    invoke-virtual {p2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_3
    const/4 v9, -0x1

    .line 54
    if-ne v8, v9, :cond_4

    .line 55
    .line 56
    invoke-direct {p0, v7}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->parseMetaDataInfo(Lcom/hiby/dlna/dlnaserver/ContentInfo;)V

    .line 57
    .line 58
    .line 59
    :cond_4
    :goto_4
    const/4 v7, 0x0

    .line 60
    aput-object v7, v5, v6

    .line 61
    .line 62
    add-int/lit8 v6, v6, 0x1

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_5
    sub-int/2addr v0, v2

    .line 66
    add-int/2addr v4, v2

    .line 67
    if-le v0, v1, :cond_1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_6
    return v4
.end method

.method private parseMetaDataInfo(Lcom/hiby/dlna/dlnaserver/ContentInfo;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$200()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    monitor-exit v0

    .line 31
    :goto_0
    const/4 v0, 0x0

    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1

    .line 36
    :cond_0
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$300()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 49
    .line 50
    monitor-enter v0

    .line 51
    :try_start_1
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    monitor-exit v0

    .line 63
    goto :goto_0

    .line 64
    :catchall_1
    move-exception p1

    .line 65
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 66
    throw p1

    .line 67
    :cond_1
    iget-object v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$400()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 80
    .line 81
    monitor-enter v0

    .line 82
    :try_start_2
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    monitor-exit v0

    .line 94
    move v0, p1

    .line 95
    const/4 p1, 0x0

    .line 96
    goto :goto_1

    .line 97
    :catchall_2
    move-exception p1

    .line 98
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 99
    throw p1

    .line 100
    :cond_2
    const/4 p1, 0x0

    .line 101
    goto :goto_0

    .line 102
    :goto_1
    iget v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastAudioCounts:I

    .line 103
    .line 104
    sub-int v2, p1, v2

    .line 105
    .line 106
    iget v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkAudio:I

    .line 107
    .line 108
    if-ge v2, v3, :cond_3

    .line 109
    .line 110
    iget v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastVedioCounts:I

    .line 111
    .line 112
    rsub-int/lit8 v2, v2, 0x0

    .line 113
    .line 114
    iget v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkVedio:I

    .line 115
    .line 116
    if-lt v2, v3, :cond_5

    .line 117
    .line 118
    :cond_3
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 119
    .line 120
    invoke-static {v2, p0, v1, p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;III)V

    .line 121
    .line 122
    .line 123
    iget v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastAudioCounts:I

    .line 124
    .line 125
    sub-int v0, p1, v0

    .line 126
    .line 127
    iget v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkAudio:I

    .line 128
    .line 129
    if-lt v0, v2, :cond_4

    .line 130
    .line 131
    iput p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastAudioCounts:I

    .line 132
    .line 133
    :cond_4
    iget p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastVedioCounts:I

    .line 134
    .line 135
    rsub-int/lit8 p1, p1, 0x0

    .line 136
    .line 137
    iget v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkVedio:I

    .line 138
    .line 139
    if-lt p1, v0, :cond_5

    .line 140
    .line 141
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastVedioCounts:I

    .line 142
    .line 143
    :cond_5
    return-void
.end method


# virtual methods
.method public destroyResources(Z)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 5
    .line 6
    :cond_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_8

    .line 30
    :cond_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 39
    .line 40
    .line 41
    :goto_1
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 42
    .line 43
    monitor-enter v2

    .line 44
    :try_start_1
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :catchall_1
    move-exception p1

    .line 64
    goto :goto_7

    .line 65
    :cond_3
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 74
    .line 75
    .line 76
    :goto_3
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 77
    .line 78
    monitor-enter v1

    .line 79
    :try_start_2
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_5

    .line 90
    .line 91
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    check-cast v3, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    goto :goto_6

    .line 100
    :cond_5
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 101
    if-eqz p1, :cond_6

    .line 102
    .line 103
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_6
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 109
    .line 110
    .line 111
    :goto_5
    return-void

    .line 112
    :goto_6
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 113
    throw p1

    .line 114
    :goto_7
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 115
    throw p1

    .line 116
    :goto_8
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 117
    throw p1
.end method

.method public hitThisDevice(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    :cond_1
    return v1
.end method

.method public refreshContents()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->stopFetchInfo()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->destroyResources(Z)V

    .line 6
    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->bquit:Z

    .line 9
    .line 10
    iget v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkVedio:I

    .line 11
    .line 12
    iget v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkAudio:I

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->startFetchInfo(II)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public startFetchInfo(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkVedio:I

    .line 2
    .line 3
    iput p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkAudio:I

    .line 4
    .line 5
    new-instance p1, Ljava/lang/Thread;

    .line 6
    .line 7
    new-instance p2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->fetchThread:Ljava/lang/Thread;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public stopFetchInfo()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->bquit:Z

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->fetchThread:Ljava/lang/Thread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->join()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->fetchThread:Ljava/lang/Thread;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    const/4 v0, 0x3

    .line 18
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkVedio:I

    .line 19
    .line 20
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nWaterMarkAudio:I

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastVedioCounts:I

    .line 24
    .line 25
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->nLastAudioCounts:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    :goto_2
    return-void
.end method

.method public update(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 2

    .line 25
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    iget v1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    iput v1, v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 26
    iget-object p1, p1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    iput-object p1, v0, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->baseUrlString:Ljava/lang/String;

    return-void
.end method

.method public update(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput-object p1, v0, Lcom/hiby/dlna/dlnaserver/RenderStatus;->urlString:Ljava/lang/String;

    .line 3
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v0, -0x1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_4

    .line 4
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput-object p2, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->stateString:Ljava/lang/String;

    .line 5
    const-string p1, "STOPPED"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput v2, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    goto :goto_0

    .line 7
    :cond_1
    const-string p1, "PLAYING"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 8
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput v1, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    goto :goto_0

    .line 9
    :cond_2
    const-string p1, "PAUSED_PLAYBACK"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 10
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    const/4 p2, 0x2

    iput p2, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    goto :goto_0

    .line 11
    :cond_3
    const-string p1, "NO_MEDIA_PRESENT"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    .line 12
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput v0, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->state:I

    .line 13
    :cond_4
    :goto_0
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    if-eqz p1, :cond_6

    .line 14
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput-object p3, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->statusString:Ljava/lang/String;

    .line 15
    const-string p1, "OK"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 16
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput v2, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->errcode:I

    goto :goto_1

    .line 17
    :cond_5
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iput v0, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->errcode:I

    .line 18
    :cond_6
    :goto_1
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p1

    if-eqz p1, :cond_7

    const-string p1, "NOT_IMPLEMENTED"

    .line 19
    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eq p1, v1, :cond_7

    .line 20
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    invoke-virtual {p4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    .line 21
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iget-object p1, p1, Lcom/hiby/dlna/dlnaserver/RenderStatus;->durationString:Ljava/lang/String;

    const-string p2, ":"

    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    .line 22
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    const-wide/16 p3, 0x0

    iput-wide p3, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    .line 23
    new-instance p3, Ljava/lang/Integer;

    aget-object p4, p1, v2

    invoke-virtual {p4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p4}, Ljava/lang/Integer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    mul-int/lit16 p3, p3, 0xe10

    int-to-long p3, p3

    iput-wide p3, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    .line 24
    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->dmrStatus:Lcom/hiby/dlna/dlnaserver/RenderStatus;

    iget-wide p3, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    new-instance v0, Ljava/lang/Integer;

    aget-object p1, p1, v1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    mul-int/lit8 p1, p1, 0x3c

    int-to-long v0, p1

    add-long/2addr p3, v0

    iput-wide p3, p2, Lcom/hiby/dlna/dlnaserver/RenderStatus;->duration:J

    :cond_7
    return-void
.end method
