.class public final synthetic LN0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LN0/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN0/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LN0/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LN0/g;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LN0/g;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LN0/g;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Landroidx/lifecycle/C;

    .line 12
    .line 13
    check-cast v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->p(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/p;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :pswitch_0
    check-cast v2, Ld1/a;

    .line 21
    .line 22
    invoke-interface {v2, v0}, Ld1/a;->a(I)V

    .line 23
    .line 24
    .line 25
    check-cast v1, Loi/a;

    .line 26
    .line 27
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_1
    check-cast v2, LN0/h;

    .line 34
    .line 35
    iget-object p0, v2, LN0/h;->a:Lz0/q;

    .line 36
    .line 37
    iget-object v2, p0, Lz0/q;->c:Lz0/l1;

    .line 38
    .line 39
    invoke-virtual {v2}, Lz0/l1;->f()Lz0/k1;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    move v4, v0

    .line 44
    :goto_0
    :try_start_0
    iget v5, v2, Lz0/l1;->b:I

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    if-ge v4, v5, :cond_a

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Lz0/k1;->l(I)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_3

    .line 54
    .line 55
    invoke-virtual {v3, v4}, Lz0/k1;->n(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    if-eq v5, v1, :cond_2

    .line 60
    .line 61
    instance-of v7, v5, Lz0/d1;

    .line 62
    .line 63
    if-eqz v7, :cond_0

    .line 64
    .line 65
    check-cast v5, Lz0/d1;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    move-object v5, v6

    .line 69
    :goto_1
    if-eqz v5, :cond_1

    .line 70
    .line 71
    iget-object v5, v5, Lz0/d1;->a:Lz0/c1;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_1
    move-object v5, v6

    .line 75
    :goto_2
    if-ne v5, v1, :cond_3

    .line 76
    .line 77
    :cond_2
    new-instance v0, LN0/o;

    .line 78
    .line 79
    invoke-direct {v0, v4, v6}, LN0/o;-><init>(ILjava/lang/Integer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, Lz0/k1;->c()V

    .line 83
    .line 84
    .line 85
    move-object v6, v0

    .line 86
    goto :goto_9

    .line 87
    :catchall_0
    move-exception p0

    .line 88
    goto/16 :goto_b

    .line 89
    .line 90
    :cond_3
    :try_start_1
    iget-object v5, v3, Lz0/k1;->b:[I

    .line 91
    .line 92
    invoke-static {v4, v5}, Lz0/n1;->c(I[I)I

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    add-int/lit8 v8, v4, 0x1

    .line 97
    .line 98
    iget v9, v3, Lz0/k1;->c:I

    .line 99
    .line 100
    if-ge v8, v9, :cond_4

    .line 101
    .line 102
    mul-int/lit8 v9, v8, 0x5

    .line 103
    .line 104
    add-int/lit8 v9, v9, 0x4

    .line 105
    .line 106
    aget v5, v5, v9

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    iget v5, v3, Lz0/k1;->e:I

    .line 110
    .line 111
    :goto_3
    sub-int/2addr v5, v7

    .line 112
    move v7, v0

    .line 113
    :goto_4
    if-ge v7, v5, :cond_9

    .line 114
    .line 115
    invoke-virtual {v3, v4, v7}, Lz0/k1;->h(II)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    if-eq v9, v1, :cond_8

    .line 120
    .line 121
    instance-of v10, v9, Lz0/d1;

    .line 122
    .line 123
    if-eqz v10, :cond_5

    .line 124
    .line 125
    check-cast v9, Lz0/d1;

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_5
    move-object v9, v6

    .line 129
    :goto_5
    if-eqz v9, :cond_6

    .line 130
    .line 131
    iget-object v9, v9, Lz0/d1;->a:Lz0/c1;

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_6
    move-object v9, v6

    .line 135
    :goto_6
    if-ne v9, v1, :cond_7

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_8
    :goto_7
    new-instance v6, LN0/o;

    .line 142
    .line 143
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-direct {v6, v4, v0}, LN0/o;-><init>(ILjava/lang/Integer;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 148
    .line 149
    .line 150
    :goto_8
    invoke-virtual {v3}, Lz0/k1;->c()V

    .line 151
    .line 152
    .line 153
    goto :goto_9

    .line 154
    :cond_9
    move v4, v8

    .line 155
    goto :goto_0

    .line 156
    :cond_a
    :try_start_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 157
    .line 158
    goto :goto_8

    .line 159
    :goto_9
    if-eqz v6, :cond_b

    .line 160
    .line 161
    iget v0, v6, LN0/o;->a:I

    .line 162
    .line 163
    iget-object v1, v6, LN0/o;->b:Ljava/lang/Integer;

    .line 164
    .line 165
    invoke-virtual {v2}, Lz0/l1;->f()Lz0/k1;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    :try_start_3
    invoke-static {v2, v0, v1}, LN0/c;->c(Lz0/k1;ILjava/lang/Integer;)Ljava/util/ArrayList;

    .line 170
    .line 171
    .line 172
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 173
    invoke-virtual {v2}, Lz0/k1;->c()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0}, Lz0/q;->l0()Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    check-cast p0, Ljava/lang/Iterable;

    .line 181
    .line 182
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    goto :goto_a

    .line 187
    :catchall_1
    move-exception p0

    .line 188
    invoke-virtual {v2}, Lz0/k1;->c()V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_b
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 193
    .line 194
    :goto_a
    new-instance v0, LN0/a;

    .line 195
    .line 196
    invoke-direct {v0, p0}, LN0/a;-><init>(Ljava/util/List;)V

    .line 197
    .line 198
    .line 199
    return-object v0

    .line 200
    :goto_b
    invoke-virtual {v3}, Lz0/k1;->c()V

    .line 201
    .line 202
    .line 203
    throw p0

    .line 204
    nop

    .line 205
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
