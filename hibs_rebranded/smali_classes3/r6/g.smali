.class public Lr6/g;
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
    mul-double v6, p3, v4

    .line 19
    .line 20
    div-double/2addr v2, v6

    .line 21
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 26
    .line 27
    sub-double v6, v8, v6

    .line 28
    .line 29
    div-double/2addr v6, v4

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v10

    .line 34
    sub-double v10, v8, v10

    .line 35
    .line 36
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v12

    .line 40
    sub-double v12, v8, v12

    .line 41
    .line 42
    div-double/2addr v12, v4

    .line 43
    add-double v4, v2, v8

    .line 44
    .line 45
    const-wide/high16 v14, -0x4000000000000000L    # -2.0

    .line 46
    .line 47
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    mul-double v0, v0, v14

    .line 52
    .line 53
    sub-double v2, v8, v2

    .line 54
    .line 55
    div-double/2addr v6, v4

    .line 56
    div-double/2addr v10, v4

    .line 57
    div-double/2addr v12, v4

    .line 58
    div-double/2addr v0, v4

    .line 59
    div-double/2addr v2, v4

    .line 60
    new-instance v4, Lq6/b;

    .line 61
    .line 62
    invoke-direct {v4}, Lq6/b;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v6, v7}, Lq6/b;->j(D)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v10, v11}, Lq6/b;->k(D)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v12, v13}, Lq6/b;->l(D)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v8, v9}, Lq6/b;->g(D)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v0, v1}, Lq6/b;->h(D)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v2, v3}, Lq6/b;->i(D)V

    .line 81
    .line 82
    .line 83
    return-object v4
.end method
