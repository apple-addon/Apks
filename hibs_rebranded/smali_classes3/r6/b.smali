.class public Lr6/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr6/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(DDDI)Lq6/b;
    .locals 8

    .line 1
    const-wide p5, 0x401921fb54442d18L    # 6.283185307179586

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-double p1, p1, p5

    .line 7
    .line 8
    int-to-double p5, p7

    .line 9
    div-double/2addr p1, p5

    .line 10
    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide p5

    .line 14
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 15
    .line 16
    mul-double p3, p3, v0

    .line 17
    .line 18
    div-double/2addr p5, p3

    .line 19
    neg-double p3, p5

    .line 20
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 21
    .line 22
    add-double v2, p5, v0

    .line 23
    .line 24
    const-wide/high16 v4, -0x4000000000000000L    # -2.0

    .line 25
    .line 26
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 27
    .line 28
    .line 29
    move-result-wide p1

    .line 30
    mul-double p1, p1, v4

    .line 31
    .line 32
    sub-double v4, v0, p5

    .line 33
    .line 34
    div-double/2addr p5, v2

    .line 35
    const-wide/16 v6, 0x0

    .line 36
    .line 37
    div-double/2addr v6, v2

    .line 38
    div-double/2addr p3, v2

    .line 39
    div-double/2addr p1, v2

    .line 40
    div-double/2addr v4, v2

    .line 41
    new-instance p7, Lq6/b;

    .line 42
    .line 43
    invoke-direct {p7}, Lq6/b;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p7, p5, p6}, Lq6/b;->j(D)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p7, v6, v7}, Lq6/b;->k(D)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p7, p3, p4}, Lq6/b;->l(D)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p7, v0, v1}, Lq6/b;->g(D)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p7, p1, p2}, Lq6/b;->h(D)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p7, v4, v5}, Lq6/b;->i(D)V

    .line 62
    .line 63
    .line 64
    return-object p7
.end method
