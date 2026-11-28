.class public final Lcom/apple/android/music/playback/queue/QueueSectionWindow;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Externalizable;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0007J\u0016\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\rJ\u0008\u0010\u001d\u001a\u00020\rH\u0002J\u0008\u0010\u001e\u001a\u00020\u0011H\u0002J\u0008\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\r2\u0008\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\r2\u0008\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0008\u001a\u00020\u0003@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0008\u001a\u00020\u0003@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\n\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/QueueSectionWindow;",
        "Ljava/io/Externalizable;",
        "startIndex",
        "",
        "endIndex",
        "<init>",
        "(II)V",
        "()V",
        "value",
        "getEndIndex",
        "()I",
        "getStartIndex",
        "onItemsAdded",
        "",
        "insertionIndex",
        "numItems",
        "onItemIndexRemoved",
        "",
        "removedIndex",
        "onPlayingIndexChanged",
        "prevIndex",
        "newIndex",
        "onItemMoved",
        "sourceItemIndex",
        "targetItemIndex",
        "isEmpty",
        "contains",
        "idx",
        "reset",
        "resetIfInvalid",
        "isValid",
        "toString",
        "",
        "writeExternal",
        "out",
        "Ljava/io/ObjectOutput;",
        "readExternal",
        "in",
        "Ljava/io/ObjectInput;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private endIndex:I

.field private startIndex:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, -0x1

    .line 4
    invoke-direct {p0, v0, v0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p2, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 3
    iput p1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    return-void
.end method

.method private final isValid()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 8
    .line 9
    if-ne v3, v2, :cond_1

    .line 10
    .line 11
    :cond_0
    if-eq v0, v2, :cond_2

    .line 12
    .line 13
    iget v3, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 14
    .line 15
    if-ne v3, v2, :cond_2

    .line 16
    .line 17
    :cond_1
    return v1

    .line 18
    :cond_2
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 19
    .line 20
    if-ge p0, v0, :cond_3

    .line 21
    .line 22
    return v1

    .line 23
    :cond_3
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method private final resetIfInvalid()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->reset()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public final contains(I)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 10
    .line 11
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 12
    .line 13
    if-gt p1, p0, :cond_1

    .line 14
    .line 15
    if-gt v0, p1, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    return v1
.end method

.method public final getEndIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public final getStartIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public final isEmpty()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 7
    .line 8
    if-ne p0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final onItemIndexRemoved(I)Z
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->contains(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 8
    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    iput v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->resetIfInvalid()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x1

    .line 20
    if-ge p1, v1, :cond_1

    .line 21
    .line 22
    move p1, v3

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move p1, v2

    .line 25
    :goto_0
    if-eqz p1, :cond_2

    .line 26
    .line 27
    add-int/lit8 v1, v1, -0x1

    .line 28
    .line 29
    iput v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 30
    .line 31
    iget v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 32
    .line 33
    add-int/lit8 v1, v1, -0x1

    .line 34
    .line 35
    iput v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->resetIfInvalid()V

    .line 38
    .line 39
    .line 40
    :cond_2
    if-nez v0, :cond_4

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    return v2

    .line 46
    :cond_4
    :goto_1
    return v3
.end method

.method public final onItemMoved(II)Z
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->contains(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->contains(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemIndexRemoved(I)Z

    .line 15
    .line 16
    .line 17
    return v2

    .line 18
    :cond_0
    if-nez v0, :cond_1

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p2, v2}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->onItemsAdded(II)V

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final onItemsAdded(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 8
    .line 9
    add-int/2addr p1, p2

    .line 10
    add-int/lit8 p1, p1, -0x1

    .line 11
    .line 12
    iput p1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 16
    .line 17
    add-int/2addr p1, p2

    .line 18
    iput p1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 19
    .line 20
    return-void
.end method

.method public final onPlayingIndexChanged(II)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x1

    .line 8
    .line 9
    if-eq p1, v1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    add-int/2addr p2, v1

    .line 15
    iput p2, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    if-ne p1, p2, :cond_1

    .line 20
    .line 21
    iput p1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 22
    .line 23
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->resetIfInvalid()V

    .line 24
    .line 25
    .line 26
    return v1
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iput v1, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    :cond_1
    iput v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 19
    .line 20
    return-void
.end method

.method public final reset()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 12
    .line 13
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 4
    .line 5
    const-string v1, "["

    .line 6
    .line 7
    const-string v2, ", "

    .line 8
    .line 9
    const-string v3, "]"

    .line 10
    .line 11
    invoke-static {v1, v0, v2, p0, v3}, LB3/b;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->startIndex:I

    .line 4
    .line 5
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget p0, p0, Lcom/apple/android/music/playback/queue/QueueSectionWindow;->endIndex:I

    .line 11
    .line 12
    invoke-interface {p1, p0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method
