.class public final LS0/r;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LO0/i;LZ0/c;LO0/c;Lm1/k;FLV0/z;I)LO0/i;
    .locals 6

    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p2, LO0/c$a;->e:LO0/e;

    .line 6
    .line 7
    :cond_0
    move-object v2, p2

    .line 8
    and-int/lit8 p2, p6, 0x8

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    sget-object p3, Lm1/k$a;->e:Lm1/k$a$f;

    .line 13
    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p2, p6, 0x10

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    const/high16 p4, 0x3f800000    # 1.0f

    .line 20
    .line 21
    :cond_2
    move v4, p4

    .line 22
    and-int/lit8 p2, p6, 0x20

    .line 23
    .line 24
    if-eqz p2, :cond_3

    .line 25
    .line 26
    const/4 p5, 0x0

    .line 27
    :cond_3
    move-object v5, p5

    .line 28
    new-instance v0, LS0/q;

    .line 29
    .line 30
    move-object v1, p1

    .line 31
    invoke-direct/range {v0 .. v5}, LS0/q;-><init>(LZ0/c;LO0/c;Lm1/k;FLV0/z;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method
