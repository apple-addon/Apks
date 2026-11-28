.class public interface abstract LU3/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU3/u;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU3/q$a;
    }
.end annotation


# virtual methods
.method public abstract a(IJ)Z
.end method

.method public abstract b(JJJLjava/util/List;[LS3/e;)V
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
.end method

.method public abstract c(IJ)Z
.end method

.method public d(JLS3/b;Ljava/util/List;)Z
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
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract disable()V
.end method

.method public e(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract enable()V
.end method

.method public abstract evaluateQueueSize(JLjava/util/List;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "LS3/d;",
            ">;)I"
        }
    .end annotation
.end method

.method public f()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract getSelectedFormat()Lz3/r;
.end method

.method public abstract getSelectedIndex()I
.end method

.method public abstract getSelectedIndexInTrackGroup()I
.end method

.method public abstract getSelectionData()Ljava/lang/Object;
.end method

.method public abstract getSelectionReason()I
.end method

.method public onDiscontinuity()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onPlaybackSpeed(F)V
.end method
