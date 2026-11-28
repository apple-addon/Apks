.class public final synthetic LTb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LX0/j;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:LI/O$a;


# direct methods
.method public synthetic constructor <init>(LX0/j;JJFLI/O$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTb/a;->a:LX0/j;

    .line 5
    .line 6
    iput-wide p2, p0, LTb/a;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, LTb/a;->c:J

    .line 9
    .line 10
    iput p6, p0, LTb/a;->d:F

    .line 11
    .line 12
    iput-object p7, p0, LTb/a;->e:LI/O$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    const-string p1, "$this$Canvas"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v11, LX0/j;

    .line 10
    .line 11
    iget-object p1, p0, LTb/a;->a:LX0/j;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    iget v4, p1, LX0/j;->a:F

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    const/16 v6, 0x1a

    .line 19
    .line 20
    move-object v1, v11

    .line 21
    invoke-direct/range {v1 .. v6}, LX0/j;-><init>(IIFFI)V

    .line 22
    .line 23
    .line 24
    iget p1, p1, LX0/j;->a:F

    .line 25
    .line 26
    const/high16 v1, 0x40000000    # 2.0f

    .line 27
    .line 28
    div-float v1, p1, v1

    .line 29
    .line 30
    invoke-interface {v0}, LX0/e;->c()J

    .line 31
    .line 32
    .line 33
    move-result-wide v2

    .line 34
    const/16 v4, 0x20

    .line 35
    .line 36
    shr-long/2addr v2, v4

    .line 37
    long-to-int v2, v2

    .line 38
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    sub-float/2addr v2, p1

    .line 43
    invoke-interface {v0}, LX0/e;->c()J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    const-wide v7, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v5, v7

    .line 53
    long-to-int v3, v5

    .line 54
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    sub-float/2addr v3, p1

    .line 59
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    int-to-long v5, p1

    .line 64
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    int-to-long v2, p1

    .line 69
    shl-long/2addr v5, v4

    .line 70
    and-long/2addr v2, v7

    .line 71
    or-long/2addr v2, v5

    .line 72
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    int-to-long v5, p1

    .line 77
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    int-to-long v9, p1

    .line 82
    shl-long v4, v5, v4

    .line 83
    .line 84
    and-long v6, v9, v7

    .line 85
    .line 86
    or-long/2addr v6, v4

    .line 87
    const/4 v10, 0x0

    .line 88
    const/4 v12, 0x0

    .line 89
    move-wide v8, v2

    .line 90
    iget-wide v1, p0, LTb/a;->b:J

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    const/high16 v4, 0x43b40000    # 360.0f

    .line 94
    .line 95
    const/4 v5, 0x0

    .line 96
    const/16 v13, 0x340

    .line 97
    .line 98
    invoke-static/range {v0 .. v13}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, LTb/a;->e:LI/O$a;

    .line 102
    .line 103
    iget-object p1, p1, LI/O$a;->d:Lz0/C0;

    .line 104
    .line 105
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    const/high16 v1, -0x3d4c0000    # -90.0f

    .line 116
    .line 117
    add-float v3, p1, v1

    .line 118
    .line 119
    const/4 v10, 0x0

    .line 120
    const/4 v12, 0x0

    .line 121
    iget-wide v1, p0, LTb/a;->c:J

    .line 122
    .line 123
    iget v4, p0, LTb/a;->d:F

    .line 124
    .line 125
    const/4 v5, 0x0

    .line 126
    const/16 v13, 0x340

    .line 127
    .line 128
    invoke-static/range {v0 .. v13}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V

    .line 129
    .line 130
    .line 131
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method
