.class public interface abstract LU/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static b(LU/d;LO0/i;)LO0/i;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x43c80000    # 400.0f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x5

    .line 6
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    const/4 v5, 0x1

    .line 11
    int-to-long v6, v5

    .line 12
    const/16 v8, 0x20

    .line 13
    .line 14
    shl-long v8, v6, v8

    .line 15
    .line 16
    const-wide v10, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v6, v10

    .line 22
    or-long/2addr v6, v8

    .line 23
    new-instance v8, LO1/j;

    .line 24
    .line 25
    invoke-direct {v8, v6, v7}, LO1/j;-><init>(J)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v1, v8, v5}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {p0, p1, v4, v5, v0}, LU/d;->c(LO0/i;LI/l0;LI/l0;LI/l0;)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method


# virtual methods
.method public abstract a()LO0/i;
.end method

.method public c(LO0/i;LI/l0;LI/l0;LI/l0;)LO0/i;
    .locals 0

    .line 1
    return-object p1
.end method

.method public abstract d()LO0/i;
.end method
