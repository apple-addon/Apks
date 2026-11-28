.class public final synthetic LVa/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/n;

.field public final synthetic b:LTa/f;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:J


# direct methods
.method public synthetic constructor <init>(LV0/n;LTa/f;FFFJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVa/n;->a:LV0/n;

    .line 5
    .line 6
    iput-object p2, p0, LVa/n;->b:LTa/f;

    .line 7
    .line 8
    iput p3, p0, LVa/n;->c:F

    .line 9
    .line 10
    iput p4, p0, LVa/n;->d:F

    .line 11
    .line 12
    iput p5, p0, LVa/n;->e:F

    .line 13
    .line 14
    iput-wide p6, p0, LVa/n;->f:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    const/4 v0, 0x1

    .line 9
    invoke-interface {p1, v0}, LV0/M;->v0(Z)V

    .line 10
    .line 11
    .line 12
    new-instance v0, La0/d;

    .line 13
    .line 14
    new-instance v1, LVa/t;

    .line 15
    .line 16
    iget v2, p0, LVa/n;->e:F

    .line 17
    .line 18
    iget-wide v3, p0, LVa/n;->f:J

    .line 19
    .line 20
    iget v5, p0, LVa/n;->d:F

    .line 21
    .line 22
    invoke-direct {v1, v5, v2, v3, v4}, LVa/t;-><init>(FFJ)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1}, La0/d;-><init>(LVa/t;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v0}, LV0/M;->B1(LV0/f0;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LVa/n;->a:LV0/n;

    .line 32
    .line 33
    invoke-interface {p1, v0}, LV0/M;->L(LV0/b0;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LVa/n;->b:LTa/f;

    .line 37
    .line 38
    iget-object v1, v0, LTa/f;->b:LTa/b;

    .line 39
    .line 40
    invoke-virtual {v1}, LTa/b;->b()Lkotlin/Pair;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/Number;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-interface {p1, v1}, LV0/M;->r0(F)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v0, LTa/f;->b:LTa/b;

    .line 58
    .line 59
    invoke-virtual {v1}, LTa/b;->b()Lkotlin/Pair;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-interface {p1, v1}, LV0/M;->f1(F)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, LTa/f;->d:LTa/b;

    .line 77
    .line 78
    invoke-virtual {v1}, LTa/b;->b()Lkotlin/Pair;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-interface {p1, v1}, LV0/M;->r(F)V

    .line 93
    .line 94
    .line 95
    iget-object v0, v0, LTa/f;->c:LTa/b;

    .line 96
    .line 97
    invoke-virtual {v0}, LTa/b;->b()Lkotlin/Pair;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iget p0, p0, LVa/n;->c:F

    .line 112
    .line 113
    add-float/2addr v0, p0

    .line 114
    invoke-interface {p1, v0}, LV0/M;->F(F)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method
