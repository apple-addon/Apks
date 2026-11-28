.class public final synthetic LVa/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:LTa/f;

.field public final synthetic c:LI/c;


# direct methods
.method public synthetic constructor <init>(FLTa/f;LI/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/q;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LVa/q;->b:LTa/f;

    .line 7
    .line 8
    iput-object p3, p0, LVa/q;->c:LI/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LV0/M;

    .line 2
    .line 3
    const-string v0, "$this$graphicsLayer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LVa/q;->b:LTa/f;

    .line 9
    .line 10
    iget-object v1, v0, LTa/f;->c:LTa/b;

    .line 11
    .line 12
    invoke-virtual {v1}, LTa/b;->b()Lkotlin/Pair;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget v2, p0, LVa/q;->a:F

    .line 27
    .line 28
    add-float/2addr v1, v2

    .line 29
    invoke-interface {p1, v1}, LV0/M;->F(F)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LVa/q;->c:LI/c;

    .line 33
    .line 34
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 45
    .line 46
    .line 47
    const/4 p0, 0x2

    .line 48
    invoke-interface {p1, p0}, LV0/M;->P(I)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v0, LTa/f;->b:LTa/b;

    .line 52
    .line 53
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Ljava/lang/Number;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const v1, 0x3fb6c8b4    # 1.428f

    .line 68
    .line 69
    .line 70
    mul-float/2addr v0, v1

    .line 71
    invoke-interface {p1, v0}, LV0/M;->r0(F)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Ljava/lang/Number;

    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    mul-float/2addr p0, v1

    .line 89
    invoke-interface {p1, p0}, LV0/M;->f1(F)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0
.end method
