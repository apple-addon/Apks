.class public interface abstract LZ3/M;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ3/M$a;
    }
.end annotation


# virtual methods
.method public a(Lz3/m;IZ)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1, p2, p3}, LZ3/M;->c(Lz3/m;IZ)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public b(ILC3/K;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, p2, p1, v0}, LZ3/M;->d(LC3/K;II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public abstract c(Lz3/m;IZ)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract d(LC3/K;II)V
.end method

.method public abstract e(JIIILZ3/M$a;)V
.end method

.method public abstract f(Lz3/r;)V
.end method

.method public g(J)V
    .locals 0

    .line 1
    return-void
.end method
