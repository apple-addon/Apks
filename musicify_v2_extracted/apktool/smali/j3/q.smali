.class public final Lj3/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lj3/t;


# instance fields
.field public final a:Ljava/util/LinkedHashMap;

.field public final synthetic b:Lj3/r;


# direct methods
.method public constructor <init>(Lj3/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj3/q;->b:Lj3/r;

    .line 5
    .line 6
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lj3/q;->a:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    iget-object p0, p0, Lj3/q;->a:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj3/j;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lj3/j;->d:LPj/c;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, LPj/c;->H(Ljava/lang/Throwable;)Z

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lj3/j;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lj3/j;->b()V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

.method public final b(Lj3/j;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Lj3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lj3/o;

    .line 7
    .line 8
    iget v1, v0, Lj3/o;->c:I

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
    iput v1, v0, Lj3/o;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj3/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lj3/o;-><init>(Lj3/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lj3/o;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj3/o;->c:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p2, p1, Lj3/j;->d:LPj/c;

    .line 60
    .line 61
    new-instance v2, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    :cond_4
    invoke-virtual {p2}, LPj/c;->B()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-static {v6}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    if-eqz v7, :cond_5

    .line 75
    .line 76
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :cond_5
    instance-of v6, v6, LPj/l$b;

    .line 80
    .line 81
    if-eqz v6, :cond_4

    .line 82
    .line 83
    iget-object p2, p1, Lj3/j;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    iget-object v7, p1, Lj3/j;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 90
    .line 91
    if-eqz v6, :cond_9

    .line 92
    .line 93
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_9

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_6

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_6
    iput v4, v0, Lj3/o;->c:I

    .line 107
    .line 108
    invoke-virtual {p1, v2, v0}, Lj3/j;->h(Ljava/util/ArrayList;Lj3/o;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-ne p2, v1, :cond_7

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_7
    :goto_1
    move-object p1, p2

    .line 116
    check-cast p1, Lj3/j;

    .line 117
    .line 118
    iget-object p0, p0, Lj3/q;->a:Ljava/util/LinkedHashMap;

    .line 119
    .line 120
    iget-object v0, p1, Lj3/j;->a:Ljava/lang/String;

    .line 121
    .line 122
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Lj3/j;

    .line 127
    .line 128
    if-eqz p0, :cond_8

    .line 129
    .line 130
    iget-object p1, p0, Lj3/j;->d:LPj/c;

    .line 131
    .line 132
    invoke-virtual {p1, v3}, LPj/c;->H(Ljava/lang/Throwable;)Z

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lj3/j;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 136
    .line 137
    const/4 v0, 0x0

    .line 138
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Lj3/j;->b()V

    .line 142
    .line 143
    .line 144
    :cond_8
    return-object p2

    .line 145
    :cond_9
    :goto_2
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 146
    .line 147
    .line 148
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    iput v5, v0, Lj3/o;->c:I

    .line 155
    .line 156
    iget-object p1, p1, Lj3/j;->a:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {p0, p1}, Lj3/q;->a(Ljava/lang/String;)Lkotlin/Unit;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, v1, :cond_a

    .line 163
    .line 164
    :goto_3
    return-object v1

    .line 165
    :cond_a
    :goto_4
    return-object v3
.end method

.method public final c(Landroid/content/Context;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ListIterator"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lj3/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lj3/n;

    .line 7
    .line 8
    iget v1, v0, Lj3/n;->d:I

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
    iput v1, v0, Lj3/n;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj3/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lj3/n;-><init>(Lj3/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lj3/n;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj3/n;->d:I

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
    iget-object p2, v0, Lj3/n;->a:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p3, p0, Lj3/q;->b:Lj3/r;

    .line 54
    .line 55
    iget-object p3, p3, Lj3/r;->c:Lj3/K$a;

    .line 56
    .line 57
    iput-object p2, v0, Lj3/n;->a:Ljava/lang/String;

    .line 58
    .line 59
    iput v3, v0, Lj3/n;->d:I

    .line 60
    .line 61
    invoke-virtual {p3, p1, p2, v0}, Lj3/K$a;->b(Landroid/content/Context;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    if-ne p3, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iget-object p0, p0, Lj3/q;->a:Ljava/util/LinkedHashMap;

    .line 75
    .line 76
    invoke-virtual {p0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Lj3/j;

    .line 81
    .line 82
    const/4 p2, 0x0

    .line 83
    if-eqz p0, :cond_4

    .line 84
    .line 85
    iget-object p0, p0, Lj3/j;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    move p0, p2

    .line 93
    :goto_2
    if-eqz p0, :cond_5

    .line 94
    .line 95
    if-eqz p1, :cond_5

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    move v3, p2

    .line 99
    :goto_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method public final d(Ljava/lang/String;)Lj3/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lj3/q;->a:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj3/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e(Landroid/content/Context;LZ2/l;Lgi/c;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    instance-of v3, v2, Lj3/p;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lj3/p;

    .line 13
    .line 14
    iget v4, v3, Lj3/p;->d:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lj3/p;->d:I

    .line 24
    .line 25
    :goto_0
    move-object v9, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v3, Lj3/p;

    .line 28
    .line 29
    invoke-direct {v3, v0, v2}, Lj3/p;-><init>(Lj3/q;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v2, v9, Lj3/p;->b:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v4, v9, Lj3/p;->d:I

    .line 38
    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v11, 0x2

    .line 41
    const/4 v5, 0x1

    .line 42
    iget-object v12, v0, Lj3/q;->b:Lj3/r;

    .line 43
    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    if-eq v4, v5, :cond_2

    .line 47
    .line 48
    if-ne v4, v11, :cond_1

    .line 49
    .line 50
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_5

    .line 54
    .line 55
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_2
    iget-object v0, v9, Lj3/p;->a:Landroid/content/Context;

    .line 64
    .line 65
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v5, v0

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, v0, Lj3/q;->a:Ljava/util/LinkedHashMap;

    .line 74
    .line 75
    iget-object v2, v1, Lj3/j;->a:Ljava/lang/String;

    .line 76
    .line 77
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lj3/j;

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    iget-object v2, v0, Lj3/j;->d:LPj/c;

    .line 86
    .line 87
    invoke-virtual {v2, v10}, LPj/c;->H(Ljava/lang/Throwable;)Z

    .line 88
    .line 89
    .line 90
    iget-object v2, v0, Lj3/j;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Lj3/j;->b()V

    .line 97
    .line 98
    .line 99
    :cond_4
    new-instance v0, LM5/u$a;

    .line 100
    .line 101
    iget-object v2, v12, Lj3/r;->a:Ljava/lang/Class;

    .line 102
    .line 103
    invoke-direct {v0, v2}, LM5/u$a;-><init>(Ljava/lang/Class;)V

    .line 104
    .line 105
    .line 106
    iget-object v2, v12, Lj3/r;->b:Lj3/l;

    .line 107
    .line 108
    invoke-virtual {v2, v12, v1}, Lj3/l;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    check-cast v2, Landroidx/work/b;

    .line 113
    .line 114
    iget-object v4, v0, LM5/E$a;->b:LU5/z;

    .line 115
    .line 116
    iput-object v2, v4, LU5/z;->e:Landroidx/work/b;

    .line 117
    .line 118
    invoke-virtual {v0}, LM5/E$a;->a()LM5/E;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    move-object v8, v0

    .line 123
    check-cast v8, LM5/u;

    .line 124
    .line 125
    sget-object v7, LM5/j;->REPLACE:LM5/j;

    .line 126
    .line 127
    move-object/from16 v0, p1

    .line 128
    .line 129
    iput-object v0, v9, Lj3/p;->a:Landroid/content/Context;

    .line 130
    .line 131
    iput v5, v9, Lj3/p;->d:I

    .line 132
    .line 133
    iget-object v6, v1, Lj3/j;->a:Ljava/lang/String;

    .line 134
    .line 135
    iget-object v4, v12, Lj3/r;->c:Lj3/K$a;

    .line 136
    .line 137
    move-object v5, v0

    .line 138
    invoke-virtual/range {v4 .. v9}, Lj3/K$a;->a(Landroid/content/Context;Ljava/lang/String;LM5/j;LM5/u;Lj3/p;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-ne v0, v3, :cond_5

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_5
    move-object/from16 v5, p1

    .line 146
    .line 147
    :goto_2
    iput-object v10, v9, Lj3/p;->a:Landroid/content/Context;

    .line 148
    .line 149
    iput v11, v9, Lj3/p;->d:I

    .line 150
    .line 151
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    sget-object v7, LM5/j;->KEEP:LM5/j;

    .line 155
    .line 156
    new-instance v0, LM5/u$a;

    .line 157
    .line 158
    iget-object v1, v12, Lj3/r;->a:Ljava/lang/Class;

    .line 159
    .line 160
    invoke-direct {v0, v1}, LM5/u$a;-><init>(Ljava/lang/Class;)V

    .line 161
    .line 162
    .line 163
    const-wide/16 v1, 0xe42

    .line 164
    .line 165
    sget-object v4, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 166
    .line 167
    invoke-virtual {v0, v1, v2, v4}, LM5/E$a;->d(JLjava/util/concurrent/TimeUnit;)LM5/E$a;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, LM5/u$a;

    .line 172
    .line 173
    new-instance v14, Landroidx/work/impl/utils/h;

    .line 174
    .line 175
    invoke-direct {v14, v10}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 176
    .line 177
    .line 178
    sget-object v15, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 179
    .line 180
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 181
    .line 182
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 186
    .line 187
    .line 188
    move-result-object v24

    .line 189
    new-instance v13, LM5/e;

    .line 190
    .line 191
    const/16 v17, 0x0

    .line 192
    .line 193
    const-wide/16 v20, -0x1

    .line 194
    .line 195
    const/16 v16, 0x1

    .line 196
    .line 197
    const/16 v18, 0x0

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    move-wide/from16 v22, v20

    .line 202
    .line 203
    invoke-direct/range {v13 .. v24}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 204
    .line 205
    .line 206
    iget-object v1, v0, LM5/E$a;->b:LU5/z;

    .line 207
    .line 208
    iput-object v13, v1, LU5/z;->j:LM5/e;

    .line 209
    .line 210
    invoke-virtual {v0}, LM5/E$a;->a()LM5/E;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    move-object v8, v0

    .line 215
    check-cast v8, LM5/u;

    .line 216
    .line 217
    iget-object v4, v12, Lj3/r;->c:Lj3/K$a;

    .line 218
    .line 219
    const-string v6, "sessionWorkerKeepEnabled"

    .line 220
    .line 221
    invoke-virtual/range {v4 .. v9}, Lj3/K$a;->a(Landroid/content/Context;Ljava/lang/String;LM5/j;LM5/u;Lj3/p;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    if-ne v0, v3, :cond_6

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    .line 230
    :goto_3
    if-ne v0, v3, :cond_7

    .line 231
    .line 232
    :goto_4
    return-object v3

    .line 233
    :cond_7
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object v0
.end method
