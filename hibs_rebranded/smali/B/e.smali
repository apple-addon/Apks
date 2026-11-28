.class public LB/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB/e$b;,
        LB/e$e;,
        LB/e$d;,
        LB/e$c;
    }
.end annotation


# static fields
.field public static final e:I = -0x1

.field public static final f:I = 0x0

.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:Ljava/lang/Integer;


# instance fields
.field public a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "LB/d;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "LB/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LB/a;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, LB/e;->i:Ljava/lang/Integer;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LB/e;->a:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LB/e;->b:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, LB/a;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LB/a;-><init>(LB/e;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LB/e;->c:LB/a;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput v1, p0, LB/e;->d:I

    .line 27
    .line 28
    iget-object v1, p0, LB/e;->a:Ljava/util/HashMap;

    .line 29
    .line 30
    sget-object v2, LB/e;->i:Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public a(LD/f;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, LD/n;->y1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LB/e;->c:LB/a;

    .line 5
    .line 6
    invoke-virtual {v0}, LB/a;->A()LB/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, p0, p1, v1}, LB/b;->i(LB/e;LD/e;I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LB/e;->c:LB/a;

    .line 15
    .line 16
    invoke-virtual {v0}, LB/a;->v()LB/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, p0, p1, v1}, LB/b;->i(LB/e;LD/e;I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LB/e;->b:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, LB/e;->b:Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, LB/c;

    .line 51
    .line 52
    invoke-virtual {v2}, LB/c;->c()LD/j;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    iget-object v3, p0, LB/e;->a:Ljava/util/HashMap;

    .line 59
    .line 60
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, LB/d;

    .line 65
    .line 66
    if-nez v3, :cond_1

    .line 67
    .line 68
    invoke-virtual {p0, v1}, LB/e;->e(Ljava/lang/Object;)LB/a;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    :cond_1
    invoke-interface {v3, v2}, LB/d;->c(LD/e;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    iget-object v0, p0, LB/e;->a:Ljava/util/HashMap;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v2, p0, LB/e;->a:Ljava/util/HashMap;

    .line 97
    .line 98
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, LB/d;

    .line 103
    .line 104
    iget-object v2, p0, LB/e;->c:LB/a;

    .line 105
    .line 106
    if-eq v1, v2, :cond_4

    .line 107
    .line 108
    invoke-interface {v1}, LB/d;->a()LD/e;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    const/4 v3, 0x0

    .line 113
    invoke-virtual {v2, v3}, LD/e;->c1(LD/e;)V

    .line 114
    .line 115
    .line 116
    instance-of v3, v1, LC/e;

    .line 117
    .line 118
    if-eqz v3, :cond_3

    .line 119
    .line 120
    invoke-interface {v1}, LB/d;->apply()V

    .line 121
    .line 122
    .line 123
    :cond_3
    invoke-virtual {p1, v2}, LD/n;->c(LD/e;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    invoke-interface {v1, p1}, LB/d;->c(LD/e;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_5
    iget-object p1, p0, LB/e;->b:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    :cond_6
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    iget-object v1, p0, LB/e;->b:Ljava/util/HashMap;

    .line 152
    .line 153
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, LB/c;

    .line 158
    .line 159
    invoke-virtual {v0}, LB/c;->c()LD/j;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    if-eqz v1, :cond_6

    .line 164
    .line 165
    iget-object v1, v0, LB/c;->c:Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_7

    .line 176
    .line 177
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    iget-object v3, p0, LB/e;->a:Ljava/util/HashMap;

    .line 182
    .line 183
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    check-cast v2, LB/d;

    .line 188
    .line 189
    invoke-virtual {v0}, LB/c;->c()LD/j;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-interface {v2}, LB/d;->a()LD/e;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    invoke-virtual {v3, v2}, LD/j;->c(LD/e;)V

    .line 198
    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_7
    invoke-virtual {v0}, LB/c;->b()V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_8
    iget-object p1, p0, LB/e;->a:Ljava/util/HashMap;

    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_9

    .line 220
    .line 221
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    iget-object v1, p0, LB/e;->a:Ljava/util/HashMap;

    .line 226
    .line 227
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    check-cast v0, LB/d;

    .line 232
    .line 233
    invoke-interface {v0}, LB/d;->apply()V

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_9
    return-void
.end method

.method public b(Ljava/lang/Object;LB/e$d;)LC/c;
    .locals 1

    .line 1
    sget-object v0, LB/e$e;->e:LB/e$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LB/e;->l(Ljava/lang/Object;LB/e$e;)LB/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LC/c;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LC/c;->h(LB/e$d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public varargs c([Ljava/lang/Object;)LC/a;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LB/e$e;->c:LB/e$e;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LB/e;->l(Ljava/lang/Object;LB/e$e;)LB/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LC/a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LB/c;->a([Ljava/lang/Object;)LB/c;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public varargs d([Ljava/lang/Object;)LC/b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LB/e$e;->d:LB/e$e;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LB/e;->l(Ljava/lang/Object;LB/e$e;)LB/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LC/b;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LB/c;->a([Ljava/lang/Object;)LB/c;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public e(Ljava/lang/Object;)LB/a;
    .locals 2

    .line 1
    iget-object v0, p0, LB/e;->a:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LB/d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LB/e;->g(Ljava/lang/Object;)LB/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LB/e;->a:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, p1}, LB/d;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    instance-of p1, v0, LB/a;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    check-cast v0, LB/a;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public f(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Float;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public g(Ljava/lang/Object;)LB/a;
    .locals 0

    .line 1
    new-instance p1, LB/a;

    .line 2
    .line 3
    invoke-direct {p1, p0}, LB/a;-><init>(LB/e;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public final h()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "__HELPER_KEY_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, LB/e;->d:I

    .line 12
    .line 13
    add-int/lit8 v2, v1, 0x1

    .line 14
    .line 15
    iput v2, p0, LB/e;->d:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "__"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public i()V
    .locals 3

    .line 1
    iget-object v0, p0, LB/e;->a:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v1}, LB/e;->e(Ljava/lang/Object;)LB/a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, v1}, LB/a;->P(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public j(Ljava/lang/Object;I)LC/e;
    .locals 1

    .line 1
    iget-object v0, p0, LB/e;->a:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LB/d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LC/e;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LC/e;-><init>(LB/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p2}, LC/e;->g(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, LC/e;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, LB/e;->a:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    check-cast v0, LC/e;

    .line 28
    .line 29
    return-object v0
.end method

.method public k(LB/b;)LB/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LB/e;->r(LB/b;)LB/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l(Ljava/lang/Object;LB/e$e;)LB/c;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LB/e;->h()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    iget-object v0, p0, LB/e;->b:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LB/c;

    .line 14
    .line 15
    if-nez v0, :cond_6

    .line 16
    .line 17
    sget-object v0, LB/e$a;->a:[I

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    aget v0, v0, v1

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    if-eq v0, v1, :cond_5

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    if-eq v0, v1, :cond_4

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    if-eq v0, v1, :cond_3

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    if-eq v0, v1, :cond_2

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    if-eq v0, v1, :cond_1

    .line 39
    .line 40
    new-instance v0, LB/c;

    .line 41
    .line 42
    invoke-direct {v0, p0, p2}, LB/c;-><init>(LB/e;LB/e$e;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p2, LC/c;

    .line 47
    .line 48
    invoke-direct {p2, p0}, LC/c;-><init>(LB/e;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    move-object v0, p2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    new-instance p2, LC/b;

    .line 54
    .line 55
    invoke-direct {p2, p0}, LC/b;-><init>(LB/e;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    new-instance p2, LC/a;

    .line 60
    .line 61
    invoke-direct {p2, p0}, LC/a;-><init>(LB/e;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    new-instance p2, LC/g;

    .line 66
    .line 67
    invoke-direct {p2, p0}, LC/g;-><init>(LB/e;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_5
    new-instance p2, LC/f;

    .line 72
    .line 73
    invoke-direct {p2, p0}, LC/f;-><init>(LB/e;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :goto_1
    iget-object p2, p0, LB/e;->b:Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :cond_6
    return-object v0
.end method

.method public varargs m([Ljava/lang/Object;)LC/f;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LB/e$e;->a:LB/e$e;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LB/e;->l(Ljava/lang/Object;LB/e$e;)LB/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LC/f;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LB/c;->a([Ljava/lang/Object;)LB/c;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public n(Ljava/lang/Object;)LC/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LB/e;->j(Ljava/lang/Object;I)LC/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public o(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LB/e;->e(Ljava/lang/Object;)LB/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, LB/a;->P(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public p(Ljava/lang/Object;)LB/d;
    .locals 1

    .line 1
    iget-object v0, p0, LB/e;->a:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LB/d;

    .line 8
    .line 9
    return-object p1
.end method

.method public q()V
    .locals 1

    .line 1
    iget-object v0, p0, LB/e;->b:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r(LB/b;)LB/e;
    .locals 1

    .line 1
    iget-object v0, p0, LB/e;->c:LB/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LB/a;->M(LB/b;)LB/a;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public s(LB/b;)LB/e;
    .locals 1

    .line 1
    iget-object v0, p0, LB/e;->c:LB/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LB/a;->Q(LB/b;)LB/a;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public varargs t([Ljava/lang/Object;)LC/g;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LB/e$e;->b:LB/e$e;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LB/e;->l(Ljava/lang/Object;LB/e$e;)LB/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LC/g;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LB/c;->a([Ljava/lang/Object;)LB/c;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public u(Ljava/lang/Object;)LC/e;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LB/e;->j(Ljava/lang/Object;I)LC/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public v(LB/b;)LB/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LB/e;->s(LB/b;)LB/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
