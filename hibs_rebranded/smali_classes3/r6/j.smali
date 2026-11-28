.class public Lr6/j;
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
    .locals 6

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
    move-result-wide p3

    .line 23
    const-wide/high16 v0, -0x4000000000000000L    # -2.0

    .line 24
    .line 25
    mul-double p3, p3, v0

    .line 26
    .line 27
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 28
    .line 29
    add-double v4, p5, v2

    .line 30
    .line 31
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide p1

    .line 35
    mul-double p1, p1, v0

    .line 36
    .line 37
    sub-double p5, v2, p5

    .line 38
    .line 39
    new-instance p7, Lq6/b;

    .line 40
    .line 41
    invoke-direct {p7}, Lq6/b;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p7, v2, v3}, Lq6/b;->j(D)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p7, p3, p4}, Lq6/b;->k(D)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p7, v2, v3}, Lq6/b;->l(D)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p7, v4, v5}, Lq6/b;->g(D)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p7, p1, p2}, Lq6/b;->h(D)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p7, p5, p6}, Lq6/b;->i(D)V

    .line 60
    .line 61
    .line 62
    return-object p7
.end method
