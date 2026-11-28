.class public final LV0/g0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LV0/g0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LV0/g0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LV0/g0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LV0/g0;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/io/IOException;

    .line 9
    .line 10
    const-string p0, "it"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkk/b;->a:[B

    .line 16
    .line 17
    check-cast v0, Llk/d;

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    iput-boolean p0, v0, Llk/d;->k:Z

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 26
    .line 27
    check-cast v0, LU1/F;

    .line 28
    .line 29
    invoke-static {p1, v0}, LU1/H;->a(Lw1/L;LU1/u;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_1
    check-cast p1, LV0/M;

    .line 36
    .line 37
    check-cast v0, LV0/h0;

    .line 38
    .line 39
    iget p0, v0, LV0/h0;->L:F

    .line 40
    .line 41
    invoke-interface {p1, p0}, LV0/M;->r0(F)V

    .line 42
    .line 43
    .line 44
    iget p0, v0, LV0/h0;->M:F

    .line 45
    .line 46
    invoke-interface {p1, p0}, LV0/M;->f1(F)V

    .line 47
    .line 48
    .line 49
    iget p0, v0, LV0/h0;->Q:F

    .line 50
    .line 51
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    invoke-interface {p1, p0}, LV0/M;->L1(F)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 59
    .line 60
    .line 61
    iget v1, v0, LV0/h0;->T:F

    .line 62
    .line 63
    invoke-interface {p1, v1}, LV0/M;->Q0(F)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, p0}, LV0/M;->L0(F)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1, p0}, LV0/M;->N0(F)V

    .line 70
    .line 71
    .line 72
    iget p0, v0, LV0/h0;->U:F

    .line 73
    .line 74
    invoke-interface {p1, p0}, LV0/M;->a1(F)V

    .line 75
    .line 76
    .line 77
    iget p0, v0, LV0/h0;->V:F

    .line 78
    .line 79
    invoke-interface {p1, p0}, LV0/M;->K0(F)V

    .line 80
    .line 81
    .line 82
    iget-wide v1, v0, LV0/h0;->W:J

    .line 83
    .line 84
    invoke-interface {p1, v1, v2}, LV0/M;->y0(J)V

    .line 85
    .line 86
    .line 87
    iget-object p0, v0, LV0/h0;->X:LV0/f0;

    .line 88
    .line 89
    invoke-interface {p1, p0}, LV0/M;->B1(LV0/f0;)V

    .line 90
    .line 91
    .line 92
    iget-boolean p0, v0, LV0/h0;->Y:Z

    .line 93
    .line 94
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 95
    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    invoke-interface {p1, p0}, LV0/M;->L(LV0/b0;)V

    .line 99
    .line 100
    .line 101
    iget-wide v1, v0, LV0/h0;->Z:J

    .line 102
    .line 103
    invoke-interface {p1, v1, v2}, LV0/M;->o0(J)V

    .line 104
    .line 105
    .line 106
    iget-wide v1, v0, LV0/h0;->a0:J

    .line 107
    .line 108
    invoke-interface {p1, v1, v2}, LV0/M;->z0(J)V

    .line 109
    .line 110
    .line 111
    iget p0, v0, LV0/h0;->b0:I

    .line 112
    .line 113
    invoke-interface {p1, p0}, LV0/M;->P(I)V

    .line 114
    .line 115
    .line 116
    iget p0, v0, LV0/h0;->c0:I

    .line 117
    .line 118
    invoke-interface {p1, p0}, LV0/M;->e(I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {p1}, LV0/M;->q0()V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
