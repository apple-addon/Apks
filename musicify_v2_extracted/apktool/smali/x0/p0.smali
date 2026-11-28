.class public final synthetic Lx0/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lw0/J5$b;

.field public final synthetic b:LI/C0$d;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lw0/J5$b;LI/C0$d;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/p0;->a:Lw0/J5$b;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/p0;->b:LI/C0$d;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/p0;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LU0/f;

    .line 2
    .line 3
    iget-object v0, p0, Lx0/p0;->b:LI/C0$d;

    .line 4
    .line 5
    iget-object v0, v0, LI/C0$d;->h:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-wide v1, p1, LU0/f;->a:J

    .line 18
    .line 19
    const/16 v3, 0x20

    .line 20
    .line 21
    shr-long/2addr v1, v3

    .line 22
    long-to-int v1, v1

    .line 23
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    mul-float/2addr v1, v0

    .line 28
    iget-wide v4, p1, LU0/f;->a:J

    .line 29
    .line 30
    const-wide v6, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v4, v6

    .line 36
    long-to-int p1, v4

    .line 37
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    mul-float/2addr p1, v0

    .line 42
    iget-object p0, p0, Lx0/p0;->c:Lz0/t0;

    .line 43
    .line 44
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, LU0/f;

    .line 49
    .line 50
    iget-wide v4, v0, LU0/f;->a:J

    .line 51
    .line 52
    shr-long/2addr v4, v3

    .line 53
    long-to-int v0, v4

    .line 54
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    cmpg-float v0, v0, v1

    .line 59
    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, LU0/f;

    .line 67
    .line 68
    iget-wide v4, v0, LU0/f;->a:J

    .line 69
    .line 70
    and-long/2addr v4, v6

    .line 71
    long-to-int v0, v4

    .line 72
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    cmpg-float v0, v0, p1

    .line 77
    .line 78
    if-nez v0, :cond_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    int-to-long v0, v0

    .line 86
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    int-to-long v4, p1

    .line 91
    shl-long/2addr v0, v3

    .line 92
    and-long v2, v4, v6

    .line 93
    .line 94
    or-long/2addr v0, v2

    .line 95
    new-instance p1, LU0/f;

    .line 96
    .line 97
    invoke-direct {p1, v0, v1}, LU0/f;-><init>(J)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method
