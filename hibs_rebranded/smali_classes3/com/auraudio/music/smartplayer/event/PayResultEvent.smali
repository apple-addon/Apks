.class public Lcom/auraudio/music/smartplayer/event/PayResultEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mIsSuccess:Z

.field private mMessage:Ljava/lang/String;

.field private mPayChannel:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mMessage:Ljava/lang/String;

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mPayChannel:Ljava/lang/String;

    .line 4
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mIsSuccess:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mPayChannel:Ljava/lang/String;

    .line 7
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mIsSuccess:Z

    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mMessage:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isHiFiVip()Z
    .locals 2

    .line 1
    const-string v0, "HIFI"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mPayChannel:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isMmq()Z
    .locals 2

    .line 1
    const-string v0, "HIBY"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mPayChannel:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isSonyPlus()Z
    .locals 2

    .line 1
    const-string v0, "SONY"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mPayChannel:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public paySuccess()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->mIsSuccess:Z

    .line 2
    .line 3
    return v0
.end method
