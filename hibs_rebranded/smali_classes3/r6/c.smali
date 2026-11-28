.class public Lr6/c;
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
    const/4 v2, 0x2

    .line 13
    int-to-double v2, v2

    .line 14
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 15
    .line 16
    mul-double v6, v2, v4

    .line 17
    .line 18
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 19
    .line 20
    add-double/2addr v6, v8

    .line 21
    const-wide v10, 0x400921fb54442d18L    # Math.PI

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    mul-double v6, v6, v10

    .line 27
    .line 28
    const-wide/high16 v12, 0x4010000000000000L    # 4.0

    .line 29
    .line 30
    mul-double v2, v2, v12

    .line 31
    .line 32
    div-double/2addr v6, v2

    .line 33
    add-double/2addr v6, v10

    .line 34
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    neg-double v2, v2

    .line 39
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 40
    .line 41
    .line 42
    div-double/2addr v0, v4

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Math;->tan(D)D

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    div-double v0, v8, v0

    .line 48
    .line 49
    mul-double v6, v0, v0

    .line 50
    .line 51
    mul-double v2, v2, v4

    .line 52
    .line 53
    mul-double v2, v2, v0

    .line 54
    .line 55
    add-double v0, v2, v8

    .line 56
    .line 57
    add-double/2addr v0, v6

    .line 58
    div-double v10, v6, v0

    .line 59
    .line 60
    const-wide/high16 v12, -0x4000000000000000L    # -2.0

    .line 61
    .line 62
    mul-double v12, v12, v10

    .line 63
    .line 64
    sub-double v14, v6, v8

    .line 65
    .line 66
    mul-double v14, v14, v4

    .line 67
    .line 68
    div-double/2addr v14, v0

    .line 69
    sub-double v2, v8, v2

    .line 70
    .line 71
    add-double/2addr v2, v6

    .line 72
    div-double/2addr v2, v0

    .line 73
    new-instance v0, Lq6/b;

    .line 74
    .line 75
    invoke-direct {v0}, Lq6/b;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v10, v11}, Lq6/b;->j(D)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v12, v13}, Lq6/b;->k(D)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v10, v11}, Lq6/b;->l(D)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v8, v9}, Lq6/b;->g(D)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v14, v15}, Lq6/b;->h(D)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2, v3}, Lq6/b;->i(D)V

    .line 94
    .line 95
    .line 96
    return-object v0
.end method
