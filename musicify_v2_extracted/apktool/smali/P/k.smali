.class public final synthetic LP/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/internal/C;

.field public final synthetic c:LO/i1$a;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/internal/C;LO/i1$a;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LP/k;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LP/k;->b:Lkotlin/jvm/internal/C;

    .line 7
    .line 8
    iput-object p3, p0, LP/k;->c:LO/i1$a;

    .line 9
    .line 10
    iput-object p4, p0, LP/k;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LP/k;->c:LO/i1$a;

    .line 2
    .line 3
    check-cast p1, LI/k;

    .line 4
    .line 5
    iget-object v1, p1, LI/k;->e:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, p0, LP/k;->a:F

    .line 18
    .line 19
    invoke-static {v1, v2}, LP/n;->d(FF)F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, LP/k;->b:Lkotlin/jvm/internal/C;

    .line 24
    .line 25
    iget v3, v2, Lkotlin/jvm/internal/C;->a:F

    .line 26
    .line 27
    sub-float v3, v1, v3

    .line 28
    .line 29
    :try_start_0
    invoke-virtual {v0, v3}, LO/i1$a;->c(F)F

    .line 30
    .line 31
    .line 32
    move-result v0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    invoke-virtual {p1}, LI/k;->a()V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    iget-object p0, p0, LP/k;->d:Loi/l;

    .line 43
    .line 44
    invoke-interface {p0, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    sub-float/2addr v3, v0

    .line 48
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    const/high16 v3, 0x3f000000    # 0.5f

    .line 53
    .line 54
    cmpl-float p0, p0, v3

    .line 55
    .line 56
    if-gtz p0, :cond_0

    .line 57
    .line 58
    iget-object p0, p1, LI/k;->e:Lz0/C0;

    .line 59
    .line 60
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Ljava/lang/Number;

    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    cmpg-float p0, v1, p0

    .line 71
    .line 72
    if-nez p0, :cond_0

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_0
    invoke-virtual {p1}, LI/k;->a()V

    .line 76
    .line 77
    .line 78
    :goto_1
    iget p0, v2, Lkotlin/jvm/internal/C;->a:F

    .line 79
    .line 80
    add-float/2addr p0, v0

    .line 81
    iput p0, v2, Lkotlin/jvm/internal/C;->a:F

    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method
