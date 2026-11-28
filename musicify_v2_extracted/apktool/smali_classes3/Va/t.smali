.class public final synthetic LVa/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(FFJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/t;->a:F

    .line 5
    .line 6
    iput p2, p0, LVa/t;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, LVa/t;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LV0/X;

    .line 2
    .line 3
    check-cast p2, LU0/f;

    .line 4
    .line 5
    check-cast p3, LO1/n;

    .line 6
    .line 7
    const-string v0, "$this$GenericShape"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "<unused var>"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p2, LU0/f;->a:J

    .line 18
    .line 19
    const/16 p3, 0x20

    .line 20
    .line 21
    shr-long/2addr v0, p3

    .line 22
    long-to-int v0, v0

    .line 23
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x2

    .line 28
    int-to-float v1, v1

    .line 29
    div-float/2addr v0, v1

    .line 30
    iget v2, p0, LVa/t;->a:F

    .line 31
    .line 32
    sub-float/2addr v0, v2

    .line 33
    iget-wide v2, p2, LU0/f;->a:J

    .line 34
    .line 35
    const-wide v4, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v2, v4

    .line 41
    long-to-int p2, v2

    .line 42
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    div-float/2addr p2, v1

    .line 47
    iget v1, p0, LVa/t;->b:F

    .line 48
    .line 49
    sub-float/2addr p2, v1

    .line 50
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    int-to-long v0, v0

    .line 55
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    int-to-long v2, p2

    .line 60
    shl-long p2, v0, p3

    .line 61
    .line 62
    and-long v0, v2, v4

    .line 63
    .line 64
    or-long/2addr p2, v0

    .line 65
    iget-wide v0, p0, LVa/t;->c:J

    .line 66
    .line 67
    invoke-static {p2, p3, v0, v1}, LL0/a;->e(JJ)LU0/d;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    sget-object p2, LV0/X$a;->CounterClockwise:LV0/X$a;

    .line 72
    .line 73
    invoke-interface {p1, p0, p2}, LV0/X;->G(LU0/d;LV0/X$a;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
