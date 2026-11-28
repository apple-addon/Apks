.class public interface abstract LR3/L;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/L$a;
    }
.end annotation


# virtual methods
.method public a()LR3/L;
    .locals 0

    .line 1
    return-object p0
.end method

.method public b(I)LR3/L;
    .locals 1

    .line 1
    invoke-interface {p0}, LR3/L;->cloneAndClear()LR3/L$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, p1}, LR3/L$a;->cloneAndInsert(II)LR3/L$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public abstract cloneAndClear()LR3/L$a;
.end method

.method public abstract cloneAndInsert(II)LR3/L$a;
.end method

.method public abstract cloneAndRemove(II)LR3/L$a;
.end method

.method public abstract getFirstIndex()I
.end method

.method public abstract getLastIndex()I
.end method

.method public abstract getLength()I
.end method

.method public abstract getNextIndex(I)I
.end method

.method public abstract getPreviousIndex(I)I
.end method
