.class public Lcom/auraudio/music/smartplayer/event/DeleteEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static isBatchMode:Z = false


# instance fields
.field public data:Z

.field public mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

.field public mCount:I

.field public mIsSuccess:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->data:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 8
    .line 9
    iput p2, p0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mCount:I

    .line 10
    .line 11
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    .line 12
    .line 13
    return-void
.end method

.method public static setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->isBatchMode:Z

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;-><init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method public static setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZZ)V
    .locals 1

    .line 3
    sget-boolean v0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->isBatchMode:Z

    if-eqz v0, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;

    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;-><init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 5
    iput-boolean p3, v0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->data:Z

    .line 6
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p0

    invoke-virtual {p0, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method public static startBatchMode()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->isBatchMode:Z

    .line 3
    .line 4
    return-void
.end method

.method public static stopBatchMode()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->isBatchMode:Z

    .line 3
    .line 4
    return-void
.end method
