.class public final synthetic LU/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LU/C;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU/C;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LU/C;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lm1/d0;

    .line 7
    .line 8
    check-cast p2, Lm1/Z;

    .line 9
    .line 10
    check-cast p3, LO1/a;

    .line 11
    .line 12
    iget-wide v0, p3, LO1/a;->a:J

    .line 13
    .line 14
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const/high16 p3, 0x7fc00000    # Float.NaN

    .line 19
    .line 20
    invoke-static {p3, p3}, LO1/f;->e(FF)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, LU/C;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Lw0/M4;

    .line 29
    .line 30
    iget-object p0, p0, Lw0/M4;->m:LO/D0;

    .line 31
    .line 32
    sget-object p3, LO/D0;->Vertical:LO/D0;

    .line 33
    .line 34
    if-ne p0, p3, :cond_0

    .line 35
    .line 36
    iget p0, p2, Lm1/y0;->a:I

    .line 37
    .line 38
    div-int/lit8 p0, p0, 0x2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget p0, p2, Lm1/y0;->b:I

    .line 42
    .line 43
    div-int/lit8 p0, p0, 0x2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-interface {p1, p3}, LO1/c;->x0(F)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    :goto_0
    iget p3, p2, Lm1/y0;->a:I

    .line 51
    .line 52
    iget v0, p2, Lm1/y0;->b:I

    .line 53
    .line 54
    sget-object v1, Lw0/D4;->f:Lm1/Q0;

    .line 55
    .line 56
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-instance v2, Lkotlin/Pair;

    .line 61
    .line 62
    invoke-direct {v2, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    new-instance v1, LU5/G;

    .line 70
    .line 71
    const/16 v2, 0xc

    .line 72
    .line 73
    invoke-direct {v1, p2, v2}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, p3, v0, p0, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :pswitch_0
    check-cast p1, LU/d;

    .line 82
    .line 83
    check-cast p2, Lz0/n;

    .line 84
    .line 85
    check-cast p3, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result p3

    .line 91
    and-int/lit8 v0, p3, 0x6

    .line 92
    .line 93
    if-nez v0, :cond_3

    .line 94
    .line 95
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    const/4 v0, 0x4

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    const/4 v0, 0x2

    .line 104
    :goto_1
    or-int/2addr p3, v0

    .line 105
    :cond_3
    and-int/lit8 v0, p3, 0x13

    .line 106
    .line 107
    const/16 v1, 0x12

    .line 108
    .line 109
    const/4 v2, 0x0

    .line 110
    if-eq v0, v1, :cond_4

    .line 111
    .line 112
    const/4 v0, 0x1

    .line 113
    goto :goto_2

    .line 114
    :cond_4
    move v0, v2

    .line 115
    :goto_2
    and-int/lit8 v1, p3, 0x1

    .line 116
    .line 117
    invoke-interface {p2, v1, v0}, Lz0/n;->s(IZ)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_5

    .line 122
    .line 123
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    and-int/lit8 p3, p3, 0xe

    .line 128
    .line 129
    or-int/lit8 p3, p3, 0x30

    .line 130
    .line 131
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    iget-object p0, p0, LU/C;->b:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast p0, LH0/h;

    .line 138
    .line 139
    invoke-virtual {p0, p1, v0, p2, p3}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_5
    invoke-interface {p2}, Lz0/n;->I()V

    .line 144
    .line 145
    .line 146
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
