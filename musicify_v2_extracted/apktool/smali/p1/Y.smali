.class public final Lp1/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/view/View;)Lp1/q0;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    move-object v0, p0

    .line 6
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    instance-of v1, v0, Landroid/app/Activity;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    instance-of v1, v0, Landroid/inputmethodservice/InputMethodService;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    instance-of v1, v0, Landroid/app/Application;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    check-cast v0, Landroid/content/ContextWrapper;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_4

    .line 33
    .line 34
    :cond_3
    move-object v0, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_4
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :goto_1
    if-eqz v0, :cond_5

    .line 42
    .line 43
    sget-object p0, LG5/p;->a:LG5/p$a;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object p0, LG5/p$a;->a:LG5/p$a;

    .line 49
    .line 50
    sget-object p0, LG5/p$a;->b:LG5/q;

    .line 51
    .line 52
    const-string v1, "it"

    .line 53
    .line 54
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0, v0}, LG5/p;->a(Landroid/content/Context;)LG5/o;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, LG5/o;->a()Landroid/graphics/Rect;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {p0}, LG5/o;->a()Landroid/graphics/Rect;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    int-to-long v1, v1

    .line 78
    const/16 v3, 0x20

    .line 79
    .line 80
    shl-long/2addr v1, v3

    .line 81
    int-to-long v3, p0

    .line 82
    const-wide v5, 0xffffffffL

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    and-long/2addr v3, v5

    .line 88
    or-long/2addr v1, v3

    .line 89
    invoke-static {v0}, LNj/u0;->b(Landroid/content/Context;)LO1/e;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-static {v1, v2}, LO1/m;->c(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    invoke-interface {p0, v3, v4}, LO1/c;->C(J)J

    .line 98
    .line 99
    .line 100
    move-result-wide v3

    .line 101
    new-instance p0, Lp1/q0;

    .line 102
    .line 103
    invoke-direct {p0, v1, v2, v3, v4}, Lp1/q0;-><init>(JJ)V

    .line 104
    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-static {p0}, LNj/u0;->b(Landroid/content/Context;)LO1/e;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    iget v1, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 120
    .line 121
    int-to-float v1, v1

    .line 122
    iget v0, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 123
    .line 124
    int-to-float v0, v0

    .line 125
    invoke-static {v1, v0}, LEi/k0;->b(FF)J

    .line 126
    .line 127
    .line 128
    move-result-wide v0

    .line 129
    invoke-interface {p0, v0, v1}, LO1/c;->U1(J)J

    .line 130
    .line 131
    .line 132
    move-result-wide v2

    .line 133
    invoke-static {v2, v3}, LO1/m;->b(J)J

    .line 134
    .line 135
    .line 136
    move-result-wide v2

    .line 137
    new-instance p0, Lp1/q0;

    .line 138
    .line 139
    invoke-direct {p0, v2, v3, v0, v1}, Lp1/q0;-><init>(JJ)V

    .line 140
    .line 141
    .line 142
    return-object p0
.end method
