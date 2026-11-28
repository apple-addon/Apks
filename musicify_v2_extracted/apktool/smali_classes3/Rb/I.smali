.class public final LRb/I;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "logcat"

    .line 2
    .line 3
    const-string v1, "-d"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, LRb/I;->a:Ljava/util/List;

    .line 14
    .line 15
    new-instance v0, LF7/i;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-direct {v0, v1}, LF7/i;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LRb/I;->b:Lai/t;

    .line 26
    .line 27
    return-void
.end method

.method public static final a(Lz0/n;)Z
    .locals 1

    .line 1
    const v0, 0x757116a1

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f050015

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v0}, LE1/M;->e(Lz0/n;I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-interface {p0}, Lz0/n;->J()V

    .line 15
    .line 16
    .line 17
    return v0
.end method

.method public static final b(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "transition_animation_scale"

    .line 15
    .line 16
    const/high16 v1, 0x3f800000    # 1.0f

    .line 17
    .line 18
    invoke-static {p0, v0, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const-string v2, "window_animation_scale"

    .line 23
    .line 24
    invoke-static {p0, v2, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    const/4 v1, 0x0

    .line 29
    cmpg-float v0, v0, v1

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    cmpg-float p0, p0, v1

    .line 35
    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_1
    const/4 p0, 0x1

    .line 41
    return p0
.end method

.method public static c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 10

    .line 1
    move-object/from16 v0, p10

    .line 2
    .line 3
    move/from16 v1, p13

    .line 4
    .line 5
    and-int/lit8 v2, v1, 0x8

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    move p3, v3

    .line 11
    :cond_0
    and-int/lit8 v2, v1, 0x10

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    move-object v2, v4

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move-object v2, p4

    .line 19
    :goto_0
    and-int/lit8 v5, v1, 0x20

    .line 20
    .line 21
    if-eqz v5, :cond_2

    .line 22
    .line 23
    move-object v5, v4

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    move-object v5, p5

    .line 26
    :goto_1
    and-int/lit8 v6, v1, 0x40

    .line 27
    .line 28
    if-eqz v6, :cond_3

    .line 29
    .line 30
    move-object v6, v4

    .line 31
    goto :goto_2

    .line 32
    :cond_3
    move-object/from16 v6, p6

    .line 33
    .line 34
    :goto_2
    and-int/lit16 v7, v1, 0x80

    .line 35
    .line 36
    if-eqz v7, :cond_4

    .line 37
    .line 38
    move-object v7, v4

    .line 39
    goto :goto_3

    .line 40
    :cond_4
    move-object/from16 v7, p7

    .line 41
    .line 42
    :goto_3
    and-int/lit16 v8, v1, 0x100

    .line 43
    .line 44
    if-eqz v8, :cond_5

    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_5
    move/from16 v3, p8

    .line 48
    .line 49
    :goto_4
    and-int/lit16 v8, v1, 0x200

    .line 50
    .line 51
    if-eqz v8, :cond_6

    .line 52
    .line 53
    move-object v8, v4

    .line 54
    goto :goto_5

    .line 55
    :cond_6
    move-object/from16 v8, p9

    .line 56
    .line 57
    :goto_5
    and-int/lit16 v9, v1, 0x800

    .line 58
    .line 59
    if-eqz v9, :cond_7

    .line 60
    .line 61
    move-object v9, v4

    .line 62
    goto :goto_6

    .line 63
    :cond_7
    move-object/from16 v9, p11

    .line 64
    .line 65
    :goto_6
    and-int/lit16 v1, v1, 0x1000

    .line 66
    .line 67
    if-eqz v1, :cond_8

    .line 68
    .line 69
    goto :goto_7

    .line 70
    :cond_8
    move-object/from16 v4, p12

    .line 71
    .line 72
    :goto_7
    new-instance v1, LN8/c$b;

    .line 73
    .line 74
    invoke-direct {v1}, LN8/c$b;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object p0, v1, LN8/c$b;->a:Ljava/lang/String;

    .line 78
    .line 79
    iput p1, v1, LN8/c$b;->d:I

    .line 80
    .line 81
    iput-object p2, v1, LN8/c$b;->b:Ljava/lang/String;

    .line 82
    .line 83
    sget-object p0, LN8/c;->Companion:LN8/c$c;

    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-static {p3}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    iput-object p0, v1, LN8/c$b;->c:Ljava/lang/String;

    .line 93
    .line 94
    iput-object v2, v1, LN8/c$b;->i:Ljava/lang/String;

    .line 95
    .line 96
    iput-object v5, v1, LN8/c$b;->h:Ljava/lang/String;

    .line 97
    .line 98
    iput-object v7, v1, LN8/c$b;->n:Ljava/lang/String;

    .line 99
    .line 100
    iput-boolean v3, v1, LN8/c$b;->l:Z

    .line 101
    .line 102
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 103
    .line 104
    .line 105
    move-result-wide p0

    .line 106
    invoke-virtual {v1, p0, p1}, LN8/c$b;->b(J)V

    .line 107
    .line 108
    .line 109
    iput-object v9, v1, LN8/c$b;->j:Ljava/lang/String;

    .line 110
    .line 111
    iput-object v4, v1, LN8/c$b;->k:Ljava/lang/String;

    .line 112
    .line 113
    iput-object v8, v1, LN8/c$b;->o:Ljava/util/Map;

    .line 114
    .line 115
    if-eqz v0, :cond_9

    .line 116
    .line 117
    invoke-virtual {v1}, LN8/c$b;->a()LN8/c;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {v0, p0, v6}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_9
    return-void
.end method

.method public static final d(Lz0/n;)Z
    .locals 5

    .line 1
    const v0, -0x32eec3e

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x34394ad0

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    invoke-static {}, LA/b;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v0, LQb/a;->a:LQb/a;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, LQb/a;->h()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {p0, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    check-cast v0, Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p0}, Lz0/n;->J()V

    .line 55
    .line 56
    .line 57
    sget-object v2, Lq3/c;->a:Lz0/O0;

    .line 58
    .line 59
    invoke-interface {p0, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Landroidx/lifecycle/C;

    .line 64
    .line 65
    const v3, 0x343960d9

    .line 66
    .line 67
    .line 68
    invoke-interface {p0, v3}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p0, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    if-nez v3, :cond_2

    .line 80
    .line 81
    if-ne v4, v1, :cond_3

    .line 82
    .line 83
    :cond_2
    new-instance v4, LRb/D;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-direct {v4, v2, v0, v1}, LRb/D;-><init>(Landroidx/lifecycle/C;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {p0, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    check-cast v4, Loi/p;

    .line 93
    .line 94
    invoke-interface {p0}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    invoke-static {v2, v4, p0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-interface {p0}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    return v0
.end method

.method public static final e(Lz0/n;)Z
    .locals 9

    .line 1
    const v0, -0x41643cc9

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/content/Context;

    .line 14
    .line 15
    const v1, 0x59fd1f5e

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v1}, Lz0/n;->P(I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 32
    .line 33
    if-ne v2, v1, :cond_e

    .line 34
    .line 35
    :cond_0
    sget-object v1, LRb/I;->b:Lai/t;

    .line 36
    .line 37
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ls2/b;

    .line 42
    .line 43
    const-string v2, "context"

    .line 44
    .line 45
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v2, "devicePerformance"

    .line 49
    .line 50
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    const/16 v4, 0x1f

    .line 57
    .line 58
    if-ge v2, v4, :cond_1

    .line 59
    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_1
    const-string v5, "activity"

    .line 63
    .line 64
    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    instance-of v5, v0, Landroid/app/ActivityManager;

    .line 69
    .line 70
    if-eqz v5, :cond_2

    .line 71
    .line 72
    check-cast v0, Landroid/app/ActivityManager;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const/4 v0, 0x0

    .line 76
    :goto_0
    const/4 v5, 0x1

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-ne v6, v5, :cond_3

    .line 84
    .line 85
    sget-object v0, LRb/o;->LOW:LRb/o;

    .line 86
    .line 87
    goto/16 :goto_5

    .line 88
    .line 89
    :cond_3
    invoke-interface {v1}, Ls2/b;->a()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    const/16 v0, 0x21

    .line 96
    .line 97
    if-lt v1, v0, :cond_4

    .line 98
    .line 99
    sget-object v0, LRb/o;->HIGH:LRb/o;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    if-lt v1, v4, :cond_5

    .line 103
    .line 104
    sget-object v0, LRb/o;->MID:LRb/o;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    sget-object v0, LRb/o;->LOW:LRb/o;

    .line 108
    .line 109
    :goto_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_6
    if-nez v0, :cond_7

    .line 114
    .line 115
    sget-object v0, LRb/o;->MID:LRb/o;

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_7
    new-instance v1, Landroid/app/ActivityManager$MemoryInfo;

    .line 119
    .line 120
    invoke-direct {v1}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 124
    .line 125
    .line 126
    iget-wide v0, v1, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 127
    .line 128
    long-to-double v0, v0

    .line 129
    const-wide/high16 v6, 0x41d0000000000000L    # 1.073741824E9

    .line 130
    .line 131
    div-double/2addr v0, v6

    .line 132
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v6}, Ljava/lang/Runtime;->availableProcessors()I

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    const-wide/high16 v7, 0x401a000000000000L    # 6.5

    .line 141
    .line 142
    cmpg-double v7, v0, v7

    .line 143
    .line 144
    if-ltz v7, :cond_b

    .line 145
    .line 146
    const/4 v7, 0x4

    .line 147
    if-gt v6, v7, :cond_8

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    const-wide/high16 v7, 0x4022000000000000L    # 9.0

    .line 151
    .line 152
    cmpg-double v7, v0, v7

    .line 153
    .line 154
    if-ltz v7, :cond_a

    .line 155
    .line 156
    const/4 v7, 0x6

    .line 157
    if-gt v6, v7, :cond_9

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_9
    sget-object v6, LRb/o;->HIGH:LRb/o;

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_a
    :goto_2
    sget-object v6, LRb/o;->MID:LRb/o;

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_b
    :goto_3
    sget-object v6, LRb/o;->LOW:LRb/o;

    .line 167
    .line 168
    :goto_4
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const-string v1, "%.2f"

    .line 181
    .line 182
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    if-lt v2, v4, :cond_c

    .line 186
    .line 187
    invoke-static {}, LJ3/C0;->a()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    invoke-static {}, LJ3/D0;->a()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    :cond_c
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-object v0, v6

    .line 197
    :goto_5
    sget-object v1, LRb/o;->LOW:LRb/o;

    .line 198
    .line 199
    if-ne v0, v1, :cond_d

    .line 200
    .line 201
    move v3, v5

    .line 202
    :cond_d
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 203
    .line 204
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 205
    .line 206
    xor-int/2addr v3, v5

    .line 207
    :goto_6
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-interface {p0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_e
    check-cast v2, Ljava/lang/Boolean;

    .line 215
    .line 216
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    invoke-interface {p0}, Lz0/n;->J()V

    .line 221
    .line 222
    .line 223
    invoke-interface {p0}, Lz0/n;->J()V

    .line 224
    .line 225
    .line 226
    return v0
.end method
