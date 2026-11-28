.class public interface abstract LZ3/n;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract a(LZ3/p;)V
.end method

.method public abstract b(LZ3/o;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract c(LZ3/o;LZ3/E;)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public d()LZ3/n;
    .locals 0

    .line 1
    return-object p0
.end method

.method public e()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ3/J;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 4
    .line 5
    return-object p0
.end method

.method public abstract release()V
.end method

.method public abstract seek(JJ)V
.end method
