.class public final LVb/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:J

.field public static final f:La1/j;

.field public static final g:La1/j;

.field public static final h:F

.field public static final i:F

.field public static final j:F

.field public static final k:F

.field public static final l:F

.field public static final m:F


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LVb/i;->a:F

    .line 5
    .line 6
    const/16 v1, 0x78

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    sput v1, LVb/i;->b:F

    .line 10
    .line 11
    const/16 v1, 0x14

    .line 12
    .line 13
    int-to-float v1, v1

    .line 14
    sput v1, LVb/i;->c:F

    .line 15
    .line 16
    const-wide/high16 v2, 0x3fe8000000000000L    # 0.75

    .line 17
    .line 18
    double-to-float v2, v2

    .line 19
    sput v2, LVb/i;->d:F

    .line 20
    .line 21
    sget-wide v5, LV0/y;->e:J

    .line 22
    .line 23
    const v2, 0x3da3d70a    # 0.08f

    .line 24
    .line 25
    .line 26
    invoke-static {v5, v6, v2}, LV0/y;->b(JF)J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    sput-wide v2, LVb/i;->e:J

    .line 31
    .line 32
    new-instance v7, La1/j;

    .line 33
    .line 34
    const/4 v2, 0x6

    .line 35
    int-to-float v8, v2

    .line 36
    sget-wide v9, LV0/y;->b:J

    .line 37
    .line 38
    const/4 v2, -0x4

    .line 39
    int-to-float v11, v2

    .line 40
    const/4 v2, 0x0

    .line 41
    int-to-float v2, v2

    .line 42
    const/4 v3, 0x2

    .line 43
    int-to-float v4, v3

    .line 44
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    int-to-long v12, v3

    .line 49
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    int-to-long v14, v3

    .line 54
    const/16 v3, 0x20

    .line 55
    .line 56
    shl-long/2addr v12, v3

    .line 57
    const-wide v16, 0xffffffffL

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long v14, v14, v16

    .line 63
    .line 64
    or-long/2addr v12, v14

    .line 65
    const v14, 0x3ecccccd    # 0.4f

    .line 66
    .line 67
    .line 68
    invoke-direct/range {v7 .. v14}, La1/j;-><init>(FJFJF)V

    .line 69
    .line 70
    .line 71
    sput-object v7, LVb/i;->f:La1/j;

    .line 72
    .line 73
    move v7, v3

    .line 74
    new-instance v3, La1/j;

    .line 75
    .line 76
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    int-to-long v8, v8

    .line 81
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    int-to-long v10, v10

    .line 86
    shl-long v7, v8, v7

    .line 87
    .line 88
    and-long v9, v10, v16

    .line 89
    .line 90
    or-long v8, v7, v9

    .line 91
    .line 92
    const v10, 0x3dcccccd    # 0.1f

    .line 93
    .line 94
    .line 95
    move v7, v2

    .line 96
    invoke-direct/range {v3 .. v10}, La1/j;-><init>(FJFJF)V

    .line 97
    .line 98
    .line 99
    sput-object v3, LVb/i;->g:La1/j;

    .line 100
    .line 101
    sput v0, LVb/i;->h:F

    .line 102
    .line 103
    const/16 v2, 0x58

    .line 104
    .line 105
    int-to-float v2, v2

    .line 106
    sput v2, LVb/i;->i:F

    .line 107
    .line 108
    sput v0, LVb/i;->j:F

    .line 109
    .line 110
    sput v0, LVb/i;->k:F

    .line 111
    .line 112
    const/16 v0, 0x50

    .line 113
    .line 114
    int-to-float v0, v0

    .line 115
    sput v0, LVb/i;->l:F

    .line 116
    .line 117
    sput v1, LVb/i;->m:F

    .line 118
    .line 119
    return-void
.end method
