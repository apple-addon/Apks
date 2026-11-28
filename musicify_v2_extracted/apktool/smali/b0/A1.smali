.class public final synthetic Lb0/A1;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lb0/A1;->a:I

    invoke-direct/range {p0 .. p6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 8

    const/4 v0, 0x1

    iput v0, p0, Lb0/A1;->a:I

    .line 2
    const-string v6, "loadResource(Ljava/lang/String;)Ljava/io/InputStream;"

    const/4 v7, 0x0

    const/4 v2, 0x1

    const-class v4, Lrj/d;

    const-string v5, "loadResource"

    move-object v1, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v7}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lb0/A1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "p0"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lrj/d;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Lrj/d;->a(Ljava/lang/String;)Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lg1/b;

    .line 26
    .line 27
    iget-object p1, p1, Lg1/b;->a:Landroid/view/KeyEvent;

    .line 28
    .line 29
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lb0/y1;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, LW/K;->f(Landroid/view/KeyEvent;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x0

    .line 41
    const/4 v2, 0x1

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    :cond_0
    move-object v3, v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v0, p0, Lb0/y1;->i:Lb0/D0;

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Lb0/D0;->a(Landroid/view/KeyEvent;)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    new-instance v3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    new-instance v3, LE1/b;

    .line 72
    .line 73
    invoke-direct {v3, v0, v2}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    :goto_0
    iget-object v0, p0, Lb0/y1;->f:Lp0/z0;

    .line 77
    .line 78
    iget-boolean v4, p0, Lb0/y1;->d:Z

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    if-eqz v4, :cond_2

    .line 84
    .line 85
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p0, p1}, Lb0/y1;->a(Ljava/util/List;)V

    .line 90
    .line 91
    .line 92
    iput-object v1, v0, Lp0/z0;->a:Ljava/lang/Float;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_2
    :goto_1
    move v2, v5

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-static {p1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    const/4 v3, 0x2

    .line 102
    if-ne v1, v3, :cond_2

    .line 103
    .line 104
    iget-object v1, p0, Lb0/y1;->j:Lb0/P0$a;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, Lb0/P0$a;->a(Landroid/view/KeyEvent;)Lb0/N0;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_2

    .line 111
    .line 112
    invoke-virtual {p1}, Lb0/N0;->a()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_4

    .line 117
    .line 118
    if-nez v4, :cond_4

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_4
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 122
    .line 123
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-boolean v2, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 127
    .line 128
    new-instance v3, Lb0/w1;

    .line 129
    .line 130
    const/4 v4, 0x0

    .line 131
    invoke-direct {v3, p1, p0, v1, v4}, Lb0/w1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    new-instance p1, Lp0/g0;

    .line 135
    .line 136
    iget-object v4, p0, Lb0/y1;->a:Lb0/U0;

    .line 137
    .line 138
    invoke-virtual {v4}, Lb0/U0;->d()Lb0/O1;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    iget-object v5, p0, Lb0/y1;->c:LE1/L;

    .line 143
    .line 144
    iget-object v6, p0, Lb0/y1;->g:LE1/B;

    .line 145
    .line 146
    invoke-direct {p1, v5, v6, v4, v0}, Lp0/g0;-><init>(LE1/L;LE1/B;Lb0/O1;Lp0/z0;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, p1}, Lb0/w1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    iget-wide v3, p1, Lp0/k;->f:J

    .line 153
    .line 154
    iget-wide v6, v5, LE1/L;->b:J

    .line 155
    .line 156
    invoke-static {v3, v4, v6, v7}, Lz1/W;->c(JJ)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_5

    .line 161
    .line 162
    iget-object v0, p1, Lp0/k;->g:Lz1/c;

    .line 163
    .line 164
    iget-object v3, v5, LE1/L;->a:Lz1/c;

    .line 165
    .line 166
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-nez v0, :cond_6

    .line 171
    .line 172
    :cond_5
    iget-wide v3, p1, Lp0/k;->f:J

    .line 173
    .line 174
    iget-object p1, p1, Lp0/k;->g:Lz1/c;

    .line 175
    .line 176
    const/4 v0, 0x4

    .line 177
    invoke-static {v5, p1, v3, v4, v0}, LE1/L;->a(LE1/L;Lz1/c;JI)LE1/L;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    iget-object v0, p0, Lb0/y1;->k:LU5/V;

    .line 182
    .line 183
    invoke-virtual {v0, p1}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    :cond_6
    iget-object p0, p0, Lb0/y1;->h:Lb0/Z1;

    .line 187
    .line 188
    if-eqz p0, :cond_7

    .line 189
    .line 190
    iput-boolean v2, p0, Lb0/Z1;->f:Z

    .line 191
    .line 192
    :cond_7
    iget-boolean v2, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 193
    .line 194
    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
