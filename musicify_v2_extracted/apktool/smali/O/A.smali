.class public final synthetic LO/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/C;

.field public final synthetic b:LO/i1$a;

.field public final synthetic c:Lkotlin/jvm/internal/C;

.field public final synthetic d:LO/C;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/C;LO/i1$a;Lkotlin/jvm/internal/C;LO/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/A;->a:Lkotlin/jvm/internal/C;

    .line 5
    .line 6
    iput-object p2, p0, LO/A;->b:LO/i1$a;

    .line 7
    .line 8
    iput-object p3, p0, LO/A;->c:Lkotlin/jvm/internal/C;

    .line 9
    .line 10
    iput-object p4, p0, LO/A;->d:LO/C;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    iget-object v1, p0, LO/A;->a:Lkotlin/jvm/internal/C;

    .line 16
    .line 17
    iget v2, v1, Lkotlin/jvm/internal/C;->a:F

    .line 18
    .line 19
    sub-float/2addr v0, v2

    .line 20
    iget-object v2, p0, LO/A;->b:LO/i1$a;

    .line 21
    .line 22
    invoke-virtual {v2, v0}, LO/i1$a;->c(F)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget-object v3, p1, LI/k;->e:Lz0/C0;

    .line 27
    .line 28
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    iput v3, v1, Lkotlin/jvm/internal/C;->a:F

    .line 39
    .line 40
    iget-object v1, p1, LI/k;->a:LI/S0;

    .line 41
    .line 42
    invoke-interface {v1}, LI/S0;->b()Loi/l;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v3, p1, LI/k;->f:LI/s;

    .line 47
    .line 48
    invoke-interface {v1, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Ljava/lang/Number;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iget-object v3, p0, LO/A;->c:Lkotlin/jvm/internal/C;

    .line 59
    .line 60
    iput v1, v3, Lkotlin/jvm/internal/C;->a:F

    .line 61
    .line 62
    sub-float/2addr v0, v2

    .line 63
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/high16 v1, 0x3f000000    # 0.5f

    .line 68
    .line 69
    cmpl-float v0, v0, v1

    .line 70
    .line 71
    if-lez v0, :cond_0

    .line 72
    .line 73
    invoke-virtual {p1}, LI/k;->a()V

    .line 74
    .line 75
    .line 76
    :cond_0
    iget-object p0, p0, LO/A;->d:LO/C;

    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
