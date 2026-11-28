.class public final LTa/Z;
.super LV0/d0;
.source "MusicApp"


# instance fields
.field public final synthetic c:[Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:F


# direct methods
.method public constructor <init>([Lkotlin/Pair;FFFF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "LV0/y;",
            ">;FFFF)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LTa/Z;->c:[Lkotlin/Pair;

    .line 2
    .line 3
    iput p2, p0, LTa/Z;->d:F

    .line 4
    .line 5
    iput p3, p0, LTa/Z;->e:F

    .line 6
    .line 7
    iput p4, p0, LTa/Z;->f:F

    .line 8
    .line 9
    iput p5, p0, LTa/Z;->g:F

    .line 10
    .line 11
    invoke-direct {p0}, LV0/d0;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(J)Landroid/graphics/Shader;
    .locals 10

    .line 1
    new-instance p1, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p2, p0, LTa/Z;->c:[Lkotlin/Pair;

    .line 4
    .line 5
    array-length v0, p2

    .line 6
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    .line 8
    .line 9
    array-length v0, p2

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    if-ge v2, v0, :cond_0

    .line 13
    .line 14
    aget-object v3, p2, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {p1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {p1}, Lbi/v;->K0(Ljava/util/Collection;)[F

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    new-instance p1, Ljava/util/ArrayList;

    .line 41
    .line 42
    array-length v0, p2

    .line 43
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    array-length v0, p2

    .line 47
    :goto_1
    if-ge v1, v0, :cond_1

    .line 48
    .line 49
    aget-object v2, p2, v1

    .line 50
    .line 51
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, LV0/y;

    .line 56
    .line 57
    iget-wide v2, v2, LV0/y;->a:J

    .line 58
    .line 59
    invoke-static {v2, v3}, LF3/m;->L(J)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {p1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-static {p1}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    new-instance v3, Landroid/graphics/RadialGradient;

    .line 78
    .line 79
    const/high16 v6, 0x3f800000    # 1.0f

    .line 80
    .line 81
    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 82
    .line 83
    iget v4, p0, LTa/Z;->d:F

    .line 84
    .line 85
    iget v5, p0, LTa/Z;->e:F

    .line 86
    .line 87
    invoke-direct/range {v3 .. v9}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 88
    .line 89
    .line 90
    new-instance p1, Landroid/graphics/Matrix;

    .line 91
    .line 92
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 93
    .line 94
    .line 95
    iget p2, p0, LTa/Z;->d:F

    .line 96
    .line 97
    iget v0, p0, LTa/Z;->e:F

    .line 98
    .line 99
    iget v1, p0, LTa/Z;->f:F

    .line 100
    .line 101
    iget p0, p0, LTa/Z;->g:F

    .line 102
    .line 103
    invoke-virtual {p1, v1, p0, p2, v0}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, p1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 107
    .line 108
    .line 109
    return-object v3
.end method
