.class public final LUj/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LUj/y;

.field public static final b:LUj/y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUj/y;

    .line 2
    .line 3
    const-string v1, "UNDEFINED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LUj/h;->a:LUj/y;

    .line 9
    .line 10
    new-instance v0, LUj/y;

    .line 11
    .line 12
    const-string v1, "REUSABLE_CLAIMED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LUj/h;->b:LUj/y;

    .line 18
    .line 19
    return-void
.end method

.method public static final a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
    .locals 9

    .line 1
    instance-of v0, p1, LUj/g;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    check-cast p1, LUj/g;

    .line 6
    .line 7
    invoke-static {p0}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v1, LNj/u;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v0, v2}, LNj/u;-><init>(Ljava/lang/Throwable;Z)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p1, LUj/g;->e:Lgi/c;

    .line 22
    .line 23
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v3, p1, LUj/g;->d:LNj/C;

    .line 28
    .line 29
    invoke-static {v3, v2}, LUj/h;->c(LNj/C;Lei/e;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iput-object v1, p1, LUj/g;->f:Ljava/lang/Object;

    .line 37
    .line 38
    iput v4, p1, LNj/W;->c:I

    .line 39
    .line 40
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {v3, p0, p1}, LUj/h;->b(LNj/C;Lei/e;Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    invoke-static {}, LNj/N0;->a()LNj/e0;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iget-wide v5, v2, LNj/e0;->b:J

    .line 53
    .line 54
    const-wide v7, 0x100000000L

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    cmp-long v3, v5, v7

    .line 60
    .line 61
    if-ltz v3, :cond_2

    .line 62
    .line 63
    iput-object v1, p1, LUj/g;->f:Ljava/lang/Object;

    .line 64
    .line 65
    iput v4, p1, LNj/W;->c:I

    .line 66
    .line 67
    invoke-virtual {v2, p1}, LNj/e0;->A0(LNj/W;)V

    .line 68
    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_2
    invoke-virtual {v2, v4}, LNj/e0;->D0(Z)V

    .line 72
    .line 73
    .line 74
    :try_start_0
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v3, LNj/r0$a;->a:LNj/r0$a;

    .line 79
    .line 80
    invoke-interface {v1, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, LNj/r0;

    .line 85
    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    invoke-interface {v1}, LNj/r0;->isActive()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-nez v3, :cond_3

    .line 93
    .line 94
    invoke-interface {v1}, LNj/r0;->i()Ljava/util/concurrent/CancellationException;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p1, p0}, LUj/g;->resumeWith(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    goto :goto_4

    .line 108
    :cond_3
    iget-object v1, p1, LUj/g;->g:Ljava/lang/Object;

    .line 109
    .line 110
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-static {v3, v1}, LUj/C;->c(Lei/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    sget-object v5, LUj/C;->a:LUj/y;

    .line 119
    .line 120
    if-eq v1, v5, :cond_4

    .line 121
    .line 122
    invoke-static {v0, v3, v1}, LNj/A;->c(Lkotlin/coroutines/Continuation;Lei/e;Ljava/lang/Object;)LNj/U0;

    .line 123
    .line 124
    .line 125
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    goto :goto_1

    .line 127
    :cond_4
    const/4 v5, 0x0

    .line 128
    :goto_1
    :try_start_1
    invoke-interface {v0, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 132
    .line 133
    if-eqz v5, :cond_5

    .line 134
    .line 135
    :try_start_2
    invoke-virtual {v5}, LNj/U0;->D0()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_6

    .line 140
    .line 141
    :cond_5
    invoke-static {v3, v1}, LUj/C;->a(Lei/e;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_6
    :goto_2
    invoke-virtual {v2}, LNj/e0;->M0()Z

    .line 145
    .line 146
    .line 147
    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 148
    if-nez p0, :cond_6

    .line 149
    .line 150
    :goto_3
    invoke-virtual {v2, v4}, LNj/e0;->z0(Z)V

    .line 151
    .line 152
    .line 153
    goto :goto_5

    .line 154
    :catchall_1
    move-exception p0

    .line 155
    if-eqz v5, :cond_7

    .line 156
    .line 157
    :try_start_3
    invoke-virtual {v5}, LNj/U0;->D0()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_8

    .line 162
    .line 163
    :cond_7
    invoke-static {v3, v1}, LUj/C;->a(Lei/e;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_8
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 167
    :goto_4
    :try_start_4
    invoke-virtual {p1, p0}, LNj/W;->i(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 168
    .line 169
    .line 170
    goto :goto_3

    .line 171
    :goto_5
    return-void

    .line 172
    :catchall_2
    move-exception p0

    .line 173
    invoke-virtual {v2, v4}, LNj/e0;->z0(Z)V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :cond_9
    invoke-interface {p1, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public static final b(LNj/C;Lei/e;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2}, LNj/C;->c0(Lei/e;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception p2

    .line 6
    new-instance v0, LNj/U;

    .line 7
    .line 8
    invoke-direct {v0, p2, p0, p1}, LNj/U;-><init>(Ljava/lang/Throwable;LNj/C;Lei/e;)V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public static final c(LNj/C;Lei/e;)Z
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LNj/C;->o0(Lei/e;)Z

    .line 2
    .line 3
    .line 4
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return p0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    new-instance v1, LNj/U;

    .line 8
    .line 9
    invoke-direct {v1, v0, p0, p1}, LNj/U;-><init>(Ljava/lang/Throwable;LNj/C;Lei/e;)V

    .line 10
    .line 11
    .line 12
    throw v1
.end method
