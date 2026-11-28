.class public Lr6/k;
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
    .locals 16

    .line 1
    const-wide v0, 0x401921fb54442d18L    # 6.283185307179586

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-double v0, v0, p1

    .line 7
    .line 8
    move/from16 v2, p7

    .line 9
    .line 10
    int-to-double v2, v2

    .line 11
    div-double/2addr v0, v2

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 17
    .line 18
    mul-double v4, v4, p3

    .line 19
    .line 20
    div-double/2addr v2, v4

    .line 21
    const-wide/high16 v4, 0x4044000000000000L    # 40.0

    .line 22
    .line 23
    div-double v4, p5, v4

    .line 24
    .line 25
    const-wide/high16 v6, 0x4024000000000000L    # 10.0

    .line 26
    .line 27
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    mul-double v6, v2, v4

    .line 32
    .line 33
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 34
    .line 35
    add-double v10, v6, v8

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide v12

    .line 41
    const-wide/high16 v14, -0x4000000000000000L    # -2.0

    .line 42
    .line 43
    mul-double v12, v12, v14

    .line 44
    .line 45
    sub-double v6, v8, v6

    .line 46
    .line 47
    div-double/2addr v2, v4

    .line 48
    add-double v4, v2, v8

    .line 49
    .line 50
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    mul-double v0, v0, v14

    .line 55
    .line 56
    sub-double/2addr v8, v2

    .line 57
    new-instance v2, Lq6/b;

    .line 58
    .line 59
    invoke-direct {v2}, Lq6/b;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v10, v11}, Lq6/b;->j(D)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v12, v13}, Lq6/b;->k(D)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v6, v7}, Lq6/b;->l(D)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v4, v5}, Lq6/b;->g(D)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v0, v1}, Lq6/b;->h(D)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v8, v9}, Lq6/b;->i(D)V

    .line 78
    .line 79
    .line 80
    return-object v2
.end method
