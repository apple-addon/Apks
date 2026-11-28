.class public Lr6/e;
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
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    const-wide/high16 p3, 0x3ff0000000000000L    # 1.0

    .line 24
    .line 25
    add-double v2, p1, p3

    .line 26
    .line 27
    div-double v0, v2, v0

    .line 28
    .line 29
    neg-double v2, v2

    .line 30
    add-double v4, p5, p3

    .line 31
    .line 32
    const-wide/high16 v6, -0x4000000000000000L    # -2.0

    .line 33
    .line 34
    mul-double p1, p1, v6

    .line 35
    .line 36
    sub-double p5, p3, p5

    .line 37
    .line 38
    div-double/2addr v0, v4

    .line 39
    div-double/2addr v2, v4

    .line 40
    div-double/2addr p1, v4

    .line 41
    div-double/2addr p5, v4

    .line 42
    new-instance p7, Lq6/b;

    .line 43
    .line 44
    invoke-direct {p7}, Lq6/b;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p7, v0, v1}, Lq6/b;->j(D)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p7, v2, v3}, Lq6/b;->k(D)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p7, v0, v1}, Lq6/b;->l(D)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p7, p3, p4}, Lq6/b;->g(D)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p7, p1, p2}, Lq6/b;->h(D)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p7, p5, p6}, Lq6/b;->i(D)V

    .line 63
    .line 64
    .line 65
    return-object p7
.end method
