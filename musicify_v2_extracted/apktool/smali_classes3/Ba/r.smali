.class public final synthetic LBa/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LBa/r;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LBa/r;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, LBa/r;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LBa/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LBa/r;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    .line 10
    iget p0, p0, LBa/r;->b:I

    .line 11
    .line 12
    check-cast p1, Lo5/a;

    .line 13
    .line 14
    const-string v1, "_connection"

    .line 15
    .line 16
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)"

    .line 20
    .line 21
    invoke-interface {p1, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v1, 0x1

    .line 26
    :try_start_0
    invoke-interface {p1, v1, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    int-to-long v1, p0

    .line 31
    invoke-interface {p1, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :pswitch_0
    check-cast p1, LX0/c;

    .line 49
    .line 50
    const-string v0, "$this$drawWithContent"

    .line 51
    .line 52
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, LX0/c;->Z1()V

    .line 56
    .line 57
    .line 58
    sget v0, LBa/C;->b:F

    .line 59
    .line 60
    invoke-interface {p1, v0}, LO1/c;->A1(F)F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-object v1, p0, LBa/r;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, LK/p1;

    .line 67
    .line 68
    iget-object v1, v1, LK/p1;->a:Lz0/A0;

    .line 69
    .line 70
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    int-to-float v1, v1

    .line 75
    iget p0, p0, LBa/r;->b:I

    .line 76
    .line 77
    int-to-float p0, p0

    .line 78
    sub-float/2addr p0, v1

    .line 79
    sub-float/2addr p0, v0

    .line 80
    invoke-static {v1, p0}, Ljava/lang/Math;->min(FF)F

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    div-float/2addr p0, v0

    .line 85
    sget-object v0, LBa/C;->a:LBa/C;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const/4 v0, 0x1

    .line 91
    invoke-static {p1, v0, p0}, LBa/C;->q(LX0/c;ZF)V

    .line 92
    .line 93
    .line 94
    const/4 p0, 0x0

    .line 95
    const/high16 v0, 0x3f800000    # 1.0f

    .line 96
    .line 97
    invoke-static {p1, p0, v0}, LBa/C;->q(LX0/c;ZF)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
