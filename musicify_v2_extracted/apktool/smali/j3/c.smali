.class public final Lj3/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p0, Lj3/b;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move-object v1, p0

    .line 7
    check-cast v1, Lj3/b;

    .line 8
    .line 9
    iget v2, v1, Lj3/b;->f:I

    .line 10
    .line 11
    const/high16 v3, -0x80000000

    .line 12
    .line 13
    and-int v4, v2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    iput v2, v1, Lj3/b;->f:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Lj3/b;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p0, v1, Lj3/b;->e:Ljava/lang/Object;

    .line 27
    .line 28
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 29
    .line 30
    iget v3, v1, Lj3/b;->f:I

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v0, :cond_1

    .line 37
    .line 38
    iget-object v3, v1, Lj3/b;->d:LPj/j;

    .line 39
    .line 40
    iget-object v6, v1, Lj3/b;->c:LPj/v;

    .line 41
    .line 42
    iget-object v7, v1, Lj3/b;->b:LM0/e;

    .line 43
    .line 44
    iget-object v8, v1, Lj3/b;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x6

    .line 65
    invoke-static {v0, p0, v5}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    new-instance p0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 70
    .line 71
    invoke-direct {p0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 72
    .line 73
    .line 74
    new-instance v3, LU5/i;

    .line 75
    .line 76
    invoke-direct {v3, p0, v0, v6}, LU5/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    sget-object v7, LM0/n;->c:Ljava/lang/Object;

    .line 80
    .line 81
    monitor-enter v7

    .line 82
    :try_start_1
    sget-object v8, LM0/n;->i:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v8, Ljava/util/Collection;

    .line 85
    .line 86
    invoke-static {v3, v8}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    sput-object v8, LM0/n;->i:Ljava/lang/Object;

    .line 91
    .line 92
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 93
    .line 94
    monitor-exit v7

    .line 95
    invoke-static {}, LM0/n;->a()V

    .line 96
    .line 97
    .line 98
    new-instance v7, LI3/W;

    .line 99
    .line 100
    invoke-direct {v7, v3, v0}, LI3/W;-><init>(Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    :try_start_2
    new-instance v3, LPj/c$a;

    .line 104
    .line 105
    invoke-direct {v3, v6}, LPj/c$a;-><init>(LPj/c;)V

    .line 106
    .line 107
    .line 108
    move-object v8, p0

    .line 109
    :cond_3
    :goto_1
    iput-object v8, v1, Lj3/b;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 110
    .line 111
    iput-object v7, v1, Lj3/b;->b:LM0/e;

    .line 112
    .line 113
    iput-object v6, v1, Lj3/b;->c:LPj/v;

    .line 114
    .line 115
    iput-object v3, v1, Lj3/b;->d:LPj/j;

    .line 116
    .line 117
    iput v0, v1, Lj3/b;->f:I

    .line 118
    .line 119
    invoke-interface {v3, v1}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-ne p0, v2, :cond_4

    .line 124
    .line 125
    return-object v2

    .line 126
    :cond_4
    :goto_2
    check-cast p0, Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-eqz p0, :cond_6

    .line 133
    .line 134
    invoke-interface {v3}, LPj/j;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    check-cast p0, Lkotlin/Unit;

    .line 139
    .line 140
    invoke-virtual {v8, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 141
    .line 142
    .line 143
    sget-object p0, LM0/n;->c:Ljava/lang/Object;

    .line 144
    .line 145
    monitor-enter p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    :try_start_3
    sget-object v9, LM0/n;->j:LM0/a;

    .line 147
    .line 148
    iget-object v9, v9, LM0/b;->h:LF/L;

    .line 149
    .line 150
    if-eqz v9, :cond_5

    .line 151
    .line 152
    invoke-virtual {v9}, LF/X;->c()Z

    .line 153
    .line 154
    .line 155
    move-result v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 156
    if-ne v9, v0, :cond_5

    .line 157
    .line 158
    move v9, v0

    .line 159
    goto :goto_3

    .line 160
    :cond_5
    move v9, v4

    .line 161
    goto :goto_3

    .line 162
    :catchall_1
    move-exception v0

    .line 163
    goto :goto_4

    .line 164
    :goto_3
    :try_start_4
    monitor-exit p0

    .line 165
    if-eqz v9, :cond_3

    .line 166
    .line 167
    invoke-static {}, LM0/n;->a()V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :goto_4
    monitor-exit p0

    .line 172
    throw v0

    .line 173
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 174
    .line 175
    :try_start_5
    invoke-interface {v6, v5}, LPj/v;->a(Ljava/util/concurrent/CancellationException;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 176
    .line 177
    .line 178
    invoke-interface {v7}, LM0/e;->dispose()V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :goto_5
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 185
    :catchall_2
    move-exception v0

    .line 186
    :try_start_7
    invoke-static {v6, p0}, LIj/b;->c(LPj/v;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 190
    :catchall_3
    move-exception p0

    .line 191
    invoke-interface {v7}, LM0/e;->dispose()V

    .line 192
    .line 193
    .line 194
    throw p0

    .line 195
    :catchall_4
    move-exception p0

    .line 196
    monitor-exit v7

    .line 197
    throw p0
.end method
