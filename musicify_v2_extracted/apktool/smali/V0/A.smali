.class public final LV0/A;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lni/b;
.end annotation


# direct methods
.method public static a()[F
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    new-array v0, v0, [F

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public static final b(F[F)V
    .locals 13

    .line 1
    array-length v0, p1

    .line 2
    const/16 v1, 0x14

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    aput v1, p1, v0

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    aput v3, p1, v2

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    aput v3, p1, v4

    .line 18
    .line 19
    const/4 v5, 0x3

    .line 20
    aput v3, p1, v5

    .line 21
    .line 22
    const/4 v5, 0x4

    .line 23
    aput v3, p1, v5

    .line 24
    .line 25
    const/4 v5, 0x5

    .line 26
    aput v3, p1, v5

    .line 27
    .line 28
    const/4 v6, 0x6

    .line 29
    aput v1, p1, v6

    .line 30
    .line 31
    const/4 v7, 0x7

    .line 32
    aput v3, p1, v7

    .line 33
    .line 34
    const/16 v8, 0x8

    .line 35
    .line 36
    aput v3, p1, v8

    .line 37
    .line 38
    const/16 v8, 0x9

    .line 39
    .line 40
    aput v3, p1, v8

    .line 41
    .line 42
    const/16 v8, 0xa

    .line 43
    .line 44
    aput v3, p1, v8

    .line 45
    .line 46
    const/16 v9, 0xb

    .line 47
    .line 48
    aput v3, p1, v9

    .line 49
    .line 50
    const/16 v10, 0xc

    .line 51
    .line 52
    aput v1, p1, v10

    .line 53
    .line 54
    const/16 v11, 0xd

    .line 55
    .line 56
    aput v3, p1, v11

    .line 57
    .line 58
    const/16 v11, 0xe

    .line 59
    .line 60
    aput v3, p1, v11

    .line 61
    .line 62
    const/16 v11, 0xf

    .line 63
    .line 64
    aput v3, p1, v11

    .line 65
    .line 66
    const/16 v11, 0x10

    .line 67
    .line 68
    aput v3, p1, v11

    .line 69
    .line 70
    const/16 v11, 0x11

    .line 71
    .line 72
    aput v3, p1, v11

    .line 73
    .line 74
    const/16 v11, 0x12

    .line 75
    .line 76
    aput v1, p1, v11

    .line 77
    .line 78
    const/16 v1, 0x13

    .line 79
    .line 80
    aput v3, p1, v1

    .line 81
    .line 82
    int-to-float v1, v2

    .line 83
    sub-float/2addr v1, p0

    .line 84
    const v3, 0x3e5a1cac    # 0.213f

    .line 85
    .line 86
    .line 87
    mul-float/2addr v3, v1

    .line 88
    const v11, 0x3f370a3d    # 0.715f

    .line 89
    .line 90
    .line 91
    mul-float/2addr v11, v1

    .line 92
    const v12, 0x3d9374bc    # 0.072f

    .line 93
    .line 94
    .line 95
    mul-float/2addr v1, v12

    .line 96
    add-float v12, v3, p0

    .line 97
    .line 98
    aput v12, p1, v0

    .line 99
    .line 100
    aput v11, p1, v2

    .line 101
    .line 102
    aput v1, p1, v4

    .line 103
    .line 104
    aput v3, p1, v5

    .line 105
    .line 106
    add-float v0, v11, p0

    .line 107
    .line 108
    aput v0, p1, v6

    .line 109
    .line 110
    aput v1, p1, v7

    .line 111
    .line 112
    aput v3, p1, v8

    .line 113
    .line 114
    aput v11, p1, v9

    .line 115
    .line 116
    add-float/2addr v1, p0

    .line 117
    aput v1, p1, v10

    .line 118
    .line 119
    return-void
.end method
