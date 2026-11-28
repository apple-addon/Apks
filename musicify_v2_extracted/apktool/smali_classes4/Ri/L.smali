.class public abstract LRi/L;
.super Lnj/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRi/L$a;,
        LRi/L$b;
    }
.end annotation


# static fields
.field public static final synthetic m:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:LQi/i;

.field public final c:LRi/v;

.field public final d:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Collection<",
            "LEi/k;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "LRi/c;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "Ldj/f;",
            "Ljava/util/Collection<",
            "LEi/a0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final g:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "Ldj/f;",
            "LEi/U;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "Ldj/f;",
            "Ljava/util/Collection<",
            "LEi/a0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final i:Ltj/i;

.field public final j:Ltj/i;

.field public final k:Ltj/i;

.field public final l:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "Ldj/f;",
            "Ljava/util/List<",
            "LEi/U;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LRi/L;

    .line 4
    .line 5
    const-string v2, "functionNamesLazy"

    .line 6
    .line 7
    const-string v3, "getFunctionNamesLazy()Ljava/util/Set;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "propertyNamesLazy"

    .line 20
    .line 21
    const-string v5, "getPropertyNamesLazy()Ljava/util/Set;"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v5, "classNamesLazy"

    .line 28
    .line 29
    const-string v6, "getClassNamesLazy()Ljava/util/Set;"

    .line 30
    .line 31
    invoke-static {v1, v5, v6, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x3

    .line 36
    new-array v2, v2, [Lvi/l;

    .line 37
    .line 38
    aput-object v0, v2, v4

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    aput-object v3, v2, v0

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    sput-object v2, LRi/L;->m:[Lvi/l;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(LQi/i;LRi/v;)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lnj/m;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LRi/L;->b:LQi/i;

    .line 10
    .line 11
    iput-object p2, p0, LRi/L;->c:LRi/v;

    .line 12
    .line 13
    iget-object p1, p1, LQi/i;->a:LQi/c;

    .line 14
    .line 15
    iget-object p1, p1, LQi/c;->a:Ltj/c;

    .line 16
    .line 17
    new-instance p2, LHi/C;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p2, p0, v0}, LHi/C;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    new-instance v0, Ltj/d;

    .line 27
    .line 28
    invoke-direct {v0, p1, p2}, Ltj/c$h;-><init>(Ltj/c;Loi/a;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LRi/L;->d:Ltj/i;

    .line 32
    .line 33
    new-instance p2, LHi/G;

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    invoke-direct {p2, p0, v0}, LHi/G;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance v0, Ltj/c$h;

    .line 43
    .line 44
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, LRi/L;->e:Ltj/i;

    .line 48
    .line 49
    new-instance p2, LRi/F;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-direct {p2, p0, v0}, LRi/F;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iput-object p2, p0, LRi/L;->f:Ltj/g;

    .line 60
    .line 61
    new-instance p2, LHi/L;

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    invoke-direct {p2, p0, v0}, LHi/L;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iput-object p2, p0, LRi/L;->g:Ltj/h;

    .line 72
    .line 73
    new-instance p2, LRi/G;

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-direct {p2, p0, v0}, LRi/G;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p2}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    iput-object p2, p0, LRi/L;->h:Ltj/g;

    .line 84
    .line 85
    new-instance p2, LRi/H;

    .line 86
    .line 87
    invoke-direct {p2, p0}, LRi/H;-><init>(LRi/L;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    new-instance v0, Ltj/c$h;

    .line 94
    .line 95
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, LRi/L;->i:Ltj/i;

    .line 99
    .line 100
    new-instance p2, LRi/I;

    .line 101
    .line 102
    invoke-direct {p2, p0}, LRi/I;-><init>(LRi/L;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    new-instance v0, Ltj/c$h;

    .line 109
    .line 110
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, LRi/L;->j:Ltj/i;

    .line 114
    .line 115
    new-instance p2, LHi/d0;

    .line 116
    .line 117
    const/4 v0, 0x1

    .line 118
    invoke-direct {p2, p0, v0}, LHi/d0;-><init>(Ljava/lang/Object;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    new-instance v0, Ltj/c$h;

    .line 125
    .line 126
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p0, LRi/L;->k:Ltj/i;

    .line 130
    .line 131
    new-instance p2, LRi/J;

    .line 132
    .line 133
    const/4 v0, 0x0

    .line 134
    invoke-direct {p2, p0, v0}, LRi/J;-><init>(Ljava/lang/Object;I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iput-object p1, p0, LRi/L;->l:Ltj/g;

    .line 142
    .line 143
    return-void
.end method

.method public static l(LUi/q;LQi/i;)Luj/z;
    .locals 4

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LUi/p;->i()LKi/t;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, LKi/t;->a:Ljava/lang/Class;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Class;->isAnnotation()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    sget-object v1, Luj/l0;->COMMON:Luj/l0;

    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static {v1, v0, v3, v2}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p0}, LUi/q;->y()LKi/G;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object p1, p1, LQi/i;->d:LSi/d;

    .line 29
    .line 30
    invoke-virtual {p1, p0, v0}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static u(LQi/i;LHi/D;Ljava/util/List;)LRi/L$b;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "jValueParameters"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object v2, v1

    .line 11
    check-cast v2, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-static {v2}, Lbi/v;->T0(Ljava/lang/Iterable;)Lbi/B;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Ljava/util/ArrayList;

    .line 18
    .line 19
    const/16 v4, 0xa

    .line 20
    .line 21
    invoke-static {v2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Lbi/B;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v4, 0x0

    .line 33
    move v5, v4

    .line 34
    :goto_0
    move-object v6, v2

    .line 35
    check-cast v6, Lbi/C;

    .line 36
    .line 37
    iget-object v7, v6, Lbi/C;->a:Ljava/util/Iterator;

    .line 38
    .line 39
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_6

    .line 44
    .line 45
    invoke-virtual {v6}, Lbi/C;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    check-cast v6, Lbi/A;

    .line 50
    .line 51
    iget v10, v6, Lbi/A;->a:I

    .line 52
    .line 53
    iget-object v6, v6, Lbi/A;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v6, LUi/z;

    .line 56
    .line 57
    invoke-static {v0, v6}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    sget-object v7, Luj/l0;->COMMON:Luj/l0;

    .line 62
    .line 63
    const/4 v8, 0x7

    .line 64
    const/4 v9, 0x0

    .line 65
    invoke-static {v7, v4, v9, v8}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-interface {v6}, LUi/z;->d()Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    iget-object v12, v0, LQi/i;->a:LQi/c;

    .line 74
    .line 75
    const/4 v13, 0x1

    .line 76
    iget-object v14, v0, LQi/i;->d:LSi/d;

    .line 77
    .line 78
    iget-object v15, v12, LQi/c;->o:LHi/N;

    .line 79
    .line 80
    if-eqz v8, :cond_2

    .line 81
    .line 82
    invoke-interface {v6}, LUi/z;->getType()LUi/w;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    instance-of v4, v8, LUi/f;

    .line 87
    .line 88
    if-eqz v4, :cond_0

    .line 89
    .line 90
    move-object v9, v8

    .line 91
    check-cast v9, LUi/f;

    .line 92
    .line 93
    :cond_0
    if-eqz v9, :cond_1

    .line 94
    .line 95
    invoke-virtual {v14, v9, v7, v13}, LSi/d;->c(LUi/f;LSi/a;Z)Luj/o0;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    iget-object v7, v15, LHi/N;->d:LBi/m;

    .line 100
    .line 101
    invoke-virtual {v7, v4}, LBi/m;->f(Luj/z;)Luj/z;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    new-instance v8, Lkotlin/Pair;

    .line 106
    .line 107
    invoke-direct {v8, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 112
    .line 113
    new-instance v1, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string v2, "Vararg parameter should be an array: "

    .line 116
    .line 117
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :cond_2
    invoke-interface {v6}, LUi/z;->getType()LUi/w;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v14, v4, v7}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    new-instance v8, Lkotlin/Pair;

    .line 140
    .line 141
    invoke-direct {v8, v4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :goto_1
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    check-cast v4, Luj/z;

    .line 149
    .line 150
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    move-object/from16 v17, v7

    .line 155
    .line 156
    check-cast v17, Luj/z;

    .line 157
    .line 158
    invoke-virtual/range {p1 .. p1}, LHi/s;->getName()Ldj/f;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    invoke-virtual {v7}, Ldj/f;->e()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    const-string v8, "equals"

    .line 167
    .line 168
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-eqz v7, :cond_3

    .line 173
    .line 174
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-ne v7, v13, :cond_3

    .line 179
    .line 180
    iget-object v7, v15, LHi/N;->d:LBi/m;

    .line 181
    .line 182
    invoke-virtual {v7}, LBi/m;->p()Luj/H;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    invoke-virtual {v7, v4}, Luj/z;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    if-eqz v7, :cond_3

    .line 191
    .line 192
    const-string v7, "other"

    .line 193
    .line 194
    invoke-static {v7}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    goto :goto_2

    .line 199
    :cond_3
    invoke-interface {v6}, LUi/z;->getName()Ldj/f;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    if-nez v7, :cond_4

    .line 204
    .line 205
    move v5, v13

    .line 206
    :cond_4
    if-nez v7, :cond_5

    .line 207
    .line 208
    new-instance v7, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const-string v8, "p"

    .line 211
    .line 212
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    invoke-static {v7}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    :cond_5
    :goto_2
    new-instance v8, LHi/e0;

    .line 227
    .line 228
    iget-object v9, v12, LQi/c;->j:LJi/k;

    .line 229
    .line 230
    invoke-virtual {v9, v6}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 231
    .line 232
    .line 233
    move-result-object v18

    .line 234
    const/4 v15, 0x0

    .line 235
    const/16 v16, 0x0

    .line 236
    .line 237
    const/4 v9, 0x0

    .line 238
    const/4 v14, 0x0

    .line 239
    move-object v13, v4

    .line 240
    move-object v12, v7

    .line 241
    move-object v7, v8

    .line 242
    move-object/from16 v8, p1

    .line 243
    .line 244
    invoke-direct/range {v7 .. v18}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    const/4 v4, 0x0

    .line 251
    goto/16 :goto_0

    .line 252
    .line 253
    :cond_6
    invoke-static {v3}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-instance v1, LRi/L$b;

    .line 258
    .line 259
    invoke-direct {v1, v0, v5}, LRi/L$b;-><init>(Ljava/util/List;Z)V

    .line 260
    .line 261
    .line 262
    return-object v1
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LRi/L;->m:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LRi/L;->i:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Set;

    .line 13
    .line 14
    return-object p0
.end method

.method public b(Ldj/f;LMi/c;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRi/L;->c()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object p0, p0, LRi/L;->l:Ltj/g;

    .line 25
    .line 26
    check-cast p0, Ltj/c$k;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/util/Collection;

    .line 33
    .line 34
    return-object p0
.end method

.method public final c()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LRi/L;->m:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LRi/L;->j:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Set;

    .line 13
    .line 14
    return-object p0
.end method

.method public d(Lnj/d;Loi/l;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnj/d;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "LEi/k;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p2, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/L;->d:Ltj/i;

    .line 7
    .line 8
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Collection;

    .line 13
    .line 14
    return-object p0
.end method

.method public final e()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LRi/L;->m:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LRi/L;->k:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Set;

    .line 13
    .line 14
    return-object p0
.end method

.method public f(Ldj/f;LMi/a;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "LMi/a;",
            ")",
            "Ljava/util/Collection<",
            "LEi/a0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LRi/L;->a()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object p0, p0, LRi/L;->h:Ltj/g;

    .line 25
    .line 26
    check-cast p0, Ltj/c$k;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/util/Collection;

    .line 33
    .line 34
    return-object p0
.end method

.method public abstract h(Lnj/d;Lnj/k;)Ljava/util/Set;
.end method

.method public abstract i(Lnj/d;Lnj/k;)Ljava/util/Set;
.end method

.method public j(Ldj/f;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract k()LRi/c;
.end method

.method public abstract m(Ljava/util/LinkedHashSet;Ldj/f;)V
.end method

.method public abstract n(Ldj/f;Ljava/util/ArrayList;)V
.end method

.method public abstract o(Lnj/d;)Ljava/util/Set;
.end method

.method public abstract p()LEi/X;
.end method

.method public abstract q()LEi/k;
.end method

.method public r(LPi/e;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public abstract s(LUi/q;Ljava/util/ArrayList;Luj/z;Ljava/util/List;)LRi/L$a;
.end method

.method public final t(LUi/q;)LPi/e;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "method"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, LRi/L;->b:LQi/i;

    .line 11
    .line 12
    invoke-static {v2, v1}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v0}, LRi/L;->q()LEi/k;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-interface {v1}, LUi/s;->getName()Ldj/f;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    iget-object v6, v2, LQi/i;->a:LQi/c;

    .line 25
    .line 26
    iget-object v6, v6, LQi/c;->j:LJi/k;

    .line 27
    .line 28
    invoke-virtual {v6, v1}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    iget-object v7, v0, LRi/L;->e:Ltj/i;

    .line 33
    .line 34
    invoke-interface {v7}, Loi/a;->invoke()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    check-cast v7, LRi/c;

    .line 39
    .line 40
    invoke-interface {v1}, LUi/s;->getName()Ldj/f;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    invoke-interface {v7, v8}, LRi/c;->f(Ldj/f;)LUi/v;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    const/4 v8, 0x0

    .line 49
    if-eqz v7, :cond_0

    .line 50
    .line 51
    invoke-interface {v1}, LUi/q;->g()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    check-cast v7, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_0

    .line 62
    .line 63
    const/4 v7, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    move v7, v8

    .line 66
    :goto_0
    invoke-static {v4, v3, v5, v6, v7}, LPi/e;->b1(LEi/k;LQi/f;Ldj/f;LTi/a;Z)LPi/e;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    const-string v3, "<this>"

    .line 71
    .line 72
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v3, v2, LQi/i;->c:Ljava/lang/Object;

    .line 76
    .line 77
    iget-object v4, v2, LQi/i;->a:LQi/c;

    .line 78
    .line 79
    new-instance v5, LQi/j;

    .line 80
    .line 81
    invoke-direct {v5, v2, v9, v1, v8}, LQi/j;-><init>(LQi/i;LEi/l;LUi/y;I)V

    .line 82
    .line 83
    .line 84
    new-instance v2, LQi/i;

    .line 85
    .line 86
    invoke-direct {v2, v4, v5, v3}, LQi/i;-><init>(LQi/c;LQi/k;Lai/k;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v1}, LUi/y;->getTypeParameters()Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    new-instance v4, Ljava/util/ArrayList;

    .line 94
    .line 95
    const/16 v5, 0xa

    .line 96
    .line 97
    invoke-static {v3, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_1

    .line 113
    .line 114
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    check-cast v5, LUi/x;

    .line 119
    .line 120
    iget-object v6, v2, LQi/i;->b:LQi/k;

    .line 121
    .line 122
    invoke-interface {v6, v5}, LQi/k;->a(LUi/x;)LEi/g0;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_1
    invoke-interface {v1}, LUi/q;->g()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-static {v2, v9, v3}, LRi/L;->u(LQi/i;LHi/D;Ljava/util/List;)LRi/L$b;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-static {v1, v2}, LRi/L;->l(LUi/q;LQi/i;)Luj/z;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    iget-object v6, v3, LRi/L$b;->a:Ljava/util/List;

    .line 146
    .line 147
    invoke-virtual {v0, v1, v4, v5, v6}, LRi/L;->s(LUi/q;Ljava/util/ArrayList;Luj/z;Ljava/util/List;)LRi/L$a;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-virtual {v0}, LRi/L;->p()LEi/X;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    sget-object v12, Lbi/x;->a:Lbi/x;

    .line 156
    .line 157
    sget-object v0, LEi/B;->Companion:LEi/B$a;

    .line 158
    .line 159
    invoke-interface {v1}, LUi/r;->isAbstract()Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    invoke-interface {v1}, LUi/r;->isFinal()Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    if-eqz v5, :cond_2

    .line 171
    .line 172
    sget-object v0, LEi/B;->ABSTRACT:LEi/B;

    .line 173
    .line 174
    :goto_2
    move-object/from16 v16, v0

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_2
    if-nez v6, :cond_3

    .line 178
    .line 179
    sget-object v0, LEi/B;->OPEN:LEi/B;

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_3
    sget-object v0, LEi/B;->FINAL:LEi/B;

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :goto_3
    invoke-interface {v1}, LUi/r;->getVisibility()LEi/q0;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-static {v0}, LNi/L;->a(LEi/q0;)LEi/r;

    .line 190
    .line 191
    .line 192
    move-result-object v17

    .line 193
    sget-object v18, Lbi/y;->a:Lbi/y;

    .line 194
    .line 195
    iget-object v13, v4, LRi/L$a;->c:Ljava/util/ArrayList;

    .line 196
    .line 197
    iget-object v14, v4, LRi/L$a;->b:Ljava/util/List;

    .line 198
    .line 199
    iget-object v15, v4, LRi/L$a;->a:Luj/z;

    .line 200
    .line 201
    const/4 v10, 0x0

    .line 202
    invoke-virtual/range {v9 .. v18}, LPi/e;->a1(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;Ljava/util/Map;)LHi/X;

    .line 203
    .line 204
    .line 205
    iget-boolean v0, v3, LRi/L$b;->b:Z

    .line 206
    .line 207
    invoke-virtual {v9, v8, v0}, LPi/e;->c1(ZZ)V

    .line 208
    .line 209
    .line 210
    iget-object v0, v4, LRi/L$a;->d:Ljava/util/List;

    .line 211
    .line 212
    check-cast v0, Ljava/util/Collection;

    .line 213
    .line 214
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_4

    .line 219
    .line 220
    return-object v9

    .line 221
    :cond_4
    iget-object v0, v2, LQi/i;->a:LQi/c;

    .line 222
    .line 223
    iget-object v0, v0, LQi/c;->e:LOi/n$a;

    .line 224
    .line 225
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 229
    .line 230
    const-string v1, "Should not be called"

    .line 231
    .line 232
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Lazy scope for "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LRi/L;->q()LEi/k;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
