.class public final Landroidx/navigation/fragment/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/fragment/app/G$p;


# instance fields
.field public final synthetic a:LO4/w$a;

.field public final synthetic b:Landroidx/navigation/fragment/FragmentNavigator;


# direct methods
.method public constructor <init>(LO4/w$a;Landroidx/navigation/fragment/FragmentNavigator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/g;->a:LO4/w$a;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/navigation/fragment/g;->b:Landroidx/navigation/fragment/FragmentNavigator;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/o;Z)V
    .locals 10

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/navigation/fragment/g;->a:LO4/w$a;

    .line 7
    .line 8
    iget-object v1, v0, LO4/U;->e:LQj/l0;

    .line 9
    .line 10
    iget-object v1, v1, LQj/l0;->a:LQj/j0;

    .line 11
    .line 12
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/util/Collection;

    .line 17
    .line 18
    iget-object v2, v0, LO4/U;->f:LQj/l0;

    .line 19
    .line 20
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 21
    .line 22
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-static {v2, v1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :cond_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x0

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    move-object v4, v2

    .line 52
    check-cast v4, LO4/s;

    .line 53
    .line 54
    iget-object v4, v4, LO4/s;->f:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v2, v3

    .line 68
    :goto_0
    check-cast v2, LO4/s;

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    const/4 v4, 0x0

    .line 72
    iget-object p0, p0, Landroidx/navigation/fragment/g;->b:Landroidx/navigation/fragment/FragmentNavigator;

    .line 73
    .line 74
    if-eqz p2, :cond_2

    .line 75
    .line 76
    iget-object v5, p0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_2

    .line 83
    .line 84
    invoke-virtual {p1}, Landroidx/fragment/app/o;->isRemoving()Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_2

    .line 89
    .line 90
    move v5, v1

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    move v5, v4

    .line 93
    :goto_1
    iget-object v6, p0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    :cond_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_4

    .line 104
    .line 105
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    move-object v8, v7

    .line 110
    check-cast v8, Lkotlin/Pair;

    .line 111
    .line 112
    invoke-virtual {v8}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    if-eqz v8, :cond_3

    .line 125
    .line 126
    move-object v3, v7

    .line 127
    :cond_4
    check-cast v3, Lkotlin/Pair;

    .line 128
    .line 129
    if-eqz v3, :cond_5

    .line 130
    .line 131
    iget-object v6, p0, Landroidx/navigation/fragment/FragmentNavigator;->f:Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    :cond_5
    if-nez v5, :cond_6

    .line 137
    .line 138
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_6

    .line 143
    .line 144
    invoke-virtual {p1}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    :cond_6
    if-eqz v3, :cond_7

    .line 151
    .line 152
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    check-cast v3, Ljava/lang/Boolean;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-ne v3, v1, :cond_7

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_7
    move v1, v4

    .line 166
    :goto_2
    if-nez p2, :cond_9

    .line 167
    .line 168
    if-nez v1, :cond_9

    .line 169
    .line 170
    if-eqz v2, :cond_8

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_8
    const-string p0, "The fragment "

    .line 174
    .line 175
    const-string p2, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."

    .line 176
    .line 177
    invoke-static {p0, p1, p2}, LA/b;->d(Ljava/lang/String;Landroidx/fragment/app/o;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 182
    .line 183
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p1

    .line 191
    :cond_9
    :goto_3
    if-eqz v2, :cond_b

    .line 192
    .line 193
    invoke-virtual {p0, p1, v2, v0}, Landroidx/navigation/fragment/FragmentNavigator;->l(Landroidx/fragment/app/o;LO4/s;LO4/w$a;)V

    .line 194
    .line 195
    .line 196
    if-eqz v5, :cond_b

    .line 197
    .line 198
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 199
    .line 200
    .line 201
    move-result p0

    .line 202
    if-eqz p0, :cond_a

    .line 203
    .line 204
    invoke-virtual {p1}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2}, LO4/s;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    :cond_a
    invoke-virtual {v0, v2, v4}, LO4/U;->f(LO4/s;Z)V

    .line 211
    .line 212
    .line 213
    :cond_b
    return-void
.end method

.method public final b(Landroidx/fragment/app/o;Z)V
    .locals 4

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_3

    .line 7
    .line 8
    iget-object p2, p0, Landroidx/navigation/fragment/g;->a:LO4/w$a;

    .line 9
    .line 10
    iget-object v0, p2, LO4/U;->e:LQj/l0;

    .line 11
    .line 12
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 13
    .line 14
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    move-object v2, v1

    .line 39
    check-cast v2, LO4/s;

    .line 40
    .line 41
    iget-object v2, v2, LO4/s;->f:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v1, 0x0

    .line 55
    :goto_0
    check-cast v1, LO4/s;

    .line 56
    .line 57
    iget-object p0, p0, Landroidx/navigation/fragment/g;->b:Landroidx/navigation/fragment/FragmentNavigator;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {}, Landroidx/navigation/fragment/FragmentNavigator;->n()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    :cond_2
    if-eqz v1, :cond_3

    .line 75
    .line 76
    invoke-virtual {p2, v1}, LO4/w$a;->g(LO4/s;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public final c()V
    .locals 0

    .line 1
    return-void
.end method
