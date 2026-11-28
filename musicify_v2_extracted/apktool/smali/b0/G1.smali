.class public final synthetic Lb0/G1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lb0/J1;

.field public final synthetic b:Z

.field public final synthetic c:LQ/k;


# direct methods
.method public synthetic constructor <init>(Lb0/J1;ZLQ/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/G1;->a:Lb0/J1;

    .line 5
    .line 6
    iput-boolean p2, p0, Lb0/G1;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lb0/G1;->c:LQ/k;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const p1, -0x7f685f60

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lp1/o0;->n:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {p2, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object p3, LO1/n;->Rtl:LO1/n;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    const/4 v1, 0x0

    .line 26
    if-ne p1, p3, :cond_0

    .line 27
    .line 28
    move p1, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move p1, v1

    .line 31
    :goto_0
    iget-object p3, p0, Lb0/G1;->a:Lb0/J1;

    .line 32
    .line 33
    iget-object v2, p3, Lb0/J1;->f:Lz0/C0;

    .line 34
    .line 35
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, LO/D0;

    .line 40
    .line 41
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 42
    .line 43
    if-eq v3, v4, :cond_2

    .line 44
    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v9, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    :goto_1
    move v9, v0

    .line 51
    :goto_2
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 60
    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    if-ne v3, v4, :cond_4

    .line 64
    .line 65
    :cond_3
    new-instance v3, LC9/k;

    .line 66
    .line 67
    const/4 p1, 0x6

    .line 68
    invoke-direct {v3, p3, p1}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    check-cast v3, Loi/l;

    .line 75
    .line 76
    invoke-static {v3, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-ne v3, v4, :cond_5

    .line 85
    .line 86
    new-instance v3, LO/f1;

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    invoke-direct {v3, p1, v5}, LO/f1;-><init>(Lz0/t0;I)V

    .line 90
    .line 91
    .line 92
    new-instance p1, LO/D;

    .line 93
    .line 94
    invoke-direct {p1, v3}, LO/D;-><init>(Loi/l;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p2, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-object v3, p1

    .line 101
    :cond_5
    check-cast v3, LO/e1;

    .line 102
    .line 103
    invoke-interface {p2, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    or-int/2addr p1, v5

    .line 112
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    if-nez p1, :cond_6

    .line 117
    .line 118
    if-ne v5, v4, :cond_7

    .line 119
    .line 120
    :cond_6
    new-instance v5, Lb0/I1;

    .line 121
    .line 122
    invoke-direct {v5, v3, p3}, Lb0/I1;-><init>(LO/e1;Lb0/J1;)V

    .line 123
    .line 124
    .line 125
    invoke-interface {p2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_7
    move-object v6, v5

    .line 129
    check-cast v6, Lb0/I1;

    .line 130
    .line 131
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 132
    .line 133
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    move-object v7, p1

    .line 138
    check-cast v7, LO/D0;

    .line 139
    .line 140
    iget-boolean p1, p0, Lb0/G1;->b:Z

    .line 141
    .line 142
    if-eqz p1, :cond_9

    .line 143
    .line 144
    iget-object p1, p3, Lb0/J1;->b:Lz0/z0;

    .line 145
    .line 146
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    const/4 p3, 0x0

    .line 151
    cmpg-float p1, p1, p3

    .line 152
    .line 153
    if-nez p1, :cond_8

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_8
    move v8, v0

    .line 157
    goto :goto_4

    .line 158
    :cond_9
    :goto_3
    move v8, v1

    .line 159
    :goto_4
    iget-object v10, p0, Lb0/G1;->c:LQ/k;

    .line 160
    .line 161
    invoke-static/range {v5 .. v10}, LO/R0;->b(LO0/i;LO/e1;LO/D0;ZZLQ/k;)LO0/i;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-interface {p2}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    return-object p0
.end method
