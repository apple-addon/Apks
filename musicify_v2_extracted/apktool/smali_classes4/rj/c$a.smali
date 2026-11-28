.class public final Lrj/c$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lrj/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Ldj/c;Ltj/c;LEi/D;Ljava/io/InputStream;)Lrj/c;
    .locals 10

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "module"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    sget-object v0, LZi/a;->f:LZi/a;

    .line 12
    .line 13
    invoke-static {p3}, LZi/a$a;->a(Ljava/io/InputStream;)LZi/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "ourVersion"

    .line 18
    .line 19
    sget-object v2, LZi/a;->f:LZi/a;

    .line 20
    .line 21
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget v1, v0, Laj/a;->c:I

    .line 25
    .line 26
    iget v3, v2, Laj/a;->c:I

    .line 27
    .line 28
    iget v4, v2, Laj/a;->b:I

    .line 29
    .line 30
    iget v5, v0, Laj/a;->b:I

    .line 31
    .line 32
    if-nez v5, :cond_0

    .line 33
    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    if-ne v1, v3, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    if-ne v5, v4, :cond_1

    .line 40
    .line 41
    if-gt v1, v3, :cond_1

    .line 42
    .line 43
    :goto_0
    new-instance v1, Lej/f;

    .line 44
    .line 45
    invoke-direct {v1}, Lej/f;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, LZi/b;->a(Lej/f;)V

    .line 49
    .line 50
    .line 51
    sget-object v3, LYi/l;->l:LYi/l$a;

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    new-instance v4, Lej/d;

    .line 57
    .line 58
    invoke-direct {v4, p3}, Lej/d;-><init>(Ljava/io/InputStream;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v3, v4, v1}, Lej/r;->a(Lej/d;Lej/f;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lej/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    :try_start_1
    invoke-virtual {v4, v3}, Lej/d;->a(I)V
    :try_end_1
    .catch Lej/j; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    .line 71
    :try_start_2
    invoke-static {v1}, Lej/b;->b(Lej/p;)V

    .line 72
    .line 73
    .line 74
    check-cast v1, LYi/l;

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catch_0
    move-exception v0

    .line 78
    move-object p0, v0

    .line 79
    iput-object v1, p0, Lej/j;->a:Lej/p;

    .line 80
    .line 81
    throw p0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    move-object p0, v0

    .line 84
    goto :goto_2

    .line 85
    :cond_1
    const/4 v1, 0x0

    .line 86
    :goto_1
    new-instance v3, Lkotlin/Pair;

    .line 87
    .line 88
    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    .line 90
    .line 91
    invoke-interface {p3}, Ljava/io/Closeable;->close()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    move-object v8, p3

    .line 99
    check-cast v8, LYi/l;

    .line 100
    .line 101
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    move-object v9, p3

    .line 106
    check-cast v9, LZi/a;

    .line 107
    .line 108
    if-eqz v8, :cond_2

    .line 109
    .line 110
    new-instance v4, Lrj/c;

    .line 111
    .line 112
    move-object v5, p0

    .line 113
    move-object v6, p1

    .line 114
    move-object v7, p2

    .line 115
    invoke-direct/range {v4 .. v9}, Lqj/p;-><init>(Ldj/c;Ltj/c;LEi/D;LYi/l;LZi/a;)V

    .line 116
    .line 117
    .line 118
    return-object v4

    .line 119
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 120
    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string p2, "Kotlin built-in definition format version is not supported: expected "

    .line 124
    .line 125
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string p2, ", actual "

    .line 132
    .line 133
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string p2, ". Please update Kotlin"

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :goto_2
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 153
    :catchall_1
    move-exception v0

    .line 154
    move-object p1, v0

    .line 155
    invoke-static {p3, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 156
    .line 157
    .line 158
    throw p1
.end method
