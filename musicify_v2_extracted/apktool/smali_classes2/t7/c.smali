.class public final synthetic Lt7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;


# direct methods
.method public synthetic constructor <init>(ILoi/a;)V
    .locals 0

    .line 1
    iput p1, p0, Lt7/c;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lt7/c;->b:Loi/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lt7/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    iget-object p0, p0, Lt7/c;->b:Loi/a;

    .line 9
    .line 10
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    :goto_0
    check-cast p0, Ljava/lang/Float;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move p0, v0

    .line 40
    :goto_1
    new-instance v1, Lui/a;

    .line 41
    .line 42
    const/high16 v2, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-direct {v1, v0, v2}, Lui/a;-><init>(FF)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Lw1/k;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-direct {v0, p0, v1, v2}, Lw1/k;-><init>(FLui/a;I)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v0}, Lw1/H;->m(Lw1/L;Lw1/k;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_0
    check-cast p1, LV0/M;

    .line 60
    .line 61
    const-string v0, "$this$graphicsLayer"

    .line 62
    .line 63
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lt7/c;->b:Loi/a;

    .line 67
    .line 68
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lt7/b;

    .line 73
    .line 74
    iget v0, p0, Lt7/b;->a:F

    .line 75
    .line 76
    invoke-interface {p1, v0}, LV0/M;->F(F)V

    .line 77
    .line 78
    .line 79
    iget p0, p0, Lt7/b;->b:F

    .line 80
    .line 81
    invoke-interface {p1, p0}, LV0/M;->r0(F)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p1, p0}, LV0/M;->f1(F)V

    .line 85
    .line 86
    .line 87
    const/high16 p0, 0x3f000000    # 0.5f

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    invoke-static {p0, v0}, LV0/q;->a(FF)J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    invoke-interface {p1, v0, v1}, LV0/M;->y0(J)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
