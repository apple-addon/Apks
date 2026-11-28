.class public Lcom/auraudio/music/helpers/HLSTransferFileHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static mInstance:Lcom/auraudio/music/helpers/HLSTransferFileHelper;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field mHLSendFilePath:Ljava/lang/String;

.field mList_PlayedAudioPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mOnSmartLinkEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

.field mUuid:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mList_PlayedAudioPath:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/HLSTransferFileHelper;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/HLSTransferFileHelper;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mInstance:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mInstance:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mInstance:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mInstance:Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 27
    .line 28
    return-object v0
.end method

.method private savePlayedAudioPath(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mList_PlayedAudioPath:Ljava/util/List;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-interface {v0, v1, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mList_PlayedAudioPath:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/16 v0, 0xa

    .line 31
    .line 32
    if-le p1, v0, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mList_PlayedAudioPath:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method


# virtual methods
.method public registerSmartLinkEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mOnSmartLinkEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;-><init>(Lcom/auraudio/music/helpers/HLSTransferFileHelper;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mOnSmartLinkEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mOnSmartLinkEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->setSmartLinkEventListener(Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setmActivity(Landroid/app/Activity;)Lcom/auraudio/music/helpers/HLSTransferFileHelper;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public unregisterSmartLinkEventListener()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->removeSmartLinkEventListener()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    return-void
.end method
