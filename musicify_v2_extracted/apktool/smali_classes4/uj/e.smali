.class public final Luj/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luj/e$a;
    }
.end annotation


# static fields
.field public static final a:Luj/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Luj/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luj/e;->a:Luj/e;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(Lvj/b;Lxj/g;)Z
    .locals 2

    .line 1
    invoke-interface {p0, p1}, Lxj/m;->k(Lxj/g;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    instance-of v0, p1, Lxj/c;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    check-cast p1, Lxj/c;

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lxj/m;->i0(Lxj/c;)Lvj/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p0, p1}, Lxj/m;->t(Lhj/b;)Luj/d0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p0, p1}, Lxj/m;->G(Lxj/j;)Luj/o0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-interface {p0, p1}, Lxj/m;->U(Lxj/f;)Luj/H;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p0, p1}, Lxj/m;->k(Lxj/g;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-ne p0, v1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 41
    return p0

    .line 42
    :cond_2
    :goto_1
    return v1
.end method

.method public static final b(Lvj/b;Luj/X;Lxj/g;Lxj/g;Z)Z
    .locals 3

    .line 1
    invoke-interface {p0, p2}, Lxj/m;->i(Lxj/g;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/lang/Iterable;

    .line 6
    .line 7
    instance-of v0, p2, Ljava/util/Collection;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p2

    .line 12
    check-cast v0, Ljava/util/Collection;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lxj/f;

    .line 36
    .line 37
    invoke-interface {p0, v0}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {p0, p3}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    if-eqz p4, :cond_1

    .line 52
    .line 53
    sget-object v1, Luj/e;->a:Luj/e;

    .line 54
    .line 55
    invoke-static {v1, p1, p3, v0}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    :cond_2
    const/4 p0, 0x1

    .line 62
    return p0

    .line 63
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 64
    return p0
.end method

.method public static c(Luj/X;Lxj/g;Lxj/k;)Ljava/util/List;
    .locals 6

    .line 1
    iget-object v0, p0, Luj/X;->c:Lvj/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lxj/m;->C(Lxj/g;Lxj/k;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p2}, Lxj/m;->I(Lxj/k;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lxj/m;->M(Lxj/g;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-interface {v0, p2}, Lxj/m;->e(Lxj/k;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    invoke-interface {v0, p1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {v0, p0, p2}, Lxj/m;->Z(Lxj/k;Lxj/k;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    sget-object p0, Lxj/b;->FOR_SUBTYPING:Lxj/b;

    .line 38
    .line 39
    invoke-interface {v0, p1, p0}, Lxj/m;->O(Lxj/g;Lxj/b;)Luj/H;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object p1, p0

    .line 47
    :goto_0
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_2
    :goto_1
    return-object v2

    .line 53
    :cond_3
    new-instance v1, LDj/d;

    .line 54
    .line 55
    invoke-direct {v1}, LDj/d;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Luj/X;->b()V

    .line 59
    .line 60
    .line 61
    iget-object v2, p0, Luj/X;->g:Ljava/util/ArrayDeque;

    .line 62
    .line 63
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Luj/X;->h:LDj/e;

    .line 67
    .line 68
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    :goto_2
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_a

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lxj/g;

    .line 85
    .line 86
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, p1}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    sget-object v4, Lxj/b;->FOR_SUBTYPING:Lxj/b;

    .line 96
    .line 97
    invoke-interface {v0, p1, v4}, Lxj/m;->O(Lxj/g;Lxj/b;)Luj/H;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    if-nez v4, :cond_5

    .line 102
    .line 103
    move-object v4, p1

    .line 104
    :cond_5
    invoke-interface {v0, v4}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-interface {v0, v5, p2}, Lxj/m;->Z(Lxj/k;Lxj/k;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1, v4}, LDj/d;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    sget-object v4, Luj/X$b$c;->a:Luj/X$b$c;

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_6
    invoke-interface {v0, v4}, Lxj/m;->B(Lxj/f;)I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-nez v5, :cond_7

    .line 125
    .line 126
    sget-object v4, Luj/X$b$b;->a:Luj/X$b$b;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_7
    invoke-interface {v0, v4}, Lxj/m;->g(Lxj/g;)Lvj/c;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    :goto_3
    sget-object v5, Luj/X$b$c;->a:Luj/X$b$c;

    .line 134
    .line 135
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-nez v5, :cond_8

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_8
    const/4 v4, 0x0

    .line 143
    :goto_4
    if-nez v4, :cond_9

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_9
    invoke-interface {v0, p1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-interface {v0, p1}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_4

    .line 163
    .line 164
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Lxj/f;

    .line 169
    .line 170
    invoke-virtual {v4, p0, v5}, Luj/X$b;->a(Luj/X;Lxj/f;)Lxj/g;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v2, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_a
    invoke-virtual {p0}, Luj/X;->a()V

    .line 179
    .line 180
    .line 181
    return-object v1
.end method

.method public static d(Luj/X;Lxj/g;Lxj/k;)Ljava/util/List;
    .locals 7

    .line 1
    invoke-static {p0, p1, p2}, Luj/e;->c(Luj/X;Lxj/g;Lxj/k;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x2

    .line 10
    if-ge p2, v0, :cond_0

    .line 11
    .line 12
    goto :goto_3

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    check-cast p2, Ljava/lang/Iterable;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    move-object v2, v1

    .line 36
    check-cast v2, Lxj/g;

    .line 37
    .line 38
    iget-object v3, p0, Luj/X;->c:Lvj/b;

    .line 39
    .line 40
    invoke-interface {v3, v2}, Lxj/m;->J(Lxj/g;)Lxj/i;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v3, v2}, Lxj/m;->d(Lxj/i;)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v5, 0x0

    .line 49
    :goto_1
    if-ge v5, v4, :cond_3

    .line 50
    .line 51
    invoke-interface {v3, v2, v5}, Lxj/m;->q(Lxj/i;I)Lxj/j;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-interface {v3, v6}, Lxj/m;->G(Lxj/j;)Luj/o0;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    if-eqz v6, :cond_2

    .line 60
    .line 61
    invoke-interface {v3, v6}, Lxj/m;->n0(Lxj/f;)Luj/t;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    const/4 v6, 0x0

    .line 67
    :goto_2
    if-nez v6, :cond_1

    .line 68
    .line 69
    add-int/lit8 v5, v5, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_5

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_5
    :goto_3
    return-object p1
.end method

.method public static e(Luj/X;Lxj/f;Lxj/f;)Z
    .locals 7

    .line 1
    const-string v0, "a"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "b"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Luj/e;->a:Luj/e;

    .line 15
    .line 16
    iget-object v1, p0, Luj/X;->c:Lvj/b;

    .line 17
    .line 18
    invoke-static {v1, p1}, Luj/e;->g(Lvj/b;Lxj/f;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    invoke-static {v1, p2}, Luj/e;->g(Lvj/b;Lxj/f;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_3

    .line 29
    .line 30
    iget-object v2, p0, Luj/X;->e:Lvj/g;

    .line 31
    .line 32
    invoke-virtual {v2, p1}, Luj/g;->c(Lxj/f;)Luj/z;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {p0, v3}, Luj/X;->c(Lxj/f;)Lxj/f;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, p2}, Luj/g;->c(Lxj/f;)Luj/z;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {p0, v2}, Luj/X;->c(Lxj/f;)Lxj/f;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v1, v3}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-interface {v1, v3}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-interface {v1, v2}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-interface {v1, v5, v6}, Lxj/m;->Z(Lxj/k;Lxj/k;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-nez v5, :cond_1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    invoke-interface {v1, v4}, Lxj/m;->B(Lxj/f;)I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-nez v5, :cond_3

    .line 72
    .line 73
    invoke-interface {v1, v3}, Lxj/m;->H(Lxj/f;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_4

    .line 78
    .line 79
    invoke-interface {v1, v2}, Lxj/m;->H(Lxj/f;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_2

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-interface {v1, v4}, Lxj/m;->g0(Lxj/f;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    invoke-interface {v1, v2}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-interface {v1, p1}, Lxj/m;->g0(Lxj/f;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-ne p0, p1, :cond_5

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    invoke-static {v0, p0, p1, p2}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    invoke-static {v0, p0, p2, p1}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-eqz p0, :cond_5

    .line 112
    .line 113
    :cond_4
    :goto_0
    const/4 p0, 0x1

    .line 114
    return p0

    .line 115
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 116
    return p0
.end method

.method public static f(Lvj/b;Lxj/f;Lxj/g;)Lxj/l;
    .locals 6

    .line 1
    invoke-interface {p0, p1}, Lxj/m;->B(Lxj/f;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    const/4 v3, 0x0

    .line 8
    if-ge v2, v0, :cond_6

    .line 9
    .line 10
    invoke-interface {p0, p1, v2}, Lxj/m;->R(Lxj/f;I)Lxj/j;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-interface {p0, v4}, Lxj/m;->p(Lxj/j;)Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-nez v5, :cond_0

    .line 19
    .line 20
    move-object v3, v4

    .line 21
    :cond_0
    if-eqz v3, :cond_5

    .line 22
    .line 23
    invoke-interface {p0, v3}, Lxj/m;->G(Lxj/j;)Luj/o0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_1
    invoke-interface {p0, v3}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {p0, v4}, Lxj/m;->e0(Lxj/g;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    invoke-interface {p0, p2}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-interface {p0, v4}, Lxj/m;->e0(Lxj/g;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    const/4 v4, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move v4, v1

    .line 53
    :goto_1
    invoke-virtual {v3, p2}, Luj/z;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_4

    .line 58
    .line 59
    if-eqz v4, :cond_3

    .line 60
    .line 61
    invoke-interface {p0, v3}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {p0, p2}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-static {p0, v3, p2}, Luj/e;->f(Lvj/b;Lxj/f;Lxj/g;)Lxj/l;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-eqz v3, :cond_5

    .line 81
    .line 82
    return-object v3

    .line 83
    :cond_4
    :goto_2
    invoke-interface {p0, p1}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-interface {p0, p1, v2}, Lxj/m;->d0(Lxj/k;I)Lxj/l;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_5
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_6
    return-object v3
.end method

.method public static g(Lvj/b;Lxj/f;)Z
    .locals 1

    .line 1
    invoke-interface {p0, p1}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Lxj/m;->h(Lxj/k;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lxj/m;->S(Lxj/f;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lxj/m;->Q(Lxj/f;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lxj/m;->r(Lxj/f;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-interface {p0, p1}, Lxj/m;->a(Lxj/f;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_0

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public static h(Luj/X;Lxj/i;Lxj/g;)Z
    .locals 12

    .line 1
    const-string v0, "capturedSubArguments"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Luj/X;->c:Lvj/b;

    .line 7
    .line 8
    invoke-interface {v0, p2}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, p1}, Lxj/m;->d(Lxj/i;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-interface {v0, v1}, Lxj/m;->h0(Lxj/k;)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x0

    .line 21
    if-ne v2, v3, :cond_d

    .line 22
    .line 23
    invoke-interface {v0, p2}, Lxj/m;->B(Lxj/f;)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eq v2, v5, :cond_0

    .line 28
    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    move v2, v4

    .line 32
    :goto_0
    const/4 v5, 0x1

    .line 33
    if-ge v2, v3, :cond_c

    .line 34
    .line 35
    invoke-interface {v0, p2, v2}, Lxj/m;->R(Lxj/f;I)Lxj/j;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    invoke-interface {v0, v6}, Lxj/m;->G(Lxj/j;)Luj/o0;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    if-nez v7, :cond_1

    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_1
    invoke-interface {v0, p1, v2}, Lxj/m;->q(Lxj/i;I)Lxj/j;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    invoke-interface {v0, v8}, Lxj/m;->D(Lxj/j;)Lxj/q;

    .line 52
    .line 53
    .line 54
    sget-object v9, Lxj/q;->INV:Lxj/q;

    .line 55
    .line 56
    invoke-interface {v0, v8}, Lxj/m;->G(Lxj/j;)Luj/o0;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v0, v1, v2}, Lxj/m;->d0(Lxj/k;I)Lxj/l;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    invoke-interface {v0, v10}, Lxj/m;->l0(Lxj/l;)Lxj/q;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-interface {v0, v6}, Lxj/m;->D(Lxj/j;)Lxj/q;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    const-string v11, "declared"

    .line 76
    .line 77
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v11, "useSite"

    .line 81
    .line 82
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    if-ne v10, v9, :cond_2

    .line 86
    .line 87
    move-object v10, v6

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    if-ne v6, v9, :cond_3

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    if-ne v10, v6, :cond_4

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    const/4 v10, 0x0

    .line 96
    :goto_1
    if-nez v10, :cond_5

    .line 97
    .line 98
    iget-boolean p0, p0, Luj/X;->a:Z

    .line 99
    .line 100
    return p0

    .line 101
    :cond_5
    sget-object v6, Luj/e;->a:Luj/e;

    .line 102
    .line 103
    if-ne v10, v9, :cond_6

    .line 104
    .line 105
    invoke-static {v0, v8, v7, v1}, Luj/e;->j(Lvj/b;Lxj/f;Lxj/f;Lxj/k;)Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    if-nez v9, :cond_a

    .line 110
    .line 111
    invoke-static {v0, v7, v8, v1}, Luj/e;->j(Lvj/b;Lxj/f;Lxj/f;Lxj/k;)Z

    .line 112
    .line 113
    .line 114
    move-result v9

    .line 115
    if-eqz v9, :cond_6

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_6
    iget v9, p0, Luj/X;->f:I

    .line 119
    .line 120
    const/16 v11, 0x64

    .line 121
    .line 122
    if-gt v9, v11, :cond_b

    .line 123
    .line 124
    add-int/lit8 v9, v9, 0x1

    .line 125
    .line 126
    iput v9, p0, Luj/X;->f:I

    .line 127
    .line 128
    sget-object v9, Luj/e$a;->a:[I

    .line 129
    .line 130
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    aget v9, v9, v10

    .line 135
    .line 136
    if-eq v9, v5, :cond_9

    .line 137
    .line 138
    const/4 v5, 0x2

    .line 139
    if-eq v9, v5, :cond_8

    .line 140
    .line 141
    const/4 v5, 0x3

    .line 142
    if-ne v9, v5, :cond_7

    .line 143
    .line 144
    invoke-static {v6, p0, v7, v8}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    goto :goto_2

    .line 149
    :cond_7
    new-instance p0, Lai/n;

    .line 150
    .line 151
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 152
    .line 153
    .line 154
    throw p0

    .line 155
    :cond_8
    invoke-static {v6, p0, v8, v7}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    goto :goto_2

    .line 160
    :cond_9
    invoke-static {p0, v8, v7}, Luj/e;->e(Luj/X;Lxj/f;Lxj/f;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    :goto_2
    iget v6, p0, Luj/X;->f:I

    .line 165
    .line 166
    add-int/lit8 v6, v6, -0x1

    .line 167
    .line 168
    iput v6, p0, Luj/X;->f:I

    .line 169
    .line 170
    if-nez v5, :cond_a

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_a
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 178
    .line 179
    new-instance p1, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    const-string p2, "Arguments depth is too high. Some related argument: "

    .line 182
    .line 183
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p0

    .line 201
    :cond_c
    return v5

    .line 202
    :cond_d
    :goto_4
    return v4
.end method

.method public static i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const-string v4, "subType"

    .line 12
    .line 13
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v4, "superType"

    .line 17
    .line 18
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-ne v1, v2, :cond_0

    .line 22
    .line 23
    :goto_0
    move/from16 v17, v3

    .line 24
    .line 25
    goto/16 :goto_25

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    iget-object v5, v0, Luj/X;->e:Lvj/g;

    .line 32
    .line 33
    invoke-virtual {v5, v1}, Luj/g;->c(Lxj/f;)Luj/z;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Luj/X;->c(Lxj/f;)Lxj/f;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v5, v2}, Luj/g;->c(Lxj/f;)Luj/z;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v2}, Luj/X;->c(Lxj/f;)Lxj/f;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v5, v0, Luj/X;->c:Lvj/b;

    .line 50
    .line 51
    invoke-interface {v5, v1}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-interface {v5, v2}, Lxj/m;->U(Lxj/f;)Luj/H;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-interface {v5, v6}, Lxj/m;->j0(Lxj/g;)Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    sget-object v9, Luj/e;->a:Luj/e;

    .line 64
    .line 65
    if-nez v8, :cond_18

    .line 66
    .line 67
    invoke-interface {v5, v7}, Lxj/m;->j0(Lxj/g;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_1

    .line 72
    .line 73
    goto/16 :goto_b

    .line 74
    .line 75
    :cond_1
    invoke-interface {v5, v6}, Lxj/m;->P(Lxj/g;)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    iget-boolean v11, v0, Luj/X;->b:Z

    .line 80
    .line 81
    if-eqz v8, :cond_6

    .line 82
    .line 83
    invoke-interface {v5, v7}, Lxj/m;->P(Lxj/g;)Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_6

    .line 88
    .line 89
    invoke-interface {v5, v6}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    invoke-interface {v5, v7}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    if-eq v8, v9, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-interface {v5, v6}, Lxj/m;->a0(Lxj/g;)Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-nez v8, :cond_3

    .line 105
    .line 106
    invoke-interface {v5, v7}, Lxj/m;->a0(Lxj/g;)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_3

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-interface {v5, v6}, Lxj/m;->g0(Lxj/f;)Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_5

    .line 118
    .line 119
    invoke-interface {v5, v7}, Lxj/m;->g0(Lxj/f;)Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-nez v6, :cond_5

    .line 124
    .line 125
    :goto_1
    if-eqz v11, :cond_4

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_4
    move v6, v4

    .line 129
    goto :goto_3

    .line 130
    :cond_5
    :goto_2
    move v6, v3

    .line 131
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    goto/16 :goto_c

    .line 136
    .line 137
    :cond_6
    invoke-interface {v5, v6}, Lxj/m;->c0(Lxj/g;)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-nez v8, :cond_17

    .line 142
    .line 143
    invoke-interface {v5, v7}, Lxj/m;->c0(Lxj/g;)Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-eqz v8, :cond_7

    .line 148
    .line 149
    goto/16 :goto_a

    .line 150
    .line 151
    :cond_7
    invoke-interface {v5, v7}, Lxj/m;->f(Lxj/g;)Lxj/c;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    if-eqz v8, :cond_8

    .line 156
    .line 157
    invoke-interface {v5, v8}, Lxj/m;->Y(Lxj/c;)Luj/o0;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    goto :goto_4

    .line 162
    :cond_8
    const/4 v11, 0x0

    .line 163
    :goto_4
    if-eqz v8, :cond_e

    .line 164
    .line 165
    if-eqz v11, :cond_e

    .line 166
    .line 167
    invoke-interface {v5, v7}, Lxj/m;->g0(Lxj/f;)Z

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    if-eqz v8, :cond_9

    .line 172
    .line 173
    invoke-interface {v5, v11}, Lxj/m;->y(Lxj/f;)Lxj/f;

    .line 174
    .line 175
    .line 176
    move-result-object v11

    .line 177
    goto :goto_5

    .line 178
    :cond_9
    invoke-interface {v5, v7}, Lxj/m;->a0(Lxj/g;)Z

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_a

    .line 183
    .line 184
    invoke-interface {v5, v11}, Lxj/m;->k0(Lxj/f;)Luj/o0;

    .line 185
    .line 186
    .line 187
    move-result-object v11

    .line 188
    :cond_a
    :goto_5
    sget-object v8, Luj/X$a;->CHECK_SUBTYPE_AND_LOWER:Luj/X$a;

    .line 189
    .line 190
    sget-object v12, Luj/e$a;->b:[I

    .line 191
    .line 192
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    aget v8, v12, v8

    .line 197
    .line 198
    if-eq v8, v3, :cond_d

    .line 199
    .line 200
    const/4 v12, 0x2

    .line 201
    if-eq v8, v12, :cond_c

    .line 202
    .line 203
    const/4 v11, 0x3

    .line 204
    if-ne v8, v11, :cond_b

    .line 205
    .line 206
    goto :goto_6

    .line 207
    :cond_b
    new-instance v0, Lai/n;

    .line 208
    .line 209
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 210
    .line 211
    .line 212
    throw v0

    .line 213
    :cond_c
    invoke-static {v9, v0, v6, v11}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    if-eqz v8, :cond_e

    .line 218
    .line 219
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 220
    .line 221
    goto/16 :goto_c

    .line 222
    .line 223
    :cond_d
    invoke-static {v9, v0, v6, v11}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    goto/16 :goto_c

    .line 232
    .line 233
    :cond_e
    :goto_6
    invoke-interface {v5, v7}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 234
    .line 235
    .line 236
    move-result-object v8

    .line 237
    invoke-interface {v5, v8}, Lxj/m;->N(Lxj/k;)Z

    .line 238
    .line 239
    .line 240
    move-result v11

    .line 241
    if-eqz v11, :cond_12

    .line 242
    .line 243
    invoke-interface {v5, v7}, Lxj/m;->g0(Lxj/f;)Z

    .line 244
    .line 245
    .line 246
    invoke-interface {v5, v8}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    check-cast v7, Ljava/lang/Iterable;

    .line 251
    .line 252
    instance-of v8, v7, Ljava/util/Collection;

    .line 253
    .line 254
    if-eqz v8, :cond_10

    .line 255
    .line 256
    move-object v8, v7

    .line 257
    check-cast v8, Ljava/util/Collection;

    .line 258
    .line 259
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 260
    .line 261
    .line 262
    move-result v8

    .line 263
    if-eqz v8, :cond_10

    .line 264
    .line 265
    :cond_f
    move v6, v3

    .line 266
    goto :goto_7

    .line 267
    :cond_10
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    :cond_11
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 272
    .line 273
    .line 274
    move-result v8

    .line 275
    if-eqz v8, :cond_f

    .line 276
    .line 277
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    check-cast v8, Lxj/f;

    .line 282
    .line 283
    invoke-static {v9, v0, v6, v8}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    if-nez v8, :cond_11

    .line 288
    .line 289
    move v6, v4

    .line 290
    :goto_7
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    goto/16 :goto_c

    .line 295
    .line 296
    :cond_12
    invoke-interface {v5, v6}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 297
    .line 298
    .line 299
    move-result-object v8

    .line 300
    instance-of v9, v6, Lxj/c;

    .line 301
    .line 302
    if-nez v9, :cond_15

    .line 303
    .line 304
    invoke-interface {v5, v8}, Lxj/m;->N(Lxj/k;)Z

    .line 305
    .line 306
    .line 307
    move-result v9

    .line 308
    if-eqz v9, :cond_16

    .line 309
    .line 310
    invoke-interface {v5, v8}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    check-cast v8, Ljava/lang/Iterable;

    .line 315
    .line 316
    instance-of v9, v8, Ljava/util/Collection;

    .line 317
    .line 318
    if-eqz v9, :cond_13

    .line 319
    .line 320
    move-object v9, v8

    .line 321
    check-cast v9, Ljava/util/Collection;

    .line 322
    .line 323
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 324
    .line 325
    .line 326
    move-result v9

    .line 327
    if-eqz v9, :cond_13

    .line 328
    .line 329
    goto :goto_8

    .line 330
    :cond_13
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    :cond_14
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    if-eqz v9, :cond_15

    .line 339
    .line 340
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v9

    .line 344
    check-cast v9, Lxj/f;

    .line 345
    .line 346
    instance-of v9, v9, Lxj/c;

    .line 347
    .line 348
    if-nez v9, :cond_14

    .line 349
    .line 350
    goto :goto_9

    .line 351
    :cond_15
    :goto_8
    invoke-static {v5, v7, v6}, Luj/e;->f(Lvj/b;Lxj/f;Lxj/g;)Lxj/l;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    if-eqz v6, :cond_16

    .line 356
    .line 357
    invoke-interface {v5, v7}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    invoke-interface {v5, v6, v7}, Lxj/m;->m0(Lxj/l;Lxj/k;)Z

    .line 362
    .line 363
    .line 364
    move-result v6

    .line 365
    if-eqz v6, :cond_16

    .line 366
    .line 367
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 368
    .line 369
    goto :goto_c

    .line 370
    :cond_16
    :goto_9
    const/4 v6, 0x0

    .line 371
    goto :goto_c

    .line 372
    :cond_17
    :goto_a
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    goto :goto_c

    .line 377
    :cond_18
    :goto_b
    iget-boolean v8, v0, Luj/X;->a:Z

    .line 378
    .line 379
    if-eqz v8, :cond_19

    .line 380
    .line 381
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :cond_19
    invoke-interface {v5, v6}, Lxj/m;->g0(Lxj/f;)Z

    .line 385
    .line 386
    .line 387
    move-result v8

    .line 388
    if-eqz v8, :cond_1a

    .line 389
    .line 390
    invoke-interface {v5, v7}, Lxj/m;->g0(Lxj/f;)Z

    .line 391
    .line 392
    .line 393
    move-result v8

    .line 394
    if-nez v8, :cond_1a

    .line 395
    .line 396
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 397
    .line 398
    goto :goto_c

    .line 399
    :cond_1a
    invoke-interface {v5, v6}, Lxj/m;->m(Lxj/g;)Luj/H;

    .line 400
    .line 401
    .line 402
    move-result-object v6

    .line 403
    invoke-interface {v5, v7}, Lxj/m;->m(Lxj/g;)Luj/H;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    const-string v8, "a"

    .line 408
    .line 409
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    const-string v8, "b"

    .line 413
    .line 414
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    invoke-static {v5, v6, v7}, LD1/v;->m(Lvj/b;Lxj/f;Lxj/f;)Z

    .line 418
    .line 419
    .line 420
    move-result v6

    .line 421
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 422
    .line 423
    .line 424
    move-result-object v6

    .line 425
    :goto_c
    if-eqz v6, :cond_1b

    .line 426
    .line 427
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    return v0

    .line 432
    :cond_1b
    invoke-interface {v5, v1}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-interface {v5, v2}, Lxj/m;->U(Lxj/f;)Luj/H;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    invoke-interface {v5, v2}, Lxj/m;->g0(Lxj/f;)Z

    .line 441
    .line 442
    .line 443
    move-result v6

    .line 444
    if-eqz v6, :cond_1c

    .line 445
    .line 446
    goto/16 :goto_12

    .line 447
    .line 448
    :cond_1c
    invoke-interface {v5, v1}, Lxj/m;->a0(Lxj/g;)Z

    .line 449
    .line 450
    .line 451
    move-result v6

    .line 452
    if-nez v6, :cond_2a

    .line 453
    .line 454
    invoke-interface {v5, v1}, Lxj/m;->r(Lxj/f;)Z

    .line 455
    .line 456
    .line 457
    move-result v6

    .line 458
    if-eqz v6, :cond_1d

    .line 459
    .line 460
    goto/16 :goto_12

    .line 461
    .line 462
    :cond_1d
    instance-of v6, v1, Lxj/c;

    .line 463
    .line 464
    if-eqz v6, :cond_1e

    .line 465
    .line 466
    move-object v6, v1

    .line 467
    check-cast v6, Lxj/c;

    .line 468
    .line 469
    invoke-interface {v5, v6}, Lxj/m;->w(Lxj/c;)Z

    .line 470
    .line 471
    .line 472
    move-result v6

    .line 473
    if-eqz v6, :cond_1e

    .line 474
    .line 475
    goto/16 :goto_12

    .line 476
    .line 477
    :cond_1e
    sget-object v6, Luj/X$b$b;->a:Luj/X$b$b;

    .line 478
    .line 479
    invoke-static {v0, v1, v6}, Luj/c;->a(Luj/X;Lxj/g;Luj/X$b;)Z

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    if-eqz v6, :cond_1f

    .line 484
    .line 485
    goto/16 :goto_12

    .line 486
    .line 487
    :cond_1f
    invoke-interface {v5, v2}, Lxj/m;->a0(Lxj/g;)Z

    .line 488
    .line 489
    .line 490
    move-result v6

    .line 491
    if-eqz v6, :cond_20

    .line 492
    .line 493
    goto :goto_d

    .line 494
    :cond_20
    sget-object v6, Luj/X$b$d;->a:Luj/X$b$d;

    .line 495
    .line 496
    invoke-static {v0, v2, v6}, Luj/c;->a(Luj/X;Lxj/g;Luj/X$b;)Z

    .line 497
    .line 498
    .line 499
    move-result v6

    .line 500
    if-eqz v6, :cond_21

    .line 501
    .line 502
    goto :goto_d

    .line 503
    :cond_21
    invoke-interface {v5, v1}, Lxj/m;->M(Lxj/g;)Z

    .line 504
    .line 505
    .line 506
    move-result v6

    .line 507
    if-eqz v6, :cond_22

    .line 508
    .line 509
    :goto_d
    return v4

    .line 510
    :cond_22
    invoke-interface {v5, v2}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 511
    .line 512
    .line 513
    move-result-object v6

    .line 514
    const-string v7, "end"

    .line 515
    .line 516
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    invoke-static {v0, v1, v6}, Luj/c;->b(Luj/X;Lxj/g;Lxj/k;)Z

    .line 520
    .line 521
    .line 522
    move-result v7

    .line 523
    if-eqz v7, :cond_23

    .line 524
    .line 525
    goto :goto_12

    .line 526
    :cond_23
    invoke-virtual {v0}, Luj/X;->b()V

    .line 527
    .line 528
    .line 529
    iget-object v7, v0, Luj/X;->g:Ljava/util/ArrayDeque;

    .line 530
    .line 531
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    iget-object v8, v0, Luj/X;->h:LDj/e;

    .line 535
    .line 536
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v7, v1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    :cond_24
    :goto_e
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 543
    .line 544
    .line 545
    move-result v9

    .line 546
    if-nez v9, :cond_29

    .line 547
    .line 548
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v9

    .line 552
    check-cast v9, Lxj/g;

    .line 553
    .line 554
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v8, v9}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    move-result v11

    .line 561
    if-eqz v11, :cond_24

    .line 562
    .line 563
    invoke-interface {v5, v9}, Lxj/m;->g0(Lxj/f;)Z

    .line 564
    .line 565
    .line 566
    move-result v11

    .line 567
    if-eqz v11, :cond_25

    .line 568
    .line 569
    sget-object v11, Luj/X$b$c;->a:Luj/X$b$c;

    .line 570
    .line 571
    goto :goto_f

    .line 572
    :cond_25
    sget-object v11, Luj/X$b$b;->a:Luj/X$b$b;

    .line 573
    .line 574
    :goto_f
    sget-object v12, Luj/X$b$c;->a:Luj/X$b$c;

    .line 575
    .line 576
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v12

    .line 580
    if-nez v12, :cond_26

    .line 581
    .line 582
    goto :goto_10

    .line 583
    :cond_26
    const/4 v11, 0x0

    .line 584
    :goto_10
    if-nez v11, :cond_27

    .line 585
    .line 586
    goto :goto_e

    .line 587
    :cond_27
    invoke-interface {v5, v9}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 588
    .line 589
    .line 590
    move-result-object v9

    .line 591
    invoke-interface {v5, v9}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 592
    .line 593
    .line 594
    move-result-object v9

    .line 595
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 596
    .line 597
    .line 598
    move-result-object v9

    .line 599
    :goto_11
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 600
    .line 601
    .line 602
    move-result v12

    .line 603
    if-eqz v12, :cond_24

    .line 604
    .line 605
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v12

    .line 609
    check-cast v12, Lxj/f;

    .line 610
    .line 611
    invoke-virtual {v11, v0, v12}, Luj/X$b;->a(Luj/X;Lxj/f;)Lxj/g;

    .line 612
    .line 613
    .line 614
    move-result-object v12

    .line 615
    invoke-static {v0, v12, v6}, Luj/c;->b(Luj/X;Lxj/g;Lxj/k;)Z

    .line 616
    .line 617
    .line 618
    move-result v13

    .line 619
    if-eqz v13, :cond_28

    .line 620
    .line 621
    invoke-virtual {v0}, Luj/X;->a()V

    .line 622
    .line 623
    .line 624
    goto :goto_12

    .line 625
    :cond_28
    invoke-virtual {v7, v12}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    goto :goto_11

    .line 629
    :cond_29
    invoke-virtual {v0}, Luj/X;->a()V

    .line 630
    .line 631
    .line 632
    return v4

    .line 633
    :cond_2a
    :goto_12
    invoke-interface {v5, v1}, Lxj/m;->k(Lxj/g;)Z

    .line 634
    .line 635
    .line 636
    move-result v6

    .line 637
    if-nez v6, :cond_2c

    .line 638
    .line 639
    invoke-interface {v5, v2}, Lxj/m;->k(Lxj/g;)Z

    .line 640
    .line 641
    .line 642
    move-result v6

    .line 643
    if-nez v6, :cond_2c

    .line 644
    .line 645
    :cond_2b
    const/4 v6, 0x0

    .line 646
    goto :goto_15

    .line 647
    :cond_2c
    invoke-static {v5, v1}, Luj/e;->a(Lvj/b;Lxj/g;)Z

    .line 648
    .line 649
    .line 650
    move-result v6

    .line 651
    if-eqz v6, :cond_2d

    .line 652
    .line 653
    invoke-static {v5, v2}, Luj/e;->a(Lvj/b;Lxj/g;)Z

    .line 654
    .line 655
    .line 656
    move-result v6

    .line 657
    if-eqz v6, :cond_2d

    .line 658
    .line 659
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 660
    .line 661
    goto :goto_15

    .line 662
    :cond_2d
    invoke-interface {v5, v1}, Lxj/m;->k(Lxj/g;)Z

    .line 663
    .line 664
    .line 665
    move-result v6

    .line 666
    if-eqz v6, :cond_2e

    .line 667
    .line 668
    invoke-static {v5, v0, v1, v2, v4}, Luj/e;->b(Lvj/b;Luj/X;Lxj/g;Lxj/g;Z)Z

    .line 669
    .line 670
    .line 671
    move-result v6

    .line 672
    if-eqz v6, :cond_2b

    .line 673
    .line 674
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 675
    .line 676
    goto :goto_15

    .line 677
    :cond_2e
    invoke-interface {v5, v2}, Lxj/m;->k(Lxj/g;)Z

    .line 678
    .line 679
    .line 680
    move-result v6

    .line 681
    if-eqz v6, :cond_2b

    .line 682
    .line 683
    invoke-interface {v5, v1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 684
    .line 685
    .line 686
    move-result-object v6

    .line 687
    instance-of v7, v6, Lxj/e;

    .line 688
    .line 689
    if-eqz v7, :cond_31

    .line 690
    .line 691
    invoke-interface {v5, v6}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 692
    .line 693
    .line 694
    move-result-object v6

    .line 695
    check-cast v6, Ljava/lang/Iterable;

    .line 696
    .line 697
    instance-of v7, v6, Ljava/util/Collection;

    .line 698
    .line 699
    if-eqz v7, :cond_2f

    .line 700
    .line 701
    move-object v7, v6

    .line 702
    check-cast v7, Ljava/util/Collection;

    .line 703
    .line 704
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 705
    .line 706
    .line 707
    move-result v7

    .line 708
    if-eqz v7, :cond_2f

    .line 709
    .line 710
    goto :goto_13

    .line 711
    :cond_2f
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 712
    .line 713
    .line 714
    move-result-object v6

    .line 715
    :cond_30
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 716
    .line 717
    .line 718
    move-result v7

    .line 719
    if-eqz v7, :cond_31

    .line 720
    .line 721
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v7

    .line 725
    check-cast v7, Lxj/f;

    .line 726
    .line 727
    invoke-interface {v5, v7}, Lxj/m;->E(Lxj/f;)Luj/H;

    .line 728
    .line 729
    .line 730
    move-result-object v7

    .line 731
    if-eqz v7, :cond_30

    .line 732
    .line 733
    invoke-interface {v5, v7}, Lxj/m;->k(Lxj/g;)Z

    .line 734
    .line 735
    .line 736
    move-result v7

    .line 737
    if-ne v7, v3, :cond_30

    .line 738
    .line 739
    goto :goto_14

    .line 740
    :cond_31
    :goto_13
    invoke-static {v5, v0, v2, v1, v3}, Luj/e;->b(Lvj/b;Luj/X;Lxj/g;Lxj/g;Z)Z

    .line 741
    .line 742
    .line 743
    move-result v6

    .line 744
    if-eqz v6, :cond_2b

    .line 745
    .line 746
    :goto_14
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 747
    .line 748
    :goto_15
    if-eqz v6, :cond_32

    .line 749
    .line 750
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 751
    .line 752
    .line 753
    move-result v0

    .line 754
    return v0

    .line 755
    :cond_32
    invoke-interface {v5, v2}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 756
    .line 757
    .line 758
    move-result-object v6

    .line 759
    invoke-interface {v5, v1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 760
    .line 761
    .line 762
    move-result-object v7

    .line 763
    invoke-interface {v5, v7, v6}, Lxj/m;->Z(Lxj/k;Lxj/k;)Z

    .line 764
    .line 765
    .line 766
    move-result v7

    .line 767
    if-eqz v7, :cond_33

    .line 768
    .line 769
    invoke-interface {v5, v6}, Lxj/m;->h0(Lxj/k;)I

    .line 770
    .line 771
    .line 772
    move-result v7

    .line 773
    if-nez v7, :cond_33

    .line 774
    .line 775
    goto/16 :goto_0

    .line 776
    .line 777
    :cond_33
    invoke-interface {v5, v2}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 778
    .line 779
    .line 780
    move-result-object v7

    .line 781
    invoke-interface {v5, v7}, Lxj/m;->F(Lxj/k;)Z

    .line 782
    .line 783
    .line 784
    move-result v7

    .line 785
    if-eqz v7, :cond_34

    .line 786
    .line 787
    goto/16 :goto_0

    .line 788
    .line 789
    :cond_34
    const-string v7, "superConstructor"

    .line 790
    .line 791
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    invoke-interface {v5, v1}, Lxj/m;->M(Lxj/g;)Z

    .line 795
    .line 796
    .line 797
    move-result v7

    .line 798
    if-eqz v7, :cond_35

    .line 799
    .line 800
    invoke-static {v0, v1, v6}, Luj/e;->d(Luj/X;Lxj/g;Lxj/k;)Ljava/util/List;

    .line 801
    .line 802
    .line 803
    move-result-object v7

    .line 804
    goto/16 :goto_1b

    .line 805
    .line 806
    :cond_35
    invoke-interface {v5, v6}, Lxj/m;->I(Lxj/k;)Z

    .line 807
    .line 808
    .line 809
    move-result v7

    .line 810
    if-nez v7, :cond_36

    .line 811
    .line 812
    invoke-interface {v5, v6}, Lxj/m;->A(Lxj/k;)Z

    .line 813
    .line 814
    .line 815
    move-result v7

    .line 816
    if-nez v7, :cond_36

    .line 817
    .line 818
    invoke-static {v0, v1, v6}, Luj/e;->c(Luj/X;Lxj/g;Lxj/k;)Ljava/util/List;

    .line 819
    .line 820
    .line 821
    move-result-object v7

    .line 822
    goto/16 :goto_1b

    .line 823
    .line 824
    :cond_36
    new-instance v7, LDj/d;

    .line 825
    .line 826
    invoke-direct {v7}, LDj/d;-><init>()V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v0}, Luj/X;->b()V

    .line 830
    .line 831
    .line 832
    iget-object v8, v0, Luj/X;->g:Ljava/util/ArrayDeque;

    .line 833
    .line 834
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 835
    .line 836
    .line 837
    iget-object v9, v0, Luj/X;->h:LDj/e;

    .line 838
    .line 839
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 840
    .line 841
    .line 842
    invoke-virtual {v8, v1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 843
    .line 844
    .line 845
    :cond_37
    :goto_16
    invoke-virtual {v8}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 846
    .line 847
    .line 848
    move-result v11

    .line 849
    if-nez v11, :cond_3b

    .line 850
    .line 851
    invoke-virtual {v8}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v11

    .line 855
    check-cast v11, Lxj/g;

    .line 856
    .line 857
    invoke-static {v11}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 858
    .line 859
    .line 860
    invoke-virtual {v9, v11}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 861
    .line 862
    .line 863
    move-result v12

    .line 864
    if-eqz v12, :cond_37

    .line 865
    .line 866
    invoke-interface {v5, v11}, Lxj/m;->M(Lxj/g;)Z

    .line 867
    .line 868
    .line 869
    move-result v12

    .line 870
    if-eqz v12, :cond_38

    .line 871
    .line 872
    invoke-virtual {v7, v11}, LDj/d;->add(Ljava/lang/Object;)Z

    .line 873
    .line 874
    .line 875
    sget-object v12, Luj/X$b$c;->a:Luj/X$b$c;

    .line 876
    .line 877
    goto :goto_17

    .line 878
    :cond_38
    sget-object v12, Luj/X$b$b;->a:Luj/X$b$b;

    .line 879
    .line 880
    :goto_17
    sget-object v13, Luj/X$b$c;->a:Luj/X$b$c;

    .line 881
    .line 882
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 883
    .line 884
    .line 885
    move-result v13

    .line 886
    if-nez v13, :cond_39

    .line 887
    .line 888
    goto :goto_18

    .line 889
    :cond_39
    const/4 v12, 0x0

    .line 890
    :goto_18
    if-nez v12, :cond_3a

    .line 891
    .line 892
    goto :goto_16

    .line 893
    :cond_3a
    invoke-interface {v5, v11}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 894
    .line 895
    .line 896
    move-result-object v11

    .line 897
    invoke-interface {v5, v11}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 898
    .line 899
    .line 900
    move-result-object v11

    .line 901
    invoke-interface {v11}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 902
    .line 903
    .line 904
    move-result-object v11

    .line 905
    :goto_19
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 906
    .line 907
    .line 908
    move-result v13

    .line 909
    if-eqz v13, :cond_37

    .line 910
    .line 911
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 912
    .line 913
    .line 914
    move-result-object v13

    .line 915
    check-cast v13, Lxj/f;

    .line 916
    .line 917
    invoke-virtual {v12, v0, v13}, Luj/X$b;->a(Luj/X;Lxj/f;)Lxj/g;

    .line 918
    .line 919
    .line 920
    move-result-object v13

    .line 921
    invoke-virtual {v8, v13}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 922
    .line 923
    .line 924
    goto :goto_19

    .line 925
    :cond_3b
    invoke-virtual {v0}, Luj/X;->a()V

    .line 926
    .line 927
    .line 928
    new-instance v8, Ljava/util/ArrayList;

    .line 929
    .line 930
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 931
    .line 932
    .line 933
    invoke-virtual {v7}, LDj/d;->iterator()Ljava/util/Iterator;

    .line 934
    .line 935
    .line 936
    move-result-object v7

    .line 937
    :goto_1a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 938
    .line 939
    .line 940
    move-result v9

    .line 941
    if-eqz v9, :cond_3c

    .line 942
    .line 943
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v9

    .line 947
    check-cast v9, Lxj/g;

    .line 948
    .line 949
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 950
    .line 951
    .line 952
    invoke-static {v0, v9, v6}, Luj/e;->d(Luj/X;Lxj/g;Lxj/k;)Ljava/util/List;

    .line 953
    .line 954
    .line 955
    move-result-object v9

    .line 956
    check-cast v9, Ljava/lang/Iterable;

    .line 957
    .line 958
    invoke-static {v9, v8}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 959
    .line 960
    .line 961
    goto :goto_1a

    .line 962
    :cond_3c
    move-object v7, v8

    .line 963
    :goto_1b
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 964
    .line 965
    .line 966
    check-cast v7, Ljava/lang/Iterable;

    .line 967
    .line 968
    new-instance v8, Ljava/util/ArrayList;

    .line 969
    .line 970
    const/16 v9, 0xa

    .line 971
    .line 972
    invoke-static {v7, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 973
    .line 974
    .line 975
    move-result v11

    .line 976
    invoke-direct {v8, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 977
    .line 978
    .line 979
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 980
    .line 981
    .line 982
    move-result-object v7

    .line 983
    :goto_1c
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 984
    .line 985
    .line 986
    move-result v11

    .line 987
    if-eqz v11, :cond_3e

    .line 988
    .line 989
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 990
    .line 991
    .line 992
    move-result-object v11

    .line 993
    check-cast v11, Lxj/g;

    .line 994
    .line 995
    invoke-virtual {v0, v11}, Luj/X;->c(Lxj/f;)Lxj/f;

    .line 996
    .line 997
    .line 998
    move-result-object v12

    .line 999
    invoke-interface {v5, v12}, Lxj/m;->E(Lxj/f;)Luj/H;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v12

    .line 1003
    if-nez v12, :cond_3d

    .line 1004
    .line 1005
    goto :goto_1d

    .line 1006
    :cond_3d
    move-object v11, v12

    .line 1007
    :goto_1d
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    goto :goto_1c

    .line 1011
    :cond_3e
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 1012
    .line 1013
    .line 1014
    move-result v7

    .line 1015
    if-eqz v7, :cond_4a

    .line 1016
    .line 1017
    if-eq v7, v3, :cond_49

    .line 1018
    .line 1019
    new-instance v7, Lxj/a;

    .line 1020
    .line 1021
    invoke-interface {v5, v6}, Lxj/m;->h0(Lxj/k;)I

    .line 1022
    .line 1023
    .line 1024
    move-result v11

    .line 1025
    invoke-direct {v7, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 1026
    .line 1027
    .line 1028
    invoke-interface {v5, v6}, Lxj/m;->h0(Lxj/k;)I

    .line 1029
    .line 1030
    .line 1031
    move-result v11

    .line 1032
    move v12, v4

    .line 1033
    move v13, v12

    .line 1034
    :goto_1e
    if-ge v12, v11, :cond_45

    .line 1035
    .line 1036
    if-nez v13, :cond_40

    .line 1037
    .line 1038
    invoke-interface {v5, v6, v12}, Lxj/m;->d0(Lxj/k;I)Lxj/l;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v13

    .line 1042
    invoke-interface {v5, v13}, Lxj/m;->l0(Lxj/l;)Lxj/q;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v13

    .line 1046
    sget-object v14, Lxj/q;->OUT:Lxj/q;

    .line 1047
    .line 1048
    if-eq v13, v14, :cond_3f

    .line 1049
    .line 1050
    goto :goto_1f

    .line 1051
    :cond_3f
    move v13, v4

    .line 1052
    goto :goto_20

    .line 1053
    :cond_40
    :goto_1f
    move v13, v3

    .line 1054
    :goto_20
    if-nez v13, :cond_44

    .line 1055
    .line 1056
    new-instance v14, Ljava/util/ArrayList;

    .line 1057
    .line 1058
    invoke-static {v8, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 1059
    .line 1060
    .line 1061
    move-result v15

    .line 1062
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 1063
    .line 1064
    .line 1065
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v15

    .line 1069
    :goto_21
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 1070
    .line 1071
    .line 1072
    move-result v16

    .line 1073
    if-eqz v16, :cond_43

    .line 1074
    .line 1075
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v16

    .line 1079
    move/from16 v17, v3

    .line 1080
    .line 1081
    move-object/from16 v3, v16

    .line 1082
    .line 1083
    check-cast v3, Lxj/g;

    .line 1084
    .line 1085
    move/from16 p0, v4

    .line 1086
    .line 1087
    invoke-interface {v5, v3, v12}, Lxj/m;->b0(Lxj/g;I)Lxj/j;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v4

    .line 1091
    if-eqz v4, :cond_42

    .line 1092
    .line 1093
    invoke-interface {v5, v4}, Lxj/m;->D(Lxj/j;)Lxj/q;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v9

    .line 1097
    sget-object v10, Lxj/q;->INV:Lxj/q;

    .line 1098
    .line 1099
    if-ne v9, v10, :cond_41

    .line 1100
    .line 1101
    goto :goto_22

    .line 1102
    :cond_41
    const/4 v4, 0x0

    .line 1103
    :goto_22
    if-eqz v4, :cond_42

    .line 1104
    .line 1105
    invoke-interface {v5, v4}, Lxj/m;->G(Lxj/j;)Luj/o0;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v4

    .line 1109
    if-eqz v4, :cond_42

    .line 1110
    .line 1111
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1112
    .line 1113
    .line 1114
    const/16 v9, 0xa

    .line 1115
    .line 1116
    move/from16 v4, p0

    .line 1117
    .line 1118
    move/from16 v3, v17

    .line 1119
    .line 1120
    goto :goto_21

    .line 1121
    :cond_42
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1122
    .line 1123
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1124
    .line 1125
    const-string v5, "Incorrect type: "

    .line 1126
    .line 1127
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1131
    .line 1132
    .line 1133
    const-string v3, ", subType: "

    .line 1134
    .line 1135
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1136
    .line 1137
    .line 1138
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1139
    .line 1140
    .line 1141
    const-string v1, ", superType: "

    .line 1142
    .line 1143
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v1

    .line 1153
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v1

    .line 1157
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1158
    .line 1159
    .line 1160
    throw v0

    .line 1161
    :cond_43
    move/from16 v17, v3

    .line 1162
    .line 1163
    move/from16 p0, v4

    .line 1164
    .line 1165
    invoke-interface {v5, v14}, Lxj/m;->v(Ljava/util/ArrayList;)Luj/o0;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v3

    .line 1169
    invoke-interface {v5, v3}, Lxj/m;->o(Lxj/f;)Luj/f0;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v3

    .line 1173
    invoke-virtual {v7, v3}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 1174
    .line 1175
    .line 1176
    goto :goto_23

    .line 1177
    :cond_44
    move/from16 v17, v3

    .line 1178
    .line 1179
    move/from16 p0, v4

    .line 1180
    .line 1181
    :goto_23
    add-int/lit8 v12, v12, 0x1

    .line 1182
    .line 1183
    const/16 v9, 0xa

    .line 1184
    .line 1185
    move/from16 v4, p0

    .line 1186
    .line 1187
    move/from16 v3, v17

    .line 1188
    .line 1189
    goto/16 :goto_1e

    .line 1190
    .line 1191
    :cond_45
    move/from16 v17, v3

    .line 1192
    .line 1193
    move/from16 p0, v4

    .line 1194
    .line 1195
    if-nez v13, :cond_46

    .line 1196
    .line 1197
    invoke-static {v0, v7, v2}, Luj/e;->h(Luj/X;Lxj/i;Lxj/g;)Z

    .line 1198
    .line 1199
    .line 1200
    move-result v1

    .line 1201
    if-eqz v1, :cond_46

    .line 1202
    .line 1203
    goto :goto_25

    .line 1204
    :cond_46
    invoke-interface {v8}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v1

    .line 1208
    move/from16 v4, p0

    .line 1209
    .line 1210
    :goto_24
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1211
    .line 1212
    .line 1213
    move-result v3

    .line 1214
    if-eqz v3, :cond_48

    .line 1215
    .line 1216
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v3

    .line 1220
    check-cast v3, Lxj/g;

    .line 1221
    .line 1222
    if-eqz v4, :cond_47

    .line 1223
    .line 1224
    goto :goto_24

    .line 1225
    :cond_47
    invoke-interface {v5, v3}, Lxj/m;->J(Lxj/g;)Lxj/i;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v3

    .line 1229
    invoke-static {v0, v3, v2}, Luj/e;->h(Luj/X;Lxj/i;Lxj/g;)Z

    .line 1230
    .line 1231
    .line 1232
    move-result v3

    .line 1233
    move v4, v3

    .line 1234
    goto :goto_24

    .line 1235
    :cond_48
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1236
    .line 1237
    return v4

    .line 1238
    :cond_49
    invoke-static {v8}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v1

    .line 1242
    check-cast v1, Lxj/g;

    .line 1243
    .line 1244
    invoke-interface {v5, v1}, Lxj/m;->J(Lxj/g;)Lxj/i;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v1

    .line 1248
    invoke-static {v0, v1, v2}, Luj/e;->h(Luj/X;Lxj/i;Lxj/g;)Z

    .line 1249
    .line 1250
    .line 1251
    move-result v0

    .line 1252
    return v0

    .line 1253
    :cond_4a
    move/from16 v17, v3

    .line 1254
    .line 1255
    move/from16 p0, v4

    .line 1256
    .line 1257
    invoke-interface {v5, v1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v2

    .line 1261
    invoke-interface {v5, v2}, Lxj/m;->I(Lxj/k;)Z

    .line 1262
    .line 1263
    .line 1264
    move-result v3

    .line 1265
    if-eqz v3, :cond_4b

    .line 1266
    .line 1267
    invoke-interface {v5, v2}, Lxj/m;->j(Lxj/k;)Z

    .line 1268
    .line 1269
    .line 1270
    move-result v0

    .line 1271
    return v0

    .line 1272
    :cond_4b
    invoke-interface {v5, v1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v2

    .line 1276
    invoke-interface {v5, v2}, Lxj/m;->j(Lxj/k;)Z

    .line 1277
    .line 1278
    .line 1279
    move-result v2

    .line 1280
    if-eqz v2, :cond_4c

    .line 1281
    .line 1282
    :goto_25
    return v17

    .line 1283
    :cond_4c
    invoke-virtual {v0}, Luj/X;->b()V

    .line 1284
    .line 1285
    .line 1286
    iget-object v2, v0, Luj/X;->g:Ljava/util/ArrayDeque;

    .line 1287
    .line 1288
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1289
    .line 1290
    .line 1291
    iget-object v3, v0, Luj/X;->h:LDj/e;

    .line 1292
    .line 1293
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1294
    .line 1295
    .line 1296
    invoke-virtual {v2, v1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 1297
    .line 1298
    .line 1299
    :cond_4d
    :goto_26
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1300
    .line 1301
    .line 1302
    move-result v1

    .line 1303
    if-nez v1, :cond_52

    .line 1304
    .line 1305
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v1

    .line 1309
    check-cast v1, Lxj/g;

    .line 1310
    .line 1311
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1312
    .line 1313
    .line 1314
    invoke-virtual {v3, v1}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 1315
    .line 1316
    .line 1317
    move-result v4

    .line 1318
    if-eqz v4, :cond_4d

    .line 1319
    .line 1320
    invoke-interface {v5, v1}, Lxj/m;->M(Lxj/g;)Z

    .line 1321
    .line 1322
    .line 1323
    move-result v4

    .line 1324
    if-eqz v4, :cond_4e

    .line 1325
    .line 1326
    sget-object v4, Luj/X$b$c;->a:Luj/X$b$c;

    .line 1327
    .line 1328
    goto :goto_27

    .line 1329
    :cond_4e
    sget-object v4, Luj/X$b$b;->a:Luj/X$b$b;

    .line 1330
    .line 1331
    :goto_27
    sget-object v6, Luj/X$b$c;->a:Luj/X$b$c;

    .line 1332
    .line 1333
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1334
    .line 1335
    .line 1336
    move-result v6

    .line 1337
    if-nez v6, :cond_4f

    .line 1338
    .line 1339
    goto :goto_28

    .line 1340
    :cond_4f
    const/4 v4, 0x0

    .line 1341
    :goto_28
    if-nez v4, :cond_50

    .line 1342
    .line 1343
    goto :goto_26

    .line 1344
    :cond_50
    invoke-interface {v5, v1}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v1

    .line 1348
    invoke-interface {v5, v1}, Lxj/m;->n(Lxj/k;)Ljava/util/Collection;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v1

    .line 1352
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v1

    .line 1356
    :goto_29
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1357
    .line 1358
    .line 1359
    move-result v6

    .line 1360
    if-eqz v6, :cond_4d

    .line 1361
    .line 1362
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v6

    .line 1366
    check-cast v6, Lxj/f;

    .line 1367
    .line 1368
    invoke-virtual {v4, v0, v6}, Luj/X$b;->a(Luj/X;Lxj/f;)Lxj/g;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v6

    .line 1372
    invoke-interface {v5, v6}, Lxj/m;->z(Lxj/g;)Luj/Y;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v7

    .line 1376
    invoke-interface {v5, v7}, Lxj/m;->j(Lxj/k;)Z

    .line 1377
    .line 1378
    .line 1379
    move-result v7

    .line 1380
    if-eqz v7, :cond_51

    .line 1381
    .line 1382
    invoke-virtual {v0}, Luj/X;->a()V

    .line 1383
    .line 1384
    .line 1385
    return v17

    .line 1386
    :cond_51
    invoke-virtual {v2, v6}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 1387
    .line 1388
    .line 1389
    goto :goto_29

    .line 1390
    :cond_52
    invoke-virtual {v0}, Luj/X;->a()V

    .line 1391
    .line 1392
    .line 1393
    return p0
.end method

.method public static j(Lvj/b;Lxj/f;Lxj/f;Lxj/k;)Z
    .locals 1

    .line 1
    invoke-interface {p0, p1}, Lxj/m;->E(Lxj/f;)Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lxj/c;

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    check-cast p1, Lxj/c;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lxj/m;->f0(Lxj/c;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_4

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lxj/m;->i0(Lxj/c;)Lvj/m;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p0, v0}, Lxj/m;->t(Lhj/b;)Luj/d0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {p0, v0}, Lxj/m;->p(Lxj/j;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-interface {p0, p1}, Lxj/m;->V(Lxj/c;)Lxj/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v0, Lxj/b;->FOR_SUBTYPING:Lxj/b;

    .line 37
    .line 38
    if-eq p1, v0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-interface {p0, p2}, Lxj/m;->p0(Lxj/f;)Luj/Y;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    instance-of p2, p1, Lxj/p;

    .line 46
    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    check-cast p1, Lxj/p;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 p1, 0x0

    .line 53
    :goto_0
    if-nez p1, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-interface {p0, p1}, Lxj/m;->W(Lxj/p;)LEi/g0;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    invoke-interface {p0, p1, p3}, Lxj/m;->m0(Lxj/l;Lxj/k;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    const/4 p1, 0x1

    .line 67
    if-ne p0, p1, :cond_4

    .line 68
    .line 69
    return p1

    .line 70
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 71
    return p0
.end method
