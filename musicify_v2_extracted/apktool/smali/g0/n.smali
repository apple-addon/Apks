.class public final synthetic Lg0/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lg0/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lg0/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lg0/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lg0/n;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    and-int/lit8 v0, p2, 0x3

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    move v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    and-int/2addr p2, v2

    .line 24
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    const/4 p2, 0x6

    .line 31
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v0, p0, Lg0/n;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, LH0/h;

    .line 38
    .line 39
    iget-object p0, p0, Lg0/n;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lq0/y0;

    .line 42
    .line 43
    invoke-virtual {v0, p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 48
    .line 49
    .line 50
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_0
    move-object v0, p1

    .line 54
    check-cast v0, Ld0/a;

    .line 55
    .line 56
    move-object v1, p2

    .line 57
    check-cast v1, Landroid/content/Context;

    .line 58
    .line 59
    iget-object p1, p0, Lg0/n;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Lp0/p0;

    .line 62
    .line 63
    invoke-virtual {p1}, Lp0/p0;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-virtual {p1}, Lp0/p0;->m()Lz1/c;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    const/4 v3, 0x0

    .line 72
    if-eqz p2, :cond_2

    .line 73
    .line 74
    iget-object p2, p2, Lz1/c;->b:Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    move-object p2, v3

    .line 78
    :goto_2
    iget-object v4, p1, Lp0/p0;->x:Lz1/W;

    .line 79
    .line 80
    if-eqz v4, :cond_3

    .line 81
    .line 82
    iget-object v3, p1, Lp0/p0;->b:LE1/B;

    .line 83
    .line 84
    iget-wide v4, v4, Lz1/W;->a:J

    .line 85
    .line 86
    const/16 v6, 0x20

    .line 87
    .line 88
    shr-long v6, v4, v6

    .line 89
    .line 90
    long-to-int v6, v6

    .line 91
    invoke-interface {v3, v6}, LE1/B;->b(I)I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    const-wide v7, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    and-long/2addr v4, v7

    .line 101
    long-to-int v4, v4

    .line 102
    invoke-interface {v3, v4}, LE1/B;->b(I)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    invoke-static {v6, v3}, LNj/u0;->d(II)J

    .line 107
    .line 108
    .line 109
    move-result-wide v3

    .line 110
    new-instance v5, Lz1/W;

    .line 111
    .line 112
    invoke-direct {v5, v3, v4}, Lz1/W;-><init>(J)V

    .line 113
    .line 114
    .line 115
    move-object v4, v5

    .line 116
    goto :goto_3

    .line 117
    :cond_3
    move-object v4, v3

    .line 118
    :goto_3
    iget-object v5, p1, Lp0/p0;->j:Lp0/s;

    .line 119
    .line 120
    new-instance v6, Lb0/h0;

    .line 121
    .line 122
    iget-object p0, p0, Lg0/n;->c:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p0, LNj/G;

    .line 125
    .line 126
    const/4 v3, 0x1

    .line 127
    invoke-direct {v6, p1, p0, v1, v3}, Lb0/h0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    move-object v3, p2

    .line 131
    invoke-static/range {v0 .. v6}, Lp0/z;->a(Ld0/a;Landroid/content/Context;ZLjava/lang/CharSequence;Lz1/W;Lp0/s;Loi/l;)V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 138
    .line 139
    check-cast p2, Ljava/lang/Integer;

    .line 140
    .line 141
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    and-int/lit8 v0, p2, 0x3

    .line 146
    .line 147
    const/4 v1, 0x2

    .line 148
    const/4 v2, 0x0

    .line 149
    const/4 v3, 0x1

    .line 150
    if-eq v0, v1, :cond_4

    .line 151
    .line 152
    move v0, v3

    .line 153
    goto :goto_4

    .line 154
    :cond_4
    move v0, v2

    .line 155
    :goto_4
    and-int/2addr p2, v3

    .line 156
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    if-eqz p2, :cond_7

    .line 161
    .line 162
    iget-object p2, p0, Lg0/n;->b:Ljava/lang/Object;

    .line 163
    .line 164
    move-object v5, p2

    .line 165
    check-cast v5, Li0/h;

    .line 166
    .line 167
    invoke-interface {p1, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-nez p2, :cond_5

    .line 176
    .line 177
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 178
    .line 179
    if-ne v0, p2, :cond_6

    .line 180
    .line 181
    :cond_5
    new-instance v3, Lg0/o$b;

    .line 182
    .line 183
    const-string v8, "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;"

    .line 184
    .line 185
    const/4 v9, 0x0

    .line 186
    const/4 v4, 0x0

    .line 187
    const-class v6, Li0/h;

    .line 188
    .line 189
    const-string v7, "data"

    .line 190
    .line 191
    invoke-direct/range {v3 .. v9}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 192
    .line 193
    .line 194
    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :cond_6
    check-cast v0, Lz0/D1;

    .line 202
    .line 203
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    check-cast p2, Le0/c;

    .line 208
    .line 209
    iget-object p0, p0, Lg0/n;->c:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast p0, Le0/g;

    .line 212
    .line 213
    invoke-static {p0, p2, p1, v2}, Lg0/o;->a(Le0/g;Le0/c;Lz0/n;I)V

    .line 214
    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_7
    invoke-interface {p1}, Lz0/n;->I()V

    .line 218
    .line 219
    .line 220
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    return-object p0

    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
