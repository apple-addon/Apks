.class public LU3/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU3/q;


# instance fields
.field public final a:LU3/q;


# direct methods
.method public constructor <init>(LU3/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU3/s;->a:LU3/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(IJ)Z
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LU3/q;->a(IJ)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b(JJJLjava/util/List;[LS3/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJ",
            "Ljava/util/List<",
            "+",
            "LS3/d;",
            ">;[",
            "LS3/e;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p8}, LU3/q;->b(JJJLjava/util/List;[LS3/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(IJ)Z
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LU3/q;->c(IJ)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d(JLS3/b;Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LS3/b;",
            "Ljava/util/List<",
            "+",
            "LS3/d;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LU3/q;->d(JLS3/b;Ljava/util/List;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final disable()V
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->disable()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU3/q;->e(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final enable()V
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->enable()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, LU3/s;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, LU3/s;

    .line 12
    .line 13
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 14
    .line 15
    iget-object p1, p1, LU3/s;->a:LU3/q;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final evaluateQueueSize(JLjava/util/List;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "LS3/d;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LU3/q;->evaluateQueueSize(JLjava/util/List;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f()V
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getFormat(I)Lz3/r;
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU3/u;->getFormat(I)Lz3/r;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getIndexInTrackGroup(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU3/u;->getIndexInTrackGroup(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSelectedFormat()Lz3/r;
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->getSelectedFormat()Lz3/r;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSelectedIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->getSelectedIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSelectedIndexInTrackGroup()I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSelectionData()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->getSelectionData()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSelectionReason()I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->getSelectionReason()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getTrackGroup()Lz3/N;
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/u;->getTrackGroup()Lz3/N;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final indexOf(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU3/u;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final length()I
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/u;->length()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onDiscontinuity()V
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0}, LU3/q;->onDiscontinuity()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaybackSpeed(F)V
    .locals 0

    .line 1
    iget-object p0, p0, LU3/s;->a:LU3/q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU3/q;->onPlaybackSpeed(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
