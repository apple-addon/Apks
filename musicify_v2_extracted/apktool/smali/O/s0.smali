.class public final synthetic LO/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/io/Serializable;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LO/s0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LO/s0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, LO/s0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p2, p0, LO/s0;->d:Ljava/io/Serializable;

    .line 8
    .line 9
    iput-object p5, p0, LO/s0;->e:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, LO/s0;->f:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LO/s0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LV/M;

    .line 8
    .line 9
    const-string p1, "$this$LazyVerticalGrid"

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LO/s0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Loi/l;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, LO/s0;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    new-instance v0, LSb/D3;

    .line 32
    .line 33
    iget-object v3, p0, LO/s0;->e:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, Loi/q;

    .line 36
    .line 37
    iget-object v4, p0, LO/s0;->f:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v4, Loi/p;

    .line 40
    .line 41
    iget-object p0, p0, LO/s0;->d:Ljava/io/Serializable;

    .line 42
    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    invoke-direct {v0, p1, p0, v3, v4}, LSb/D3;-><init>(Ljava/util/List;Ljava/lang/String;Loi/q;Loi/p;)V

    .line 46
    .line 47
    .line 48
    new-instance v6, LH0/h;

    .line 49
    .line 50
    const p0, -0x17e2239f

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    invoke-direct {v6, p0, v0, p1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 55
    .line 56
    .line 57
    sget-object v5, LV/L;->a:LV/L;

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-interface/range {v1 .. v6}, LV/M;->h(ILoi/l;Loi/p;Loi/l;LH0/h;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iget-object v0, p0, LO/s0;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, LO/o0;

    .line 76
    .line 77
    iget-object v1, v0, LO/o0;->e:LPj/c;

    .line 78
    .line 79
    invoke-static {v1}, LO/o0;->e(LPj/c;)LO/o0$a;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const/4 v2, 0x1

    .line 84
    if-eqz v1, :cond_1

    .line 85
    .line 86
    invoke-virtual {v0, v1}, LO/o0;->f(LO/o0$a;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, LO/s0;->c:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 92
    .line 93
    iget-object v3, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v3, LO/o0$a;

    .line 96
    .line 97
    invoke-virtual {v3, v1}, LO/o0$a;->a(LO/o0$a;)LO/o0$a;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    iput-object v3, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 102
    .line 103
    iget-object v0, p0, LO/s0;->e:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, LO/m1;

    .line 106
    .line 107
    iget-wide v3, v3, LO/o0$a;->a:J

    .line 108
    .line 109
    invoke-virtual {v0, v3, v4}, LO/m1;->e(J)J

    .line 110
    .line 111
    .line 112
    move-result-wide v3

    .line 113
    invoke-virtual {v0, v3, v4}, LO/m1;->i(J)F

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-object v3, p0, LO/s0;->d:Ljava/io/Serializable;

    .line 118
    .line 119
    check-cast v3, Lkotlin/jvm/internal/C;

    .line 120
    .line 121
    iput v0, v3, Lkotlin/jvm/internal/C;->a:F

    .line 122
    .line 123
    sub-float/2addr v0, p1

    .line 124
    invoke-static {v0}, LO/m0;->a(F)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    xor-int/2addr p1, v2

    .line 129
    iget-object p0, p0, LO/s0;->f:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p0, Lkotlin/jvm/internal/B;

    .line 132
    .line 133
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 134
    .line 135
    :cond_1
    if-eqz v1, :cond_2

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_2
    const/4 v2, 0x0

    .line 139
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 140
    .line 141
    .line 142
    move-result-object p0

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
