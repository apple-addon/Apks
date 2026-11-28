.class public final Lla/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:F

.field public static final h:F

.field public static final i:F

.field public static final j:F

.field public static final k:F

.field public static final l:La1/j;

.field public static final m:La1/j;

.field public static final n:F


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lla/D0;->a:F

    .line 5
    .line 6
    const/16 v0, 0x48

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lla/D0;->b:F

    .line 10
    .line 11
    const/16 v1, 0x18

    .line 12
    .line 13
    int-to-float v1, v1

    .line 14
    sput v1, Lla/D0;->c:F

    .line 15
    .line 16
    const/16 v1, 0x120

    .line 17
    .line 18
    int-to-float v1, v1

    .line 19
    sput v1, Lla/D0;->d:F

    .line 20
    .line 21
    const/16 v1, 0x60

    .line 22
    .line 23
    int-to-float v1, v1

    .line 24
    sput v1, Lla/D0;->e:F

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    int-to-float v2, v2

    .line 29
    sput v2, Lla/D0;->f:F

    .line 30
    .line 31
    const/16 v3, 0x8

    .line 32
    .line 33
    int-to-float v3, v3

    .line 34
    sput v3, Lla/D0;->g:F

    .line 35
    .line 36
    sput v2, Lla/D0;->h:F

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    int-to-float v8, v3

    .line 40
    sput v8, Lla/D0;->i:F

    .line 41
    .line 42
    const/16 v3, 0x14

    .line 43
    .line 44
    int-to-float v3, v3

    .line 45
    sput v3, Lla/D0;->j:F

    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    int-to-float v3, v3

    .line 49
    sput v3, Lla/D0;->k:F

    .line 50
    .line 51
    new-instance v9, La1/j;

    .line 52
    .line 53
    const/4 v3, 0x6

    .line 54
    int-to-float v10, v3

    .line 55
    sget-wide v11, LV0/y;->b:J

    .line 56
    .line 57
    const/4 v3, -0x4

    .line 58
    int-to-float v13, v3

    .line 59
    const/4 v3, 0x2

    .line 60
    int-to-float v5, v3

    .line 61
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    int-to-long v3, v3

    .line 66
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    int-to-long v6, v6

    .line 71
    const/16 v17, 0x20

    .line 72
    .line 73
    shl-long v3, v3, v17

    .line 74
    .line 75
    const-wide v18, 0xffffffffL

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    and-long v6, v6, v18

    .line 81
    .line 82
    or-long v14, v3, v6

    .line 83
    .line 84
    const v16, 0x3ecccccd    # 0.4f

    .line 85
    .line 86
    .line 87
    invoke-direct/range {v9 .. v16}, La1/j;-><init>(FJFJF)V

    .line 88
    .line 89
    .line 90
    sput-object v9, Lla/D0;->l:La1/j;

    .line 91
    .line 92
    new-instance v4, La1/j;

    .line 93
    .line 94
    sget-wide v6, LV0/y;->e:J

    .line 95
    .line 96
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    int-to-long v9, v3

    .line 101
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    int-to-long v11, v3

    .line 106
    shl-long v9, v9, v17

    .line 107
    .line 108
    and-long v11, v11, v18

    .line 109
    .line 110
    or-long/2addr v9, v11

    .line 111
    const v11, 0x3dcccccd    # 0.1f

    .line 112
    .line 113
    .line 114
    invoke-direct/range {v4 .. v11}, La1/j;-><init>(FJFJF)V

    .line 115
    .line 116
    .line 117
    sput-object v4, Lla/D0;->m:La1/j;

    .line 118
    .line 119
    sget v3, Lla/F1;->a:F

    .line 120
    .line 121
    add-float/2addr v3, v2

    .line 122
    add-float/2addr v3, v1

    .line 123
    add-float/2addr v3, v2

    .line 124
    add-float/2addr v3, v0

    .line 125
    sput v3, Lla/D0;->n:F

    .line 126
    .line 127
    return-void
.end method
