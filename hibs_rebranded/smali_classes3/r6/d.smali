.class public Lr6/d;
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
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    const/4 v5, 0x1

    .line 20
    const/4 v6, 0x2

    .line 21
    if-ge v4, v6, :cond_0

    .line 22
    .line 23
    mul-int/lit8 v6, v4, 0x2

    .line 24
    .line 25
    add-int/2addr v6, v5

    .line 26
    int-to-double v5, v6

    .line 27
    const-wide v7, 0x400921fb54442d18L    # Math.PI

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    mul-double v5, v5, v7

    .line 33
    .line 34
    const/4 v7, 0x4

    .line 35
    int-to-double v7, v7

    .line 36
    div-double/2addr v5, v7

    .line 37
    const-wide v7, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    add-double/2addr v5, v7

    .line 43
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 44
    .line 45
    .line 46
    move-result-wide v7

    .line 47
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 48
    .line 49
    .line 50
    move-result-wide v5

    .line 51
    new-instance v9, Lq6/c;

    .line 52
    .line 53
    invoke-direct {v9, v7, v8, v5, v6}, Lq6/c;-><init>(DD)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    add-int/lit8 v4, v4, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 63
    .line 64
    div-double/2addr v0, v6

    .line 65
    invoke-static {v0, v1}, Ljava/lang/Math;->tan(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 70
    .line 71
    div-double v0, v8, v0

    .line 72
    .line 73
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lq6/c;

    .line 78
    .line 79
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Lq6/c;

    .line 84
    .line 85
    iget-wide v2, v3, Lq6/c;->a:D

    .line 86
    .line 87
    const-wide/high16 v4, -0x4000000000000000L    # -2.0

    .line 88
    .line 89
    mul-double v10, v2, v4

    .line 90
    .line 91
    mul-double v10, v10, v0

    .line 92
    .line 93
    add-double/2addr v10, v6

    .line 94
    mul-double v10, v10, v0

    .line 95
    .line 96
    add-double/2addr v10, v8

    .line 97
    mul-double v12, v0, v0

    .line 98
    .line 99
    add-double/2addr v10, v12

    .line 100
    sub-double v14, v12, v8

    .line 101
    .line 102
    mul-double v14, v14, v6

    .line 103
    .line 104
    mul-double v2, v2, v4

    .line 105
    .line 106
    mul-double v2, v2, v0

    .line 107
    .line 108
    add-double/2addr v2, v6

    .line 109
    mul-double v0, v0, v2

    .line 110
    .line 111
    sub-double v0, v8, v0

    .line 112
    .line 113
    add-double/2addr v0, v12

    .line 114
    div-double v2, v8, v10

    .line 115
    .line 116
    div-double/2addr v6, v10

    .line 117
    div-double/2addr v14, v10

    .line 118
    div-double/2addr v0, v10

    .line 119
    new-instance v4, Lq6/b;

    .line 120
    .line 121
    invoke-direct {v4}, Lq6/b;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4, v2, v3}, Lq6/b;->j(D)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v4, v6, v7}, Lq6/b;->k(D)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v4, v2, v3}, Lq6/b;->l(D)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v8, v9}, Lq6/b;->g(D)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4, v14, v15}, Lq6/b;->h(D)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4, v0, v1}, Lq6/b;->i(D)V

    .line 140
    .line 141
    .line 142
    return-object v4
.end method
