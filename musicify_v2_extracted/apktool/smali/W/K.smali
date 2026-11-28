.class public final LW/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ltg/a;


# static fields
.field public static final synthetic a:I


# direct methods
.method public constructor <init>(Ltj/c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    const/4 v1, 0x3

    .line 10
    invoke-direct {p0, v1, p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final b(LW/L;Ljava/lang/Object;ILjava/lang/Object;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, 0x55d242fd

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p5

    .line 18
    invoke-virtual {p4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    invoke-virtual {p4, p2}, Lz0/q;->e(I)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    const/16 v1, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v1, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v1

    .line 42
    invoke-virtual {p4, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    const/16 v1, 0x800

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v1, 0x400

    .line 52
    .line 53
    :goto_3
    or-int/2addr v0, v1

    .line 54
    and-int/lit16 v1, v0, 0x493

    .line 55
    .line 56
    const/16 v2, 0x492

    .line 57
    .line 58
    const/4 v3, 0x1

    .line 59
    if-eq v1, v2, :cond_4

    .line 60
    .line 61
    move v1, v3

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    const/4 v1, 0x0

    .line 64
    :goto_4
    and-int/2addr v0, v3

    .line 65
    invoke-virtual {p4, v0, v1}, Lz0/q;->s(IZ)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    move-object v0, p1

    .line 72
    check-cast v0, LL0/f;

    .line 73
    .line 74
    new-instance v1, LW/I;

    .line 75
    .line 76
    invoke-direct {v1, p2, p0, p3}, LW/I;-><init>(ILW/L;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const v2, 0x3a785bde

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v3, v1, p4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const/16 v2, 0x30

    .line 87
    .line 88
    invoke-interface {v0, p3, v1, p4, v2}, LL0/f;->e(Ljava/lang/Object;LH0/h;Lz0/n;I)V

    .line 89
    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 93
    .line 94
    .line 95
    :goto_5
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 96
    .line 97
    .line 98
    move-result-object p4

    .line 99
    if-eqz p4, :cond_6

    .line 100
    .line 101
    new-instance v0, LW/J;

    .line 102
    .line 103
    move-object v1, p0

    .line 104
    move-object v2, p1

    .line 105
    move v3, p2

    .line 106
    move-object v4, p3

    .line 107
    move v5, p5

    .line 108
    invoke-direct/range {v0 .. v5}, LW/J;-><init>(LW/L;Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 109
    .line 110
    .line 111
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 112
    .line 113
    :cond_6
    return-void
.end method

.method public static c(J)B
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    shr-long v0, p0, v0

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    const-string v1, "out of range: %s"

    .line 15
    .line 16
    invoke-static {v0, v1, p0, p1}, LF3/m;->o(ZLjava/lang/String;J)V

    .line 17
    .line 18
    .line 19
    long-to-int p0, p0

    .line 20
    int-to-byte p0, p0

    .line 21
    return p0
.end method

.method public static final d(Landroid/view/View;)Lk5/e;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :goto_0
    const/4 v0, 0x0

    .line 7
    if-eqz p0, :cond_3

    .line 8
    .line 9
    const v1, 0x7f0a0b61

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    instance-of v2, v1, Lk5/e;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    check-cast v1, Lk5/e;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    move-object v1, v0

    .line 24
    :goto_1
    if-eqz v1, :cond_1

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_1
    invoke-static {p0}, LN5/b0;->f(Landroid/view/View;)Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    instance-of v1, p0, Landroid/view/View;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    check-cast p0, Landroid/view/View;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-object p0, v0

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    return-object v0
.end method

.method public static e(ILandroid/content/Context;Z)I
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const/4 p2, 0x2

    .line 4
    if-ne p0, p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const p1, 0x7f0b0021

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static final f(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Ljava/lang/Character;->isISOControl(I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static final g(Li/e;Loi/l;Lz0/n;)Lf/j;
    .locals 13

    .line 1
    invoke-static {p0, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    const/4 p1, 0x0

    .line 10
    new-array v7, p1, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    sget-object v9, Lf/c;->a:Lf/c;

    .line 14
    .line 15
    const/16 v11, 0xc00

    .line 16
    .line 17
    const/4 v12, 0x6

    .line 18
    move-object v10, p2

    .line 19
    invoke-static/range {v7 .. v12}, LL0/d;->c([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;II)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    move-object v4, p1

    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    sget-object p1, Lf/h;->a:Lz0/T;

    .line 27
    .line 28
    invoke-interface {v10, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lh/i;

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    const p1, 0x3bff58db

    .line 37
    .line 38
    .line 39
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 43
    .line 44
    invoke-interface {v10, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/content/Context;

    .line 49
    .line 50
    :goto_0
    instance-of p2, p1, Landroid/content/ContextWrapper;

    .line 51
    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    instance-of p2, p1, Lh/i;

    .line 55
    .line 56
    if-eqz p2, :cond_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    check-cast p1, Landroid/content/ContextWrapper;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/4 p1, 0x0

    .line 67
    :goto_1
    check-cast p1, Lh/i;

    .line 68
    .line 69
    :goto_2
    invoke-interface {v10}, Lz0/n;->J()V

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_2
    const p2, 0x3bff5577

    .line 74
    .line 75
    .line 76
    invoke-interface {v10, p2}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :goto_3
    if-eqz p1, :cond_7

    .line 81
    .line 82
    invoke-interface {p1}, Lh/i;->e()Lh/e;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    if-ne p1, p2, :cond_3

    .line 93
    .line 94
    new-instance p1, Lf/a;

    .line 95
    .line 96
    invoke-direct {p1}, Lf/a;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-interface {v10, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    move-object v2, p1

    .line 103
    check-cast v2, Lf/a;

    .line 104
    .line 105
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-ne p1, p2, :cond_4

    .line 110
    .line 111
    new-instance p1, Lf/j;

    .line 112
    .line 113
    invoke-direct {p1, v2, v0}, Lf/j;-><init>(Lf/a;Lz0/t0;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v10, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_4
    check-cast p1, Lf/j;

    .line 120
    .line 121
    invoke-interface {v10, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    or-int/2addr v0, v1

    .line 130
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    or-int/2addr v0, v1

    .line 135
    invoke-interface {v10, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    or-int/2addr v0, v1

    .line 140
    invoke-interface {v10, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    or-int/2addr v0, v1

    .line 145
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-nez v0, :cond_6

    .line 150
    .line 151
    if-ne v1, p2, :cond_5

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_5
    move-object v5, p0

    .line 155
    goto :goto_5

    .line 156
    :cond_6
    :goto_4
    new-instance v1, Lf/b;

    .line 157
    .line 158
    move-object v5, p0

    .line 159
    invoke-direct/range {v1 .. v6}, Lf/b;-><init>(Lf/a;Lh/e;Ljava/lang/String;Li/e;Lz0/t0;)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v10, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :goto_5
    check-cast v1, Loi/l;

    .line 166
    .line 167
    invoke-static {v3, v4, v5, v1, v10}, Lz0/V;->b(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    return-object p1

    .line 171
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    const-string p1, "No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner"

    .line 174
    .line 175
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p0
.end method

.method public static final h(Landroid/view/View;Lk5/e;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a0b61

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p0, "FirebaseCrashlytics"

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method
