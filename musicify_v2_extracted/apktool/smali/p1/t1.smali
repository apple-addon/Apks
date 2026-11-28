.class public final synthetic Lp1/t1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/u1;


# virtual methods
.method public final a(Landroid/view/View;)Lz0/U0;
    .locals 11

    .line 1
    sget-object p0, Lp1/C1;->a:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    sget-object p0, Lei/f;->a:Lei/f;

    .line 4
    .line 5
    sget-object v0, Lp1/T;->x:Lai/t;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lp1/T;->x:Lai/t;

    .line 18
    .line 19
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lei/e;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v0, Lp1/T;->y:Lp1/T$b;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lei/e;

    .line 33
    .line 34
    if-eqz v0, :cond_6

    .line 35
    .line 36
    :goto_0
    invoke-interface {v0, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lz0/k0$a;->a:Lz0/k0$a;

    .line 41
    .line 42
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lz0/k0;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    new-instance v3, Lz0/E0;

    .line 52
    .line 53
    invoke-direct {v3, v1}, Lz0/E0;-><init>(Lz0/k0;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v3, Lz0/E0;->b:Lz0/g0;

    .line 57
    .line 58
    iget-object v4, v1, Lz0/g0;->a:Ljava/lang/Object;

    .line 59
    .line 60
    monitor-enter v4

    .line 61
    const/4 v5, 0x0

    .line 62
    :try_start_0
    iput-boolean v5, v1, Lz0/g0;->d:Z

    .line 63
    .line 64
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    monitor-exit v4

    .line 67
    move-object v7, v3

    .line 68
    goto :goto_1

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    move-object p0, v0

    .line 71
    monitor-exit v4

    .line 72
    throw p0

    .line 73
    :cond_1
    move-object v7, v2

    .line 74
    :goto_1
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 75
    .line 76
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 77
    .line 78
    .line 79
    sget-object v1, LO0/k$a;->a:LO0/k$a;

    .line 80
    .line 81
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, LO0/k;

    .line 86
    .line 87
    if-nez v1, :cond_2

    .line 88
    .line 89
    new-instance v1, Lp1/K0;

    .line 90
    .line 91
    invoke-direct {v1}, Lp1/K0;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object v1, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 95
    .line 96
    :cond_2
    if-eqz v7, :cond_3

    .line 97
    .line 98
    move-object p0, v7

    .line 99
    :cond_3
    invoke-interface {v0, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-interface {p0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    new-instance v8, Lz0/U0;

    .line 108
    .line 109
    invoke-direct {v8, p0}, Lz0/U0;-><init>(Lei/e;)V

    .line 110
    .line 111
    .line 112
    iget-object v1, v8, Lz0/U0;->d:Ljava/lang/Object;

    .line 113
    .line 114
    monitor-enter v1

    .line 115
    const/4 v0, 0x1

    .line 116
    :try_start_1
    iput-boolean v0, v8, Lz0/U0;->u:Z

    .line 117
    .line 118
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 119
    .line 120
    monitor-exit v1

    .line 121
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-static {p1}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_4

    .line 130
    .line 131
    invoke-interface {p0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    :cond_4
    if-eqz v2, :cond_5

    .line 136
    .line 137
    new-instance p0, Lp1/y1;

    .line 138
    .line 139
    invoke-direct {p0, p1, v8}, Lp1/y1;-><init>(Landroid/view/View;Lz0/U0;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 143
    .line 144
    .line 145
    new-instance v5, Lp1/z1;

    .line 146
    .line 147
    move-object v10, p1

    .line 148
    invoke-direct/range {v5 .. v10}, Lp1/z1;-><init>(LUj/d;Lz0/E0;Lz0/U0;Lkotlin/jvm/internal/F;Landroid/view/View;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v5}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 152
    .line 153
    .line 154
    return-object v8

    .line 155
    :cond_5
    move-object v10, p1

    .line 156
    new-instance p0, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    const-string p1, "ViewTreeLifecycleOwner not found from "

    .line 159
    .line 160
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-static {p0}, Ll1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 171
    .line 172
    .line 173
    new-instance p0, Lai/h;

    .line 174
    .line 175
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 176
    .line 177
    .line 178
    throw p0

    .line 179
    :catchall_1
    move-exception v0

    .line 180
    move-object p0, v0

    .line 181
    monitor-exit v1

    .line 182
    throw p0

    .line 183
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 184
    .line 185
    const-string p1, "no AndroidUiDispatcher for this thread"

    .line 186
    .line 187
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p0
.end method
