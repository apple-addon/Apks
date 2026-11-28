.class public final LT4/r0$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LT4/r0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LT4/r0;

.field public final b:Z

.field public final c:LZj/c;

.field public d:LNj/r0;

.field public e:I


# direct methods
.method public constructor <init>(LT4/r0;Z)V
    .locals 1

    .line 1
    const-string v0, "singleRunner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LT4/r0$b;->a:LT4/r0;

    .line 10
    .line 11
    iput-boolean p2, p0, LT4/r0$b;->b:Z

    .line 12
    .line 13
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LT4/r0$b;->c:LZj/c;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LNj/r0;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, LT4/s0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LT4/s0;

    .line 7
    .line 8
    iget v1, v0, LT4/s0;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LT4/s0;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/s0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LT4/s0;-><init>(LT4/r0$b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LT4/s0;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/s0;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LT4/s0;->c:LZj/c;

    .line 37
    .line 38
    iget-object p1, v0, LT4/s0;->b:LNj/r0;

    .line 39
    .line 40
    iget-object v0, v0, LT4/s0;->a:LT4/r0$b;

    .line 41
    .line 42
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object p2, p0

    .line 46
    move-object p0, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iput-object p0, v0, LT4/s0;->a:LT4/r0$b;

    .line 60
    .line 61
    iput-object p1, v0, LT4/s0;->b:LNj/r0;

    .line 62
    .line 63
    iget-object p2, p0, LT4/r0$b;->c:LZj/c;

    .line 64
    .line 65
    iput-object p2, v0, LT4/s0;->c:LZj/c;

    .line 66
    .line 67
    iput v3, v0, LT4/s0;->f:I

    .line 68
    .line 69
    invoke-virtual {p2, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-ne v0, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 77
    :try_start_0
    iget-object v1, p0, LT4/r0$b;->d:LNj/r0;

    .line 78
    .line 79
    if-ne p1, v1, :cond_4

    .line 80
    .line 81
    iput-object v0, p0, LT4/r0$b;->d:LNj/r0;

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :catchall_0
    move-exception p0

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    invoke-interface {p2, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :goto_3
    invoke-interface {p2, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    throw p0
.end method

.method public final b(ILNj/r0;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p3, LT4/t0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LT4/t0;

    .line 7
    .line 8
    iget v1, v0, LT4/t0;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LT4/t0;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LT4/t0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LT4/t0;-><init>(LT4/r0$b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LT4/t0;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LT4/t0;->g:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget p0, v0, LT4/t0;->d:I

    .line 41
    .line 42
    iget-object p1, v0, LT4/t0;->c:LZj/a;

    .line 43
    .line 44
    iget-object p2, v0, LT4/t0;->b:LNj/r0;

    .line 45
    .line 46
    iget-object v0, v0, LT4/t0;->a:LT4/r0$b;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    iget p1, v0, LT4/t0;->d:I

    .line 65
    .line 66
    iget-object p0, v0, LT4/t0;->c:LZj/a;

    .line 67
    .line 68
    iget-object p2, v0, LT4/t0;->b:LNj/r0;

    .line 69
    .line 70
    iget-object v2, v0, LT4/t0;->a:LT4/r0$b;

    .line 71
    .line 72
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object p3, p0

    .line 76
    move-object p0, v2

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iput-object p0, v0, LT4/t0;->a:LT4/r0$b;

    .line 82
    .line 83
    iput-object p2, v0, LT4/t0;->b:LNj/r0;

    .line 84
    .line 85
    iget-object p3, p0, LT4/r0$b;->c:LZj/c;

    .line 86
    .line 87
    iput-object p3, v0, LT4/t0;->c:LZj/a;

    .line 88
    .line 89
    iput p1, v0, LT4/t0;->d:I

    .line 90
    .line 91
    iput v4, v0, LT4/t0;->g:I

    .line 92
    .line 93
    invoke-virtual {p3, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-ne v2, v1, :cond_4

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_4
    :goto_1
    :try_start_1
    iget-object v2, p0, LT4/r0$b;->d:LNj/r0;

    .line 101
    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    invoke-interface {v2}, LNj/r0;->isActive()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_6

    .line 109
    .line 110
    iget v6, p0, LT4/r0$b;->e:I

    .line 111
    .line 112
    if-lt v6, p1, :cond_6

    .line 113
    .line 114
    if-ne v6, p1, :cond_5

    .line 115
    .line 116
    iget-boolean v6, p0, LT4/r0$b;->b:Z

    .line 117
    .line 118
    if-eqz v6, :cond_5

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :catchall_1
    move-exception p0

    .line 122
    move-object p1, p3

    .line 123
    goto :goto_7

    .line 124
    :cond_5
    const/4 v4, 0x0

    .line 125
    :goto_2
    move-object p1, p3

    .line 126
    goto :goto_6

    .line 127
    :cond_6
    :goto_3
    if-eqz v2, :cond_7

    .line 128
    .line 129
    new-instance v6, LT4/r0$a;

    .line 130
    .line 131
    iget-object v7, p0, LT4/r0$b;->a:LT4/r0;

    .line 132
    .line 133
    invoke-direct {v6, v7}, LT4/r0$a;-><init>(LT4/r0;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v2, v6}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 137
    .line 138
    .line 139
    :cond_7
    if-eqz v2, :cond_9

    .line 140
    .line 141
    iput-object p0, v0, LT4/t0;->a:LT4/r0$b;

    .line 142
    .line 143
    iput-object p2, v0, LT4/t0;->b:LNj/r0;

    .line 144
    .line 145
    iput-object p3, v0, LT4/t0;->c:LZj/a;

    .line 146
    .line 147
    iput p1, v0, LT4/t0;->d:I

    .line 148
    .line 149
    iput v3, v0, LT4/t0;->g:I

    .line 150
    .line 151
    invoke-interface {v2, v0}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-ne v0, v1, :cond_8

    .line 156
    .line 157
    :goto_4
    return-object v1

    .line 158
    :cond_8
    move-object v0, p0

    .line 159
    move p0, p1

    .line 160
    move-object p1, p3

    .line 161
    :goto_5
    move-object p3, p1

    .line 162
    move p1, p0

    .line 163
    move-object p0, v0

    .line 164
    :cond_9
    iput-object p2, p0, LT4/r0$b;->d:LNj/r0;

    .line 165
    .line 166
    iput p1, p0, LT4/r0$b;->e:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :goto_6
    :try_start_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 170
    .line 171
    .line 172
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 173
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    return-object p0

    .line 177
    :goto_7
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    throw p0
.end method
