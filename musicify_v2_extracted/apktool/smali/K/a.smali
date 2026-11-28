.class public final synthetic LK/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LK/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK/a;->c:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LK/a;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v4, p0, LK/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LK/a;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Lz1/c;

    .line 14
    .line 15
    check-cast v4, Ll0/t;

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-boolean p0, v4, Ll0/t;->V:Z

    .line 21
    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    move v1, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p0, v4, Ll0/t;->U:Lb0/U0;

    .line 27
    .line 28
    iget-object p0, p0, Lb0/U0;->e:LE1/X;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    new-instance v3, LE1/n;

    .line 33
    .line 34
    invoke-direct {v3}, LE1/n;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v5, LE1/b;

    .line 38
    .line 39
    invoke-direct {v5, p1, v1}, LE1/b;-><init>(Lz1/c;I)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x2

    .line 43
    new-array p1, p1, [LE1/j;

    .line 44
    .line 45
    aput-object v3, p1, v2

    .line 46
    .line 47
    aput-object v5, p1, v1

    .line 48
    .line 49
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object v2, v4, Ll0/t;->U:Lb0/U0;

    .line 54
    .line 55
    iget-object v3, v2, Lb0/U0;->d:LE1/l;

    .line 56
    .line 57
    invoke-virtual {v3, p1}, LE1/l;->a(Ljava/util/List;)LE1/L;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, v0, p1}, LE1/X;->a(LE1/L;LE1/L;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, v2, Lb0/U0;->v:LU5/V;

    .line 65
    .line 66
    invoke-virtual {p0, p1}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object p0, v4, Ll0/t;->T:LE1/L;

    .line 71
    .line 72
    iget-object v0, p0, LE1/L;->a:Lz1/c;

    .line 73
    .line 74
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 75
    .line 76
    sget v2, Lz1/W;->c:I

    .line 77
    .line 78
    iget-wide v2, p0, LE1/L;->b:J

    .line 79
    .line 80
    const/16 p0, 0x20

    .line 81
    .line 82
    shr-long v5, v2, p0

    .line 83
    .line 84
    long-to-int v5, v5

    .line 85
    const-wide v6, 0xffffffffL

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    and-long/2addr v2, v6

    .line 91
    long-to-int v2, v2

    .line 92
    invoke-static {v0, v5, v2, p1}, LGj/A;->X(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v2, v4, Ll0/t;->T:LE1/L;

    .line 101
    .line 102
    iget-wide v2, v2, LE1/L;->b:J

    .line 103
    .line 104
    shr-long/2addr v2, p0

    .line 105
    long-to-int p0, v2

    .line 106
    iget-object p1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    add-int/2addr p1, p0

    .line 113
    invoke-static {p1, p1}, LNj/u0;->d(II)J

    .line 114
    .line 115
    .line 116
    move-result-wide p0

    .line 117
    iget-object v2, v4, Ll0/t;->U:Lb0/U0;

    .line 118
    .line 119
    iget-object v2, v2, Lb0/U0;->v:LU5/V;

    .line 120
    .line 121
    new-instance v3, LE1/L;

    .line 122
    .line 123
    const/4 v4, 0x4

    .line 124
    invoke-direct {v3, v4, p0, p1, v0}, LE1/L;-><init>(IJLjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v3}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :pswitch_0
    check-cast p1, LU0/c;

    .line 136
    .line 137
    check-cast v4, Lp1/a1;

    .line 138
    .line 139
    if-eqz v4, :cond_2

    .line 140
    .line 141
    invoke-interface {v4}, Lp1/a1;->b()V

    .line 142
    .line 143
    .line 144
    :cond_2
    check-cast v3, LT0/o;

    .line 145
    .line 146
    invoke-interface {v3, v2}, LT0/o;->x(Z)V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 153
    .line 154
    check-cast v3, LZj/c$a;

    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    check-cast v4, LZj/c;

    .line 160
    .line 161
    invoke-virtual {v4, v0}, LZj/c;->b(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_2
    check-cast p1, Ljava/lang/Float;

    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    check-cast v4, Lkotlin/jvm/internal/C;

    .line 174
    .line 175
    iget p1, v4, Lkotlin/jvm/internal/C;->a:F

    .line 176
    .line 177
    sub-float/2addr p1, p0

    .line 178
    iput p1, v4, Lkotlin/jvm/internal/C;->a:F

    .line 179
    .line 180
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast v3, Loi/l;

    .line 185
    .line 186
    invoke-interface {v3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :pswitch_3
    check-cast p1, Ljava/lang/Throwable;

    .line 193
    .line 194
    check-cast v3, LQ/m$a;

    .line 195
    .line 196
    check-cast v4, LQ/k;

    .line 197
    .line 198
    invoke-interface {v4, v3}, LQ/k;->a(LQ/j;)Z

    .line 199
    .line 200
    .line 201
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object p0

    .line 204
    nop

    .line 205
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
