.class public Lcom/auraudio/music/smartplayer/utils/NumberComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
        ">;"
    }
.end annotation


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
.method public compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 2

    .line 2
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 3
    iget v1, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 4
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 5
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    if-ne v0, v1, :cond_0

    sub-int/2addr p1, p2

    return p1

    :cond_0
    sub-int/2addr v0, v1

    return v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/NumberComparator;->compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p1

    return p1
.end method
