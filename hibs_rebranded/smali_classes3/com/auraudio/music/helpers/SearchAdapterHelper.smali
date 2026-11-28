.class public Lcom/auraudio/music/helpers/SearchAdapterHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final STATE_ITEM_LOCAL:I = 0x6

.field public static final STATE_ITEM_ONLINE:I = 0x7

.field public static final STATE_LOAD_MORE:I = 0x5

.field public static final STATE_TITLE:I = 0x4


# instance fields
.field private mLocalResultItemCount:I

.field private mOnlineResultItemCount:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/helpers/SearchAdapterHelper;->mLocalResultItemCount:I

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/helpers/SearchAdapterHelper;->mOnlineResultItemCount:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public checkItemPositionIsLocal(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->getOnlineTitleItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public getOnlineLoadMoreItemPosition()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->getOnlineTitleItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/helpers/SearchAdapterHelper;->mOnlineResultItemCount:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    return v0
.end method

.method public getOnlineTitleItemPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/SearchAdapterHelper;->mLocalResultItemCount:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    return v0
.end method

.method public positionToItemPosition(I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToLocalItemPosition(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToOnlineItemPosition(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public positionToLocalItemPosition(I)I
    .locals 0

    add-int/lit8 p1, p1, -0x1

    return p1
.end method

.method public positionToOnlineItemPosition(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->getOnlineTitleItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    sub-int/2addr p1, v0

    .line 8
    return p1
.end method

.method public setLocalResultItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/helpers/SearchAdapterHelper;->mLocalResultItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnlineResultItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/helpers/SearchAdapterHelper;->mOnlineResultItemCount:I

    .line 2
    .line 3
    return-void
.end method
