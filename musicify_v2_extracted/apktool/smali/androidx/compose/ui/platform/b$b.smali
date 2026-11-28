.class public final Landroidx/compose/ui/platform/b$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method public static final a(Lw1/y;Ly2/j;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->y:Lw1/K;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lw1/l;

    .line 10
    .line 11
    invoke-static {p0}, Lp1/v;->a(Lw1/y;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_5

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v1, 0x8

    .line 21
    .line 22
    iget v0, v0, Lw1/l;->a:I

    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    sget-object v0, Lw1/p;->y:Lw1/K;

    .line 28
    .line 29
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 30
    .line 31
    invoke-static {p0, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lw1/a;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    new-instance v1, Ly2/j$a;

    .line 40
    .line 41
    const v2, 0x1020046

    .line 42
    .line 43
    .line 44
    iget-object v0, v0, Lw1/a;->a:Ljava/lang/String;

    .line 45
    .line 46
    invoke-direct {v1, v2, v0}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    sget-object v0, Lw1/p;->A:Lw1/K;

    .line 53
    .line 54
    invoke-static {p0, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lw1/a;

    .line 59
    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    new-instance v1, Ly2/j$a;

    .line 63
    .line 64
    const v2, 0x1020047

    .line 65
    .line 66
    .line 67
    iget-object v0, v0, Lw1/a;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {v1, v2, v0}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    sget-object v0, Lw1/p;->z:Lw1/K;

    .line 76
    .line 77
    invoke-static {p0, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lw1/a;

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    new-instance v1, Ly2/j$a;

    .line 86
    .line 87
    const v2, 0x1020048

    .line 88
    .line 89
    .line 90
    iget-object v0, v0, Lw1/a;->a:Ljava/lang/String;

    .line 91
    .line 92
    invoke-direct {v1, v2, v0}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    sget-object v0, Lw1/p;->B:Lw1/K;

    .line 99
    .line 100
    invoke-static {p0, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, Lw1/a;

    .line 105
    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    new-instance v0, Ly2/j$a;

    .line 109
    .line 110
    const v1, 0x1020049

    .line 111
    .line 112
    .line 113
    iget-object p0, p0, Lw1/a;->a:Ljava/lang/String;

    .line 114
    .line 115
    invoke-direct {v0, v1, p0}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0}, Ly2/j;->b(Ly2/j$a;)V

    .line 119
    .line 120
    .line 121
    :cond_5
    :goto_1
    return-void
.end method
