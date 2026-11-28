.class public final Lׅ/cn;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public X:I

.field public x:I

.field public y:I

.field public А:I

.field public final В:I

.field public Х:I

.field public final synthetic у:Lׅ/dn;

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/dn;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/cn;->у:Lׅ/dn;

    .line 5
    .line 6
    iput p2, p0, Lׅ/cn;->В:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/cn;->B:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/cn;->В()V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final B()I
    .locals 3

    .line 1
    iget v0, p0, Lׅ/cn;->х:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/cn;->A:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iget v1, p0, Lׅ/cn;->X:I

    .line 9
    .line 10
    iget v2, p0, Lׅ/cn;->Х:I

    .line 11
    .line 12
    sub-int/2addr v1, v2

    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    mul-int v1, v1, v0

    .line 16
    .line 17
    iget v0, p0, Lׅ/cn;->y:I

    .line 18
    .line 19
    iget v2, p0, Lׅ/cn;->x:I

    .line 20
    .line 21
    sub-int/2addr v0, v2

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    mul-int v0, v0, v1

    .line 25
    .line 26
    return v0
.end method

.method public final В()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/cn;->у:Lׅ/dn;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/dn;->B:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, [I

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/dn;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, [I

    .line 10
    .line 11
    const v2, 0x7fffffff

    .line 12
    .line 13
    .line 14
    const/high16 v3, -0x80000000

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    iget v5, p0, Lׅ/cn;->В:I

    .line 18
    .line 19
    move v9, v5

    .line 20
    const v3, 0x7fffffff

    .line 21
    .line 22
    .line 23
    const v4, 0x7fffffff

    .line 24
    .line 25
    .line 26
    const/high16 v5, -0x80000000

    .line 27
    .line 28
    const/high16 v6, -0x80000000

    .line 29
    .line 30
    const/high16 v7, -0x80000000

    .line 31
    .line 32
    const/4 v8, 0x0

    .line 33
    :goto_0
    iget v10, p0, Lׅ/cn;->B:I

    .line 34
    .line 35
    if-gt v9, v10, :cond_6

    .line 36
    .line 37
    aget v10, v1, v9

    .line 38
    .line 39
    aget v11, v0, v10

    .line 40
    .line 41
    add-int/2addr v8, v11

    .line 42
    shr-int/lit8 v11, v10, 0xa

    .line 43
    .line 44
    and-int/lit8 v11, v11, 0x1f

    .line 45
    .line 46
    shr-int/lit8 v12, v10, 0x5

    .line 47
    .line 48
    and-int/lit8 v12, v12, 0x1f

    .line 49
    .line 50
    and-int/lit8 v10, v10, 0x1f

    .line 51
    .line 52
    if-le v11, v5, :cond_0

    .line 53
    .line 54
    move v5, v11

    .line 55
    :cond_0
    if-ge v11, v2, :cond_1

    .line 56
    .line 57
    move v2, v11

    .line 58
    :cond_1
    if-le v12, v6, :cond_2

    .line 59
    .line 60
    move v6, v12

    .line 61
    :cond_2
    if-ge v12, v3, :cond_3

    .line 62
    .line 63
    move v3, v12

    .line 64
    :cond_3
    if-le v10, v7, :cond_4

    .line 65
    .line 66
    move v7, v10

    .line 67
    :cond_4
    if-ge v10, v4, :cond_5

    .line 68
    .line 69
    move v4, v10

    .line 70
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_6
    iput v2, p0, Lׅ/cn;->A:I

    .line 74
    .line 75
    iput v5, p0, Lׅ/cn;->х:I

    .line 76
    .line 77
    iput v3, p0, Lׅ/cn;->Х:I

    .line 78
    .line 79
    iput v6, p0, Lׅ/cn;->X:I

    .line 80
    .line 81
    iput v4, p0, Lׅ/cn;->x:I

    .line 82
    .line 83
    iput v7, p0, Lׅ/cn;->y:I

    .line 84
    .line 85
    iput v8, p0, Lׅ/cn;->А:I

    .line 86
    .line 87
    return-void
.end method
