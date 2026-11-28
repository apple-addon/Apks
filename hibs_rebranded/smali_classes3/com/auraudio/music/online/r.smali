.class public Lcom/auraudio/music/online/r;
.super Lcom/auraudio/music/online/q;
.source "SourceFile"


# instance fields
.field protected mId:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/online/q;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public cancel()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public canceleAble()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getData(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getResultCode()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public id()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/r;->mId:I

    .line 2
    .line 3
    return v0
.end method

.method public isComplete()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public setComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/online/q;->mIsComplete:Z

    .line 3
    .line 4
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/r;->mId:I

    .line 2
    .line 3
    return-void
.end method

.method public setResponseData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/q;->mResponseData:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setResultCode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/q;->mResultCode:I

    .line 2
    .line 3
    return-void
.end method
