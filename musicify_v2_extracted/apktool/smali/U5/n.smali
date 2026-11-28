.class public interface abstract LU5/n;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract a(ILjava/lang/String;)LU5/m;
.end method

.method public b(LU5/r;)LU5/m;
    .locals 1

    .line 1
    iget-object v0, p1, LU5/r;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget p1, p1, LU5/r;->b:I

    .line 4
    .line 5
    invoke-interface {p0, p1, v0}, LU5/n;->a(ILjava/lang/String;)LU5/m;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public abstract c(LU5/m;)V
.end method

.method public abstract d()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract e(Ljava/lang/String;)V
.end method
