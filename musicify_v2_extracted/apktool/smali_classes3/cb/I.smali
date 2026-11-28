.class public final synthetic Lcb/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:J

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(ZFJF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcb/I;->a:Z

    .line 5
    .line 6
    iput p2, p0, Lcb/I;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, Lcb/I;->c:J

    .line 9
    .line 10
    iput p5, p0, Lcb/I;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/c;

    .line 3
    .line 4
    const-string p1, "$this$drawWithContent"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 10
    .line 11
    .line 12
    iget-boolean p1, p0, Lcb/I;->a:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, LX0/e;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    const-wide v3, 0xffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr v1, v3

    .line 26
    long-to-int p1, v1

    .line 27
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget v1, p0, Lcb/I;->b:F

    .line 32
    .line 33
    sub-float/2addr p1, v1

    .line 34
    new-instance v1, LV0/y;

    .line 35
    .line 36
    iget-wide v5, p0, Lcb/I;->c:J

    .line 37
    .line 38
    invoke-direct {v1, v5, v6}, LV0/y;-><init>(J)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static {v5, v6, v2}, LV0/y;->b(JF)J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    new-instance v7, LV0/y;

    .line 47
    .line 48
    invoke-direct {v7, v5, v6}, LV0/y;-><init>(J)V

    .line 49
    .line 50
    .line 51
    filled-new-array {v1, v7}, [LV0/y;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget p0, p0, Lcb/I;->d:F

    .line 60
    .line 61
    add-float v5, p1, p0

    .line 62
    .line 63
    const/16 v6, 0x8

    .line 64
    .line 65
    invoke-static {v1, p1, v5, v6}, LV0/v$a;->g(Ljava/util/List;FFI)LV0/S;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    int-to-long v5, v2

    .line 74
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    int-to-long v7, p1

    .line 79
    const/16 p1, 0x20

    .line 80
    .line 81
    shl-long/2addr v5, p1

    .line 82
    and-long/2addr v7, v3

    .line 83
    or-long/2addr v5, v7

    .line 84
    invoke-interface {v0}, LX0/e;->c()J

    .line 85
    .line 86
    .line 87
    move-result-wide v7

    .line 88
    shr-long/2addr v7, p1

    .line 89
    long-to-int v2, v7

    .line 90
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    int-to-long v7, v2

    .line 99
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    int-to-long v9, p0

    .line 104
    shl-long p0, v7, p1

    .line 105
    .line 106
    and-long v2, v9, v3

    .line 107
    .line 108
    or-long/2addr p0, v2

    .line 109
    const/4 v8, 0x0

    .line 110
    const/4 v9, 0x0

    .line 111
    move-wide v2, v5

    .line 112
    const/4 v6, 0x0

    .line 113
    const/4 v7, 0x0

    .line 114
    const/16 v10, 0x78

    .line 115
    .line 116
    move-wide v4, p0

    .line 117
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 118
    .line 119
    .line 120
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0
.end method
