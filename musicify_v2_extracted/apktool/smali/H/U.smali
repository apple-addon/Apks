.class public interface abstract LH/U;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract a()LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI/C0<",
            "LH/m0;",
            ">;"
        }
    .end annotation
.end method

.method public b(LO0/i;LH/N0;LH/P0;)LO0/i;
    .locals 2

    .line 1
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    new-instance v1, LH/T;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2, p3}, LH/T;-><init>(LH/U;LH/N0;LH/P0;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
