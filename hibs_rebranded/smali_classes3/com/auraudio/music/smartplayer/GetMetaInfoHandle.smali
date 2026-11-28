.class public Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;
    }
.end annotation


# static fields
.field public static final ERR_CANCELLED:I = -0x1

.field public static final ERR_IO:I = -0x2


# instance fields
.field public mCb:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

.field public mExtra:Ljava/lang/String;

.field public mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

.field public mUri:Ljava/lang/String;

.field public task:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mCb:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

    .line 4
    sget-object p1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_PENDING:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    .line 7
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mExtra:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mCb:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

    .line 9
    sget-object p1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_PENDING:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    return-void
.end method


# virtual methods
.method public cancel()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->task:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public getCallback()Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mCb:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

    .line 2
    .line 3
    return-object v0
.end method

.method public getState()Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    .line 2
    .line 3
    return-object v0
.end method
