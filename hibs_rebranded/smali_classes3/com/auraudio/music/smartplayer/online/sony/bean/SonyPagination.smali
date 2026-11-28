.class public Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private count:I

.field private current:I

.field private notQueryCount:Z

.field private pageCount:I

.field private pages:I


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
.method public getCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->count:I

    .line 2
    .line 3
    return v0
.end method

.method public getCurrent()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->current:I

    .line 2
    .line 3
    return v0
.end method

.method public getPageCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->pageCount:I

    .line 2
    .line 3
    return v0
.end method

.method public getPages()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->pages:I

    .line 2
    .line 3
    return v0
.end method

.method public isNotQueryCount()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->notQueryCount:Z

    .line 2
    .line 3
    return v0
.end method

.method public setCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->count:I

    .line 2
    .line 3
    return-void
.end method

.method public setCurrent(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->current:I

    .line 2
    .line 3
    return-void
.end method

.method public setNotQueryCount(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->notQueryCount:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPageCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->pageCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setPages(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->pages:I

    .line 2
    .line 3
    return-void
.end method
