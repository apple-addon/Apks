.class public final synthetic Lb0/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, Lb0/J0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/J0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb0/J0;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lb0/J0;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iput p4, p0, Lb0/J0;->b:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lb0/J0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb0/J0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lz0/M;

    .line 9
    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    instance-of v0, p1, LM0/w;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lb0/J0;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, LH0/j;

    .line 19
    .line 20
    iget v0, v0, LH0/j;->a:I

    .line 21
    .line 22
    iget v1, p0, Lb0/J0;->b:I

    .line 23
    .line 24
    sub-int/2addr v0, v1

    .line 25
    iget-object p0, p0, Lb0/J0;->e:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, LF/G;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, LF/N;->a(Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ltz v1, :cond_0

    .line 34
    .line 35
    iget-object v2, p0, LF/N;->c:[I

    .line 36
    .line 37
    aget v1, v2, v1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const v1, 0x7fffffff

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, v0, p1}, LF/G;->h(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "A derived state calculation cannot read itself"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :pswitch_0
    move-object v0, p1

    .line 62
    check-cast v0, Lm1/y0$a;

    .line 63
    .line 64
    iget-object p1, p0, Lb0/J0;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Lb0/K0;

    .line 67
    .line 68
    iget-object v1, p1, Lb0/K0;->d:Loi/a;

    .line 69
    .line 70
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lb0/O1;

    .line 75
    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    iget-object v1, v1, Lb0/O1;->a:Lz1/Q;

    .line 79
    .line 80
    :goto_1
    move-object v3, v1

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    const/4 v1, 0x0

    .line 83
    goto :goto_1

    .line 84
    :goto_2
    iget-object v1, p0, Lb0/J0;->d:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v1, Lm1/d0;

    .line 87
    .line 88
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    sget-object v2, LO1/n;->Rtl:LO1/n;

    .line 93
    .line 94
    const/4 v6, 0x0

    .line 95
    if-ne v1, v2, :cond_4

    .line 96
    .line 97
    const/4 v1, 0x1

    .line 98
    move v4, v1

    .line 99
    goto :goto_3

    .line 100
    :cond_4
    move v4, v6

    .line 101
    :goto_3
    iget-object v1, p0, Lb0/J0;->e:Ljava/lang/Object;

    .line 102
    .line 103
    move-object v7, v1

    .line 104
    check-cast v7, Lm1/y0;

    .line 105
    .line 106
    iget v5, v7, Lm1/y0;->a:I

    .line 107
    .line 108
    iget-object v2, p1, Lb0/K0;->c:LE1/Y;

    .line 109
    .line 110
    iget v1, p1, Lb0/K0;->b:I

    .line 111
    .line 112
    invoke-static/range {v0 .. v5}, Lb0/H1;->a(Lm1/y0$a;ILE1/Y;Lz1/Q;ZI)LU0/d;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget-object v2, LO/D0;->Horizontal:LO/D0;

    .line 117
    .line 118
    iget v3, v7, Lm1/y0;->a:I

    .line 119
    .line 120
    iget-object p1, p1, Lb0/K0;->a:Lb0/J1;

    .line 121
    .line 122
    iget p0, p0, Lb0/J0;->b:I

    .line 123
    .line 124
    invoke-virtual {p1, v2, v1, p0, v3}, Lb0/J1;->a(LO/D0;LU0/d;II)V

    .line 125
    .line 126
    .line 127
    iget-object p0, p1, Lb0/J1;->a:Lz0/z0;

    .line 128
    .line 129
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    neg-float p0, p0

    .line 134
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    invoke-static {v0, v7, p0, v6}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 139
    .line 140
    .line 141
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0

    .line 144
    nop

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
