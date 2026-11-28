.class public interface abstract Lz0/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/t0;
.implements Lz0/D1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lz0/t0<",
        "Ljava/lang/Long;",
        ">;",
        "Lz0/D1<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# virtual methods
.method public getValue()Ljava/lang/Long;
    .locals 2

    .line 2
    invoke-interface {p0}, Lz0/s0;->m()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getValue()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0}, Lz0/s0;->getValue()Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public i(J)V
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2}, Lz0/s0;->r(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract m()J
.end method

.method public abstract r(J)V
.end method

.method public bridge synthetic setValue(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-interface {p0, v0, v1}, Lz0/s0;->i(J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
