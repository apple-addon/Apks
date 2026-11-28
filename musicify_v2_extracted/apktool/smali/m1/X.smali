.class public final Lm1/X;
.super Lm1/y0$a;
.source "MusicApp"


# instance fields
.field public final b:Lo1/L;


# direct methods
.method public constructor <init>(Lo1/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm1/y0$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/X;->b:Lo1/L;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Lm1/F0;)F
    .locals 4

    .line 1
    iget-object v0, p1, Lm1/F0;->a:Lkotlin/jvm/internal/n;

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, p0, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    iget-object p0, p0, Lm1/X;->b:Lo1/L;

    .line 23
    .line 24
    iget-boolean v0, p0, Lo1/L;->l:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    move-object v0, p0

    .line 30
    :goto_0
    iget-object v2, v0, Lo1/L;->y:Lo1/F0;

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-object v3, v2, Lo1/F0;->b:[Lm1/F0;

    .line 35
    .line 36
    invoke-static {v3, p1}, Lbi/n;->Y([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-gez v3, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    iget-object v2, v2, Lo1/F0;->c:[F

    .line 44
    .line 45
    aget v2, v2, v3

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    move v2, v1

    .line 49
    :goto_2
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0}, Lo1/L;->T1()Lo1/E;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1, p1}, Lo1/L;->c0(Lo1/E;Lm1/F0;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lo1/L;->e1()Lm1/A;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0}, Lo1/L;->e1()Lm1/A;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p1, v2, v0, p0}, Lm1/F0;->a(FLm1/A;Lm1/A;)F

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    return p0

    .line 75
    :cond_4
    invoke-virtual {v0}, Lo1/L;->A0()Lo1/L;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-nez v2, :cond_5

    .line 80
    .line 81
    invoke-virtual {p0}, Lo1/L;->T1()Lo1/E;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {v0, p0, p1}, Lo1/L;->c0(Lo1/E;Lm1/F0;)V

    .line 86
    .line 87
    .line 88
    return v1

    .line 89
    :cond_5
    move-object v0, v2

    .line 90
    goto :goto_0
.end method

.method public final f()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/X;->b:Lo1/L;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/X;->b:Lo1/L;

    .line 2
    .line 3
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/X;->b:Lo1/L;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/X;->b:Lo1/L;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->y1()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
