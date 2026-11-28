.class public final Lbc/m;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lbc/l;


# direct methods
.method static constructor <clinit>()V
    .locals 33

    .line 1
    new-instance v0, Lbc/l;

    .line 2
    .line 3
    sget-object v1, Lbc/m$a;->a:Lbc/m$a;

    .line 4
    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    int-to-float v2, v2

    .line 8
    const/16 v3, 0xa

    .line 9
    .line 10
    int-to-float v3, v3

    .line 11
    const/16 v4, 0xc

    .line 12
    .line 13
    int-to-float v5, v4

    .line 14
    const/16 v4, 0x24

    .line 15
    .line 16
    int-to-float v6, v4

    .line 17
    const/16 v4, 0x12

    .line 18
    .line 19
    int-to-float v8, v4

    .line 20
    const/16 v4, 0xd8

    .line 21
    .line 22
    int-to-float v10, v4

    .line 23
    const/16 v4, 0x30

    .line 24
    .line 25
    int-to-float v14, v4

    .line 26
    const/16 v4, 0x2bc

    .line 27
    .line 28
    int-to-float v4, v4

    .line 29
    const/4 v7, 0x0

    .line 30
    int-to-float v7, v7

    .line 31
    const/16 v9, 0x26

    .line 32
    .line 33
    int-to-float v9, v9

    .line 34
    const/4 v11, 0x6

    .line 35
    int-to-float v11, v11

    .line 36
    const/16 v12, 0x28

    .line 37
    .line 38
    int-to-float v12, v12

    .line 39
    new-instance v13, Lbc/z;

    .line 40
    .line 41
    const/4 v15, 0x4

    .line 42
    move-object/from16 v16, v0

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-direct {v13, v15, v0}, Lbc/z;-><init>(II)V

    .line 46
    .line 47
    .line 48
    const/16 v0, 0x69

    .line 49
    .line 50
    int-to-float v0, v0

    .line 51
    const/high16 v25, 0x3f800000    # 1.0f

    .line 52
    .line 53
    const v32, 0x3f19999a    # 0.6f

    .line 54
    .line 55
    .line 56
    move/from16 v17, v4

    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    move/from16 v20, v9

    .line 60
    .line 61
    const/high16 v9, 0x3f800000    # 1.0f

    .line 62
    .line 63
    move/from16 v21, v11

    .line 64
    .line 65
    const/high16 v11, 0x3f400000    # 0.75f

    .line 66
    .line 67
    move/from16 v26, v12

    .line 68
    .line 69
    const/high16 v12, 0x3f400000    # 0.75f

    .line 70
    .line 71
    move-object/from16 v29, v13

    .line 72
    .line 73
    const/4 v13, 0x0

    .line 74
    const/high16 v15, 0x3fc00000    # 1.5f

    .line 75
    .line 76
    move/from16 v31, v0

    .line 77
    .line 78
    move-object/from16 v0, v16

    .line 79
    .line 80
    const v16, 0x3fe38e39

    .line 81
    .line 82
    .line 83
    const/high16 v18, 0x7fc00000    # Float.NaN

    .line 84
    .line 85
    const/16 v24, 0x0

    .line 86
    .line 87
    move/from16 v19, v7

    .line 88
    .line 89
    move v7, v2

    .line 90
    move/from16 v22, v2

    .line 91
    .line 92
    move/from16 v23, v19

    .line 93
    .line 94
    move/from16 v27, v5

    .line 95
    .line 96
    move/from16 v28, v3

    .line 97
    .line 98
    move/from16 v30, v26

    .line 99
    .line 100
    invoke-direct/range {v0 .. v32}, Lbc/l;-><init>(Loi/q;FFZFFFFFFFFZFFFFFFFFFFFFFFFLbc/z;FFF)V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lbc/m;->a:Lbc/l;

    .line 104
    .line 105
    return-void
.end method
