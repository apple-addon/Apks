.class public final synthetic LW/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/internal/C;

.field public final synthetic c:LW/j0;


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/internal/C;LW/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LW/l0;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LW/l0;->b:Lkotlin/jvm/internal/C;

    .line 7
    .line 8
    iput-object p3, p0, LW/l0;->c:LW/j0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LI/k;

    .line 2
    .line 3
    iget v0, p0, LW/l0;->a:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v2, v0, v1

    .line 7
    .line 8
    if-lez v2, :cond_1

    .line 9
    .line 10
    iget-object v1, p1, LI/k;->e:Lz0/C0;

    .line 11
    .line 12
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    cmpl-float v2, v1, v0

    .line 23
    .line 24
    if-lez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v1

    .line 28
    :goto_0
    move v1, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    cmpg-float v2, v0, v1

    .line 31
    .line 32
    if-gez v2, :cond_2

    .line 33
    .line 34
    iget-object v1, p1, LI/k;->e:Lz0/C0;

    .line 35
    .line 36
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    cmpg-float v2, v1, v0

    .line 47
    .line 48
    if-gez v2, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    :goto_1
    iget-object v0, p0, LW/l0;->b:Lkotlin/jvm/internal/C;

    .line 52
    .line 53
    iget v2, v0, Lkotlin/jvm/internal/C;->a:F

    .line 54
    .line 55
    sub-float v2, v1, v2

    .line 56
    .line 57
    iget-object p0, p0, LW/l0;->c:LW/j0;

    .line 58
    .line 59
    invoke-interface {p0, v2}, LO/O0;->c(F)F

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    cmpg-float p0, v2, p0

    .line 64
    .line 65
    if-nez p0, :cond_3

    .line 66
    .line 67
    iget-object p0, p1, LI/k;->e:Lz0/C0;

    .line 68
    .line 69
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Ljava/lang/Number;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    cmpg-float p0, v1, p0

    .line 80
    .line 81
    if-nez p0, :cond_3

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    invoke-virtual {p1}, LI/k;->a()V

    .line 85
    .line 86
    .line 87
    :goto_2
    iget p0, v0, Lkotlin/jvm/internal/C;->a:F

    .line 88
    .line 89
    add-float/2addr p0, v2

    .line 90
    iput p0, v0, Lkotlin/jvm/internal/C;->a:F

    .line 91
    .line 92
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
