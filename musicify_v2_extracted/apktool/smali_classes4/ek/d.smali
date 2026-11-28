.class public interface abstract Lek/d;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract D0(Ljava/lang/String;)V
.end method

.method public abstract G(Ldk/e;I)V
.end method

.method public abstract H(Ldk/e;)Lek/d;
.end method

.method public P(Lbk/j;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/j<",
            "-TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0, p2}, Lbk/j;->serialize(Lek/d;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public abstract T(J)V
.end method

.method public abstract a()Lde/f;
.end method

.method public abstract b0()V
.end method

.method public abstract e(Ldk/e;)Lek/b;
.end method

.method public abstract f0(S)V
.end method

.method public abstract h0(Z)V
.end method

.method public abstract k0(F)V
.end method

.method public abstract l0(C)V
.end method

.method public m0()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract r(D)V
.end method

.method public t(Ldk/e;)Lek/b;
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public abstract w(B)V
.end method

.method public x(Lbk/j;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/j<",
            "-TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ldk/e;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0, p1, p2}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    if-nez p2, :cond_1

    .line 21
    .line 22
    invoke-interface {p0}, Lek/d;->b0()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-interface {p0}, Lek/d;->m0()V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, p1, p2}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public abstract x0(I)V
.end method
