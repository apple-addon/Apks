.class public final LHd/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Landroid/content/Context;


# virtual methods
.method public final a()LHd/n;
    .locals 12

    .line 1
    iget-object p0, p0, LHd/m;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, LHd/n;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v1, LHd/q$a;->a:LHd/q;

    .line 11
    .line 12
    invoke-static {v1}, LJd/a;->a(LJd/b;)LZh/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, v0, LHd/n;->a:LZh/a;

    .line 17
    .line 18
    new-instance v1, LJd/c;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LJd/c;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, LHd/n;->b:LJd/c;

    .line 24
    .line 25
    new-instance p0, LId/j;

    .line 26
    .line 27
    invoke-direct {p0, v1}, LId/j;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, LId/l;

    .line 31
    .line 32
    invoke-direct {v2, v1, p0}, LId/l;-><init>(LJd/c;LId/j;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2}, LJd/a;->a(LJd/b;)LZh/a;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iput-object p0, v0, LHd/n;->c:LZh/a;

    .line 40
    .line 41
    iget-object p0, v0, LHd/n;->b:LJd/c;

    .line 42
    .line 43
    new-instance v1, Lsa/d;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lsa/d;-><init>(LJd/c;)V

    .line 46
    .line 47
    .line 48
    iput-object v1, v0, LHd/n;->d:Lsa/d;

    .line 49
    .line 50
    new-instance v1, LB5/c;

    .line 51
    .line 52
    const/4 v2, 0x2

    .line 53
    invoke-direct {v1, p0, v2}, LB5/c;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-static {v1}, LJd/a;->a(LJd/b;)LZh/a;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    iget-object v1, v0, LHd/n;->d:Lsa/d;

    .line 61
    .line 62
    new-instance v2, LOd/n;

    .line 63
    .line 64
    invoke-direct {v2, v1, p0}, LOd/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v2}, LJd/a;->a(LJd/b;)LZh/a;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    iput-object v6, v0, LHd/n;->e:LZh/a;

    .line 72
    .line 73
    new-instance p0, LEi/N;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, LHd/n;->b:LJd/c;

    .line 79
    .line 80
    new-instance v7, LEi/S;

    .line 81
    .line 82
    const/4 v2, 0x1

    .line 83
    invoke-direct {v7, v1, v6, p0, v2}, LEi/S;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    iget-object v4, v0, LHd/n;->a:LZh/a;

    .line 87
    .line 88
    iget-object v5, v0, LHd/n;->c:LZh/a;

    .line 89
    .line 90
    new-instance v3, LMd/d;

    .line 91
    .line 92
    move-object v8, v6

    .line 93
    move-object v11, v7

    .line 94
    move-object v7, v6

    .line 95
    move-object v6, v11

    .line 96
    invoke-direct/range {v3 .. v8}, LMd/d;-><init>(LZh/a;LZh/a;LEi/S;LZh/a;LZh/a;)V

    .line 97
    .line 98
    .line 99
    move-object p0, v7

    .line 100
    move-object v7, v6

    .line 101
    move-object v6, p0

    .line 102
    move-object p0, v3

    .line 103
    new-instance v3, LNd/m;

    .line 104
    .line 105
    move-object v9, v6

    .line 106
    move-object v10, v6

    .line 107
    move-object v8, v4

    .line 108
    move-object v4, v1

    .line 109
    invoke-direct/range {v3 .. v10}, LNd/m;-><init>(LJd/c;LZh/a;LZh/a;LEi/S;LZh/a;LZh/a;LZh/a;)V

    .line 110
    .line 111
    .line 112
    move-object v4, v8

    .line 113
    new-instance v1, LNd/p;

    .line 114
    .line 115
    invoke-direct {v1, v4, v6, v7, v6}, LNd/p;-><init>(LZh/a;LZh/a;LEi/S;LZh/a;)V

    .line 116
    .line 117
    .line 118
    new-instance v2, LHd/z;

    .line 119
    .line 120
    invoke-direct {v2, p0, v3, v1}, LHd/z;-><init>(LMd/d;LNd/m;LNd/p;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v2}, LJd/a;->a(LJd/b;)LZh/a;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    iput-object p0, v0, LHd/n;->f:LZh/a;

    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 131
    .line 132
    new-instance v0, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-class v1, Landroid/content/Context;

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v1, " must be set"

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw p0
.end method
