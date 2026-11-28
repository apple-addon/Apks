.class public final synthetic LP/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/internal/C;

.field public final synthetic c:LO/i1$a;

.field public final synthetic d:LK/a;


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/internal/C;LO/i1$a;LK/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LP/j;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LP/j;->b:Lkotlin/jvm/internal/C;

    .line 7
    .line 8
    iput-object p3, p0, LP/j;->c:LO/i1$a;

    .line 9
    .line 10
    iput-object p4, p0, LP/j;->d:LK/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LI/k;

    .line 2
    .line 3
    iget-object v0, p1, LI/k;->e:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget v1, p0, LP/j;->a:F

    .line 20
    .line 21
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    cmpl-float v0, v0, v2

    .line 26
    .line 27
    iget-object v2, p0, LP/j;->b:Lkotlin/jvm/internal/C;

    .line 28
    .line 29
    iget-object v3, p1, LI/k;->e:Lz0/C0;

    .line 30
    .line 31
    iget-object v4, p0, LP/j;->c:LO/i1$a;

    .line 32
    .line 33
    iget-object p0, p0, LP/j;->d:LK/a;

    .line 34
    .line 35
    if-ltz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {v0, v1}, LP/n;->d(FF)F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget v1, v2, Lkotlin/jvm/internal/C;->a:F

    .line 52
    .line 53
    sub-float v1, v0, v1

    .line 54
    .line 55
    invoke-static {p1, v4, p0, v1}, LP/n;->c(LI/k;LO/i1$a;LK/a;F)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, LI/k;->a()V

    .line 59
    .line 60
    .line 61
    iput v0, v2, Lkotlin/jvm/internal/C;->a:F

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/Number;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iget v1, v2, Lkotlin/jvm/internal/C;->a:F

    .line 75
    .line 76
    sub-float/2addr v0, v1

    .line 77
    invoke-static {p1, v4, p0, v0}, LP/n;->c(LI/k;LO/i1$a;LK/a;F)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Ljava/lang/Number;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    iput p0, v2, Lkotlin/jvm/internal/C;->a:F

    .line 91
    .line 92
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
