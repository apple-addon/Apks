.class public abstract Lcom/auraudio/music/online/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected mIsComplete:Z

.field protected mResponseData:Ljava/lang/Object;

.field protected mResultCode:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract cancel()Z
.end method

.method public abstract canceleAble()Z
.end method

.method public abstract getData(Ljava/lang/String;)Ljava/lang/Object;
.end method

.method public getResponseData()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/q;->mResponseData:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResultCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/q;->mResultCode:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract id()I
.end method

.method public abstract isComplete()Z
.end method

.method public abstract isInvalidate()Z
.end method
