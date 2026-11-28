.class public interface abstract Lo5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# virtual methods
.method public abstract A(I[B)V
.end method

.method public abstract B(I)V
.end method

.method public abstract H0()Z
.end method

.method public abstract J(ILjava/lang/String;)V
.end method

.method public abstract N(I)Z
.end method

.method public abstract R()I
.end method

.method public abstract f(ID)V
.end method

.method public abstract i0(I)[B
.end method

.method public abstract n0(I)J
.end method

.method public p0()Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Lo5/c;->n0(I)J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long p0, v1, v3

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    return v0
.end method

.method public abstract reset()V
.end method

.method public abstract s0(I)Ljava/lang/String;
.end method

.method public abstract y(IJ)V
.end method

.method public abstract y0(I)Ljava/lang/String;
.end method
