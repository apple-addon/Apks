.class public final Lcom/apple/android/music/ui/modal/U;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x140

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lcom/apple/android/music/ui/modal/U;->a:F

    .line 5
    .line 6
    return-void
.end method

.method public static final a(Lcom/apple/android/music/ui/modal/V;Loi/a;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ui/modal/V;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onDismiss"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x4ba34651    # 2.1400738E7f

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    invoke-virtual {v7, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x4

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    move p2, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p2, 0x2

    .line 23
    :goto_0
    or-int/2addr p2, p3

    .line 24
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/16 v2, 0x20

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    move v1, v2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v1, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr p2, v1

    .line 37
    and-int/lit8 v1, p2, 0x13

    .line 38
    .line 39
    const/16 v3, 0x12

    .line 40
    .line 41
    if-ne v1, v3, :cond_3

    .line 42
    .line 43
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_7

    .line 54
    .line 55
    :cond_3
    :goto_2
    const v1, 0x6f214e45

    .line 56
    .line 57
    .line 58
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 59
    .line 60
    .line 61
    and-int/lit8 v1, p2, 0x70

    .line 62
    .line 63
    const/4 v3, 0x0

    .line 64
    const/4 v4, 0x1

    .line 65
    if-ne v1, v2, :cond_4

    .line 66
    .line 67
    move v1, v4

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    move v1, v3

    .line 70
    :goto_3
    and-int/lit8 p2, p2, 0xe

    .line 71
    .line 72
    if-ne p2, v0, :cond_5

    .line 73
    .line 74
    move p2, v4

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    move p2, v3

    .line 77
    :goto_4
    or-int/2addr p2, v1

    .line 78
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-nez p2, :cond_6

    .line 83
    .line 84
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 85
    .line 86
    if-ne v0, p2, :cond_7

    .line 87
    .line 88
    :cond_6
    new-instance v0, LRb/r;

    .line 89
    .line 90
    const/4 p2, 0x1

    .line 91
    invoke-direct {v0, p1, p2, p0}, LRb/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_7
    move-object v1, v0

    .line 98
    check-cast v1, Loi/a;

    .line 99
    .line 100
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 101
    .line 102
    .line 103
    new-instance p2, Lcom/apple/android/music/ui/modal/U$d;

    .line 104
    .line 105
    invoke-direct {p2, p0, v1}, Lcom/apple/android/music/ui/modal/U$d;-><init>(Lcom/apple/android/music/ui/modal/V;Loi/a;)V

    .line 106
    .line 107
    .line 108
    const v0, -0x72893898

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v4, p2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    move v0, v3

    .line 116
    new-instance v3, LS1/H;

    .line 117
    .line 118
    const/4 v2, 0x5

    .line 119
    iget-boolean v5, p0, Lcom/apple/android/music/ui/modal/V;->f:Z

    .line 120
    .line 121
    invoke-direct {v3, v2, v0, v5}, LS1/H;-><init>(IZZ)V

    .line 122
    .line 123
    .line 124
    const v2, 0x6f21abc2

    .line 125
    .line 126
    .line 127
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 128
    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    iget-object v5, p0, Lcom/apple/android/music/ui/modal/a;->a:Ljava/lang/String;

    .line 132
    .line 133
    if-nez v5, :cond_8

    .line 134
    .line 135
    move-object v5, v2

    .line 136
    goto :goto_5

    .line 137
    :cond_8
    new-instance v6, Lcom/apple/android/music/ui/modal/U$a;

    .line 138
    .line 139
    invoke-direct {v6, v5}, Lcom/apple/android/music/ui/modal/U$a;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const v5, -0x3404ebde    # -3.290938E7f

    .line 143
    .line 144
    .line 145
    invoke-static {v5, v4, v6, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    :goto_5
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 150
    .line 151
    .line 152
    const v6, 0x6f21b645

    .line 153
    .line 154
    .line 155
    invoke-virtual {v7, v6}, Lz0/q;->P(I)V

    .line 156
    .line 157
    .line 158
    iget-object v6, p0, Lcom/apple/android/music/ui/modal/a;->b:Ljava/lang/String;

    .line 159
    .line 160
    if-nez v6, :cond_9

    .line 161
    .line 162
    goto :goto_6

    .line 163
    :cond_9
    new-instance v2, Lcom/apple/android/music/ui/modal/U$b;

    .line 164
    .line 165
    invoke-direct {v2, v6}, Lcom/apple/android/music/ui/modal/U$b;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    const v6, 0x3077dec1

    .line 169
    .line 170
    .line 171
    invoke-static {v6, v4, v2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    :goto_6
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 176
    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/music/ui/modal/U$c;

    .line 179
    .line 180
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/ui/modal/U$c;-><init>(Lcom/apple/android/music/ui/modal/V;LH0/h;)V

    .line 181
    .line 182
    .line 183
    const p2, -0x1537ee9b

    .line 184
    .line 185
    .line 186
    invoke-static {p2, v4, v0, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    const/4 v9, 0x2

    .line 191
    move-object v4, v5

    .line 192
    move-object v5, v2

    .line 193
    const/4 v2, 0x0

    .line 194
    const/high16 v8, 0x30000

    .line 195
    .line 196
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/ui/modal/p;->b(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 197
    .line 198
    .line 199
    :goto_7
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    if-eqz p2, :cond_a

    .line 204
    .line 205
    new-instance v0, Lcom/apple/android/music/library3/i;

    .line 206
    .line 207
    const/4 v1, 0x1

    .line 208
    invoke-direct {v0, p0, p1, p3, v1}, Lcom/apple/android/music/library3/i;-><init>(Ljava/lang/Object;Lai/f;II)V

    .line 209
    .line 210
    .line 211
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 212
    .line 213
    :cond_a
    return-void
.end method
