.class public final synthetic Lcom/apple/android/music/player2/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/player2/N;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/player2/N;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/player2/N;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/player2/N;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LU1/s;

    .line 2
    .line 3
    const-string v0, "$this$ConstraintSet"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LU1/g;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/player2/N;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v0, v1}, LU1/g;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LU1/g;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/player2/N;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v1, v2}, LU1/g;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LU1/g;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/player2/N;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {v2, v3}, LU1/g;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget p0, p0, Lcom/apple/android/music/player2/N;->d:F

    .line 30
    .line 31
    invoke-virtual {p1, p0}, LU1/j;->f(F)LU1/j$b;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p1, p0}, LU1/j;->d(F)LU1/j$b;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v4, LU1/f;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, LU1/j;->b(LU1/D;)LY1/f;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    iget-object v6, v0, LU1/g;->c:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-direct {v4, v6, v5}, LU1/f;-><init>(Ljava/lang/Object;LY1/f;)V

    .line 48
    .line 49
    .line 50
    iget-object v5, v4, LU1/f;->e:LU1/i;

    .line 51
    .line 52
    iget-object v6, v2, LU1/g;->g:LU1/j$a;

    .line 53
    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x6

    .line 56
    invoke-static {v5, v6, v7, v8}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 57
    .line 58
    .line 59
    iget-object v5, v4, LU1/f;->c:LU1/g;

    .line 60
    .line 61
    iget-object v5, v5, LU1/g;->g:LU1/j$a;

    .line 62
    .line 63
    iget-object v9, v4, LU1/f;->g:LU1/i;

    .line 64
    .line 65
    invoke-static {v9, v5, v7, v8}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 66
    .line 67
    .line 68
    iget-object v5, v4, LU1/f;->d:LU1/t;

    .line 69
    .line 70
    invoke-static {v5, v3, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 71
    .line 72
    .line 73
    iget-object v4, v4, LU1/f;->f:LU1/t;

    .line 74
    .line 75
    iget-object v5, v1, LU1/g;->d:LU1/j$b;

    .line 76
    .line 77
    invoke-static {v4, v5, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 78
    .line 79
    .line 80
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    new-instance v4, LU1/f;

    .line 83
    .line 84
    invoke-virtual {p1, v1}, LU1/j;->b(LU1/D;)LY1/f;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    iget-object v9, v1, LU1/g;->c:Ljava/lang/Object;

    .line 89
    .line 90
    invoke-direct {v4, v9, v5}, LU1/f;-><init>(Ljava/lang/Object;LY1/f;)V

    .line 91
    .line 92
    .line 93
    iget-object v5, v4, LU1/f;->e:LU1/i;

    .line 94
    .line 95
    invoke-static {v5, v6, v7, v8}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 96
    .line 97
    .line 98
    iget-object v5, v4, LU1/f;->c:LU1/g;

    .line 99
    .line 100
    iget-object v5, v5, LU1/g;->g:LU1/j$a;

    .line 101
    .line 102
    iget-object v6, v4, LU1/f;->g:LU1/i;

    .line 103
    .line 104
    invoke-static {v6, v5, v7, v8}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 105
    .line 106
    .line 107
    iget-object v5, v4, LU1/f;->d:LU1/t;

    .line 108
    .line 109
    iget-object v6, v0, LU1/g;->f:LU1/j$b;

    .line 110
    .line 111
    invoke-static {v5, v6, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 112
    .line 113
    .line 114
    iget-object v4, v4, LU1/f;->f:LU1/t;

    .line 115
    .line 116
    invoke-static {v4, p0, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 117
    .line 118
    .line 119
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    new-instance v4, LU1/f;

    .line 122
    .line 123
    invoke-virtual {p1, v2}, LU1/j;->b(LU1/D;)LY1/f;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iget-object v2, v2, LU1/g;->c:Ljava/lang/Object;

    .line 128
    .line 129
    invoke-direct {v4, v2, v5}, LU1/f;-><init>(Ljava/lang/Object;LY1/f;)V

    .line 130
    .line 131
    .line 132
    iget-object v2, v4, LU1/f;->c:LU1/g;

    .line 133
    .line 134
    iget-object v2, v2, LU1/g;->e:LU1/j$a;

    .line 135
    .line 136
    iget-object v5, v4, LU1/f;->e:LU1/i;

    .line 137
    .line 138
    invoke-static {v5, v2, v7, v8}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 139
    .line 140
    .line 141
    iget-object v2, v4, LU1/f;->g:LU1/i;

    .line 142
    .line 143
    iget-object v5, v0, LU1/g;->e:LU1/j$a;

    .line 144
    .line 145
    invoke-static {v2, v5, v7, v8}, LU1/z;->b(LU1/z;LU1/j$a;FI)V

    .line 146
    .line 147
    .line 148
    iget-object v2, v4, LU1/f;->d:LU1/t;

    .line 149
    .line 150
    invoke-static {v2, v3, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 151
    .line 152
    .line 153
    iget-object v2, v4, LU1/f;->f:LU1/t;

    .line 154
    .line 155
    invoke-static {v2, p0, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 156
    .line 157
    .line 158
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    const/4 v2, 0x2

    .line 161
    new-array v2, v2, [LU1/D;

    .line 162
    .line 163
    const/4 v4, 0x0

    .line 164
    aput-object v0, v2, v4

    .line 165
    .line 166
    const/4 v0, 0x1

    .line 167
    aput-object v1, v2, v0

    .line 168
    .line 169
    sget-object v0, LU1/d;->d:LU1/d;

    .line 170
    .line 171
    invoke-virtual {p1, v2, v0}, LU1/j;->i([LU1/D;LU1/d;)LU1/A;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {p1, v0}, LU1/j;->b(LU1/D;)LY1/f;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    new-instance v0, LU1/g;

    .line 180
    .line 181
    const-string v1, "parent"

    .line 182
    .line 183
    invoke-direct {v0, v1}, LU1/g;-><init>(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    new-instance v0, LU1/e;

    .line 187
    .line 188
    const/4 v1, -0x2

    .line 189
    invoke-direct {v0, p1, v1}, LU1/b;-><init>(LY1/f;I)V

    .line 190
    .line 191
    .line 192
    new-instance v1, LU1/e;

    .line 193
    .line 194
    const/4 v2, -0x1

    .line 195
    invoke-direct {v1, p1, v2}, LU1/b;-><init>(LY1/f;I)V

    .line 196
    .line 197
    .line 198
    invoke-static {v0, v3, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 199
    .line 200
    .line 201
    invoke-static {v1, p0, v7, v8}, LU1/I;->a(LU1/I;LU1/j$b;FI)V

    .line 202
    .line 203
    .line 204
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0
.end method
