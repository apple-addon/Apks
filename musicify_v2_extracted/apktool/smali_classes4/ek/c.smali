.class public interface abstract Lek/c;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract A0()B
.end method

.method public abstract B()I
.end method

.method public abstract I()J
.end method

.method public abstract O(Ldk/e;)I
.end method

.method public abstract U()S
.end method

.method public abstract V()F
.end method

.method public abstract X()D
.end method

.method public abstract a()Lde/f;
.end method

.method public a0(Lbk/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/b<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "deserializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lbk/b;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public abstract d0()Z
.end method

.method public abstract e(Ldk/e;)Lek/a;
.end method

.method public abstract e0()C
.end method

.method public abstract p0()Ljava/lang/String;
.end method

.method public abstract s0(Ldk/e;)Lek/c;
.end method

.method public abstract t0()Z
.end method
