.class public final synthetic LI0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LI0/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI0/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LI0/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LI0/a;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LI0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LV0/M;

    .line 7
    .line 8
    const-string v0, "$this$graphicsLayer"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LI0/a;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, LV0/b0;

    .line 16
    .line 17
    invoke-interface {p1, v0}, LV0/M;->L(LV0/b0;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LI0/a;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, LI/c;

    .line 23
    .line 24
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iget-object p0, p0, LI0/a;->d:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Ljava/util/List;

    .line 37
    .line 38
    const/high16 v2, 0x3f800000    # 1.0f

    .line 39
    .line 40
    invoke-static {v1, p0, v2}, LL0/a;->m(FLjava/util/List;F)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-interface {p1, v1}, LV0/M;->r0(F)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/lang/Number;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-static {v0, p0, v2}, LL0/a;->m(FLjava/util/List;F)F

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    invoke-interface {p1, p0}, LV0/M;->f1(F)V

    .line 62
    .line 63
    .line 64
    const/high16 p0, 0x3f000000    # 0.5f

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-static {p0, v0}, LV0/q;->a(FF)J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    invoke-interface {p1, v0, v1}, LV0/M;->y0(J)V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x1

    .line 75
    invoke-interface {p1, p0}, LV0/M;->P(I)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 82
    .line 83
    new-instance p1, LI0/b;

    .line 84
    .line 85
    iget-object v0, p0, LI0/a;->d:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, Lz0/t0;

    .line 88
    .line 89
    invoke-direct {p1, v0}, LI0/b;-><init>(Lz0/t0;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, LI0/a;->c:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v0, Landroidx/lifecycle/C;

    .line 95
    .line 96
    iget-object p0, p0, LI0/a;->b:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, Landroidx/lifecycle/H;

    .line 99
    .line 100
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, LI0/c;

    .line 104
    .line 105
    const/4 v1, 0x0

    .line 106
    invoke-direct {v0, p0, v1, p1}, LI0/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-object v0

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
