.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BatchedCallback"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T2:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback<",
        "TT2;>;"
    }
.end annotation


# static fields
.field static final TYPE_ADD:I = 0x1

.field static final TYPE_CHANGE:I = 0x3

.field static final TYPE_MOVE:I = 0x4

.field static final TYPE_NONE:I = 0x0

.field static final TYPE_REMOVE:I = 0x2


# instance fields
.field mLastEventCount:I

.field mLastEventPosition:I

.field mLastEventType:I

.field private final mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback<",
            "TT2;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback<",
            "TT2;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 9
    .line 10
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT2;TT2;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT2;TT2;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT2;TT2;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public dispatchLastEvent()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 17
    .line 18
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 19
    .line 20
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->onChanged(II)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 27
    .line 28
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 29
    .line 30
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->onRemoved(II)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 37
    .line 38
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 39
    .line 40
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->onInserted(II)V

    .line 43
    .line 44
    .line 45
    :goto_0
    const/4 v0, 0x0

    .line 46
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 47
    .line 48
    return-void
.end method

.method public onChanged(II)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 7
    .line 8
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 9
    .line 10
    add-int v3, v0, v2

    .line 11
    .line 12
    if-gt p1, v3, :cond_0

    .line 13
    .line 14
    add-int v3, p1, p2

    .line 15
    .line 16
    if-lt v3, v0, :cond_0

    .line 17
    .line 18
    add-int/2addr v2, v0

    .line 19
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 24
    .line 25
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 30
    .line 31
    sub-int/2addr p1, p2

    .line 32
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->dispatchLastEvent()V

    .line 36
    .line 37
    .line 38
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 39
    .line 40
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 41
    .line 42
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 43
    .line 44
    return-void
.end method

.method public onInserted(II)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 7
    .line 8
    if-lt p1, v0, :cond_0

    .line 9
    .line 10
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 11
    .line 12
    add-int v3, v0, v2

    .line 13
    .line 14
    if-gt p1, v3, :cond_0

    .line 15
    .line 16
    add-int/2addr v2, p2

    .line 17
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 18
    .line 19
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->dispatchLastEvent()V

    .line 27
    .line 28
    .line 29
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 30
    .line 31
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 32
    .line 33
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 34
    .line 35
    return-void
.end method

.method public onMoved(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->dispatchLastEvent()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mWrappedCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;->onMoved(II)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onRemoved(II)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 11
    .line 12
    add-int/2addr p1, p2

    .line 13
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->dispatchLastEvent()V

    .line 17
    .line 18
    .line 19
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventPosition:I

    .line 20
    .line 21
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventCount:I

    .line 22
    .line 23
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$BatchedCallback;->mLastEventType:I

    .line 24
    .line 25
    return-void
.end method
