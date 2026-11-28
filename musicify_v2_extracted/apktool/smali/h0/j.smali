.class public final Lh0/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lo1/j;)Le0/c;
    .locals 13

    .line 1
    new-instance v2, Ld0/a;

    .line 2
    .line 3
    invoke-direct {v2}, Ld0/a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh0/j$a;

    .line 7
    .line 8
    const-string v5, "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V"

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v1, 0x1

    .line 12
    const-class v3, Ld0/a;

    .line 13
    .line 14
    const-string v4, "addFilter"

    .line 15
    .line 16
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    new-instance v1, LK/F;

    .line 20
    .line 21
    const/4 v3, 0x5

    .line 22
    invoke-direct {v1, v2, v3}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    sget-object v3, Lh0/e;->a:Lh0/e;

    .line 26
    .line 27
    new-instance v4, LQ7/j;

    .line 28
    .line 29
    const/4 v5, 0x3

    .line 30
    invoke-direct {v4, v1, v5, v0}, LQ7/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0, v3, v4}, LR6/b;->i(Lo1/j;Ljava/lang/Object;Loi/l;)V

    .line 34
    .line 35
    .line 36
    new-instance p0, LF/H;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-direct {p0, v0}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, v2, Ld0/a;->a:LF/H;

    .line 43
    .line 44
    iget-object v3, v1, LF/P;->a:[Ljava/lang/Object;

    .line 45
    .line 46
    iget v1, v1, LF/P;->b:I

    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    const/4 v5, 0x0

    .line 50
    move-object v8, v0

    .line 51
    move v7, v4

    .line 52
    move v6, v5

    .line 53
    :goto_0
    sget-object v9, Le0/f;->b:Le0/f;

    .line 54
    .line 55
    if-ge v6, v1, :cond_6

    .line 56
    .line 57
    aget-object v10, v3, v6

    .line 58
    .line 59
    check-cast v10, Le0/b;

    .line 60
    .line 61
    if-eqz v7, :cond_0

    .line 62
    .line 63
    if-eq v10, v9, :cond_5

    .line 64
    .line 65
    :cond_0
    if-ne v10, v9, :cond_1

    .line 66
    .line 67
    if-ne v8, v9, :cond_1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_1
    if-ne v10, v9, :cond_2

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_2
    iget-object v7, v2, Ld0/a;->b:LF/H;

    .line 74
    .line 75
    iget-object v9, v7, LF/P;->a:[Ljava/lang/Object;

    .line 76
    .line 77
    iget v7, v7, LF/P;->b:I

    .line 78
    .line 79
    move v11, v5

    .line 80
    :goto_1
    if-ge v11, v7, :cond_4

    .line 81
    .line 82
    aget-object v12, v9, v11

    .line 83
    .line 84
    check-cast v12, Loi/l;

    .line 85
    .line 86
    invoke-interface {v12, v10}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v12

    .line 90
    check-cast v12, Ljava/lang/Boolean;

    .line 91
    .line 92
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 93
    .line 94
    .line 95
    move-result v12

    .line 96
    if-nez v12, :cond_3

    .line 97
    .line 98
    :goto_2
    move v7, v5

    .line 99
    goto :goto_4

    .line 100
    :cond_3
    add-int/lit8 v11, v11, 0x1

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    :goto_3
    invoke-virtual {p0, v10}, LF/H;->g(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    move v7, v5

    .line 107
    move-object v8, v10

    .line 108
    :cond_5
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_6
    invoke-virtual {p0}, LF/P;->d()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_7

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_7
    iget-object v0, p0, LF/P;->a:[Ljava/lang/Object;

    .line 119
    .line 120
    iget v1, p0, LF/P;->b:I

    .line 121
    .line 122
    sub-int/2addr v1, v4

    .line 123
    aget-object v0, v0, v1

    .line 124
    .line 125
    :goto_5
    check-cast v0, Le0/b;

    .line 126
    .line 127
    if-ne v0, v9, :cond_8

    .line 128
    .line 129
    iget v0, p0, LF/P;->b:I

    .line 130
    .line 131
    sub-int/2addr v0, v4

    .line 132
    invoke-virtual {p0, v0}, LF/H;->l(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    :cond_8
    new-instance v0, Le0/c;

    .line 136
    .line 137
    iget-object v1, p0, LF/H;->c:LF/H$b;

    .line 138
    .line 139
    if-eqz v1, :cond_9

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_9
    new-instance v1, LF/H$b;

    .line 143
    .line 144
    invoke-direct {v1, p0}, LF/H$b;-><init>(LF/H;)V

    .line 145
    .line 146
    .line 147
    iput-object v1, p0, LF/H;->c:LF/H$b;

    .line 148
    .line 149
    :goto_6
    invoke-direct {v0, v1}, Le0/c;-><init>(Ljava/util/List;)V

    .line 150
    .line 151
    .line 152
    return-object v0
.end method
