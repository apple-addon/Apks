.class public final LV7/a;
.super LBf/f;
.source "MusicApp"


# static fields
.field public static final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:F

.field public b:F

.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const v0, 0x3f266666    # 0.65f

    .line 2
    .line 3
    .line 4
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const v3, 0x3f19999a    # 0.6f

    .line 14
    .line 15
    .line 16
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const v4, 0x3f733333    # 0.95f

    .line 21
    .line 22
    .line 23
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    filled-new-array {v0, v2, v3, v5}, [Ljava/lang/Float;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LV7/a;->d:Ljava/util/List;

    .line 36
    .line 37
    const/high16 v0, 0x3f400000    # 0.75f

    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const v2, 0x3f35c28f    # 0.71f

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Float;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, LV7/a;->e:Ljava/util/List;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(FFZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LBf/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LV7/a;->a:F

    .line 5
    .line 6
    iput p2, p0, LV7/a;->b:F

    .line 7
    .line 8
    iput-boolean p3, p0, LV7/a;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(FFFLBf/m;)V
    .locals 13

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    const-string v1, "shapePath"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, LV7/a;->b:F

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    cmpg-float v3, v1, v2

    .line 12
    .line 13
    if-gez v3, :cond_0

    .line 14
    .line 15
    move v5, p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v5, v1

    .line 18
    :goto_0
    iget-boolean v1, p0, LV7/a;->c:Z

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const v3, 0x3ff624dd    # 1.923f

    .line 23
    .line 24
    .line 25
    :goto_1
    move v7, v3

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    const/high16 v3, 0x3fa00000    # 1.25f

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :goto_2
    if-eqz v1, :cond_2

    .line 31
    .line 32
    sget-object v1, LV7/a;->e:Ljava/util/List;

    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_2
    sget-object v1, LV7/a;->d:Ljava/util/List;

    .line 36
    .line 37
    :goto_3
    const/4 v3, 0x0

    .line 38
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    const/4 v3, 0x1

    .line 49
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Ljava/lang/Number;

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    const/4 v4, 0x2

    .line 60
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Ljava/lang/Number;

    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    const/4 v4, 0x3

    .line 71
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Ljava/lang/Number;

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    iget p0, p0, LV7/a;->a:F

    .line 82
    .line 83
    mul-float v4, v7, p0

    .line 84
    .line 85
    sub-float v4, v5, v4

    .line 86
    .line 87
    invoke-virtual {v0, v4, v2}, LBf/m;->e(FF)V

    .line 88
    .line 89
    .line 90
    neg-float v6, p0

    .line 91
    mul-float v6, v6, p3

    .line 92
    .line 93
    sub-float v10, v5, v4

    .line 94
    .line 95
    sub-float v11, v6, v2

    .line 96
    .line 97
    mul-float v12, v8, v10

    .line 98
    .line 99
    add-float/2addr v12, v4

    .line 100
    mul-float/2addr v3, v11

    .line 101
    add-float/2addr v3, v2

    .line 102
    mul-float/2addr v10, v9

    .line 103
    add-float/2addr v10, v4

    .line 104
    mul-float/2addr v1, v11

    .line 105
    add-float/2addr v2, v1

    .line 106
    move v4, v2

    .line 107
    move v2, v3

    .line 108
    move v3, v10

    .line 109
    move v1, v12

    .line 110
    invoke-virtual/range {v0 .. v6}, LBf/m;->d(FFFFFF)V

    .line 111
    .line 112
    .line 113
    mul-float/2addr v7, p0

    .line 114
    add-float/2addr v7, v5

    .line 115
    sub-float p0, v7, v5

    .line 116
    .line 117
    mul-float/2addr v9, p0

    .line 118
    neg-float v0, v9

    .line 119
    add-float v1, v0, v7

    .line 120
    .line 121
    mul-float/2addr v8, p0

    .line 122
    neg-float p0, v8

    .line 123
    add-float v3, p0, v7

    .line 124
    .line 125
    const/4 v6, 0x0

    .line 126
    move v0, v4

    .line 127
    move v4, v2

    .line 128
    move v2, v0

    .line 129
    move-object/from16 v0, p4

    .line 130
    .line 131
    move v5, v7

    .line 132
    invoke-virtual/range {v0 .. v6}, LBf/m;->d(FFFFFF)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p1, v6}, LBf/m;->e(FF)V

    .line 136
    .line 137
    .line 138
    return-void
.end method
