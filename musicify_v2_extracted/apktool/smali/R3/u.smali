.class public interface abstract LR3/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/K;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/u$a;
    }
.end annotation


# virtual methods
.method public abstract d(LR3/u$a;J)V
.end method

.method public abstract discardBuffer(JZ)V
.end method

.method public abstract g([LU3/q;[Z[LR3/J;[ZJ)J
.end method

.method public abstract getTrackGroups()LR3/T;
.end method

.method public h()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract i(JLI3/A0;)J
.end method

.method public abstract maybeThrowPrepareError()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract readDiscontinuity()J
.end method

.method public abstract seekToUs(J)J
.end method
