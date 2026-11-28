.class public abstract Lzd/d;
.super Lzd/U;
.source "MusicApp"

# interfaces
.implements Lxd/h;
.implements Lxd/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "Ljava/lang/Object;",
        ">;",
        "Lxd/h;",
        "Lxd/l;"
    }
.end annotation


# static fields
.field public static final l:[Lxd/c;


# instance fields
.field public final c:Lod/g;

.field public final d:[Lxd/c;

.field public final e:[Lxd/c;

.field public final f:Lxd/a;

.field public final g:Ljava/lang/Object;

.field public final h:Lud/g;

.field public final j:Lyd/j;

.field public final k:Lhd/i$c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lod/r;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "#object-ref"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lod/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    new-array v0, v0, [Lxd/c;

    .line 11
    .line 12
    sput-object v0, Lzd/d;->l:[Lxd/c;

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>(Lod/g;Lxd/e;[Lxd/c;[Lxd/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lzd/U;-><init>(Lod/g;)V

    .line 2
    iput-object p1, p0, Lzd/d;->c:Lod/g;

    .line 3
    iput-object p3, p0, Lzd/d;->d:[Lxd/c;

    .line 4
    iput-object p4, p0, Lzd/d;->e:[Lxd/c;

    const/4 p1, 0x0

    if-nez p2, :cond_0

    .line 5
    iput-object p1, p0, Lzd/d;->h:Lud/g;

    .line 6
    iput-object p1, p0, Lzd/d;->f:Lxd/a;

    .line 7
    iput-object p1, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lzd/d;->j:Lyd/j;

    .line 9
    iput-object p1, p0, Lzd/d;->k:Lhd/i$c;

    return-void

    .line 10
    :cond_0
    iget-object p3, p2, Lxd/e;->g:Lud/g;

    .line 11
    iput-object p3, p0, Lzd/d;->h:Lud/g;

    .line 12
    iget-object p3, p2, Lxd/e;->e:Lxd/a;

    .line 13
    iput-object p3, p0, Lzd/d;->f:Lxd/a;

    .line 14
    iget-object p3, p2, Lxd/e;->f:Ljava/lang/Object;

    .line 15
    iput-object p3, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 16
    iget-object p3, p2, Lxd/e;->h:Lyd/j;

    .line 17
    iput-object p3, p0, Lzd/d;->j:Lyd/j;

    .line 18
    iget-object p2, p2, Lxd/e;->a:Lud/n;

    invoke-virtual {p2}, Lud/n;->b()Lhd/i$d;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_0

    .line 19
    :cond_1
    iget-object p1, p2, Lhd/i$d;->b:Lhd/i$c;

    :goto_0
    iput-object p1, p0, Lzd/d;->k:Lhd/i$c;

    return-void
.end method

.method public constructor <init>(Lzd/d;LBd/n;)V
    .locals 2

    .line 49
    iget-object v0, p1, Lzd/d;->d:[Lxd/c;

    invoke-static {v0, p2}, Lzd/d;->s([Lxd/c;LBd/n;)[Lxd/c;

    move-result-object v0

    iget-object v1, p1, Lzd/d;->e:[Lxd/c;

    invoke-static {v1, p2}, Lzd/d;->s([Lxd/c;LBd/n;)[Lxd/c;

    move-result-object p2

    .line 50
    iget-object v1, p1, Lzd/U;->a:Ljava/lang/Class;

    invoke-direct {p0, v1}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 51
    iget-object v1, p1, Lzd/d;->c:Lod/g;

    iput-object v1, p0, Lzd/d;->c:Lod/g;

    .line 52
    iput-object v0, p0, Lzd/d;->d:[Lxd/c;

    .line 53
    iput-object p2, p0, Lzd/d;->e:[Lxd/c;

    .line 54
    iget-object p2, p1, Lzd/d;->h:Lud/g;

    iput-object p2, p0, Lzd/d;->h:Lud/g;

    .line 55
    iget-object p2, p1, Lzd/d;->f:Lxd/a;

    iput-object p2, p0, Lzd/d;->f:Lxd/a;

    .line 56
    iget-object p2, p1, Lzd/d;->j:Lyd/j;

    iput-object p2, p0, Lzd/d;->j:Lyd/j;

    .line 57
    iget-object p2, p1, Lzd/d;->g:Ljava/lang/Object;

    iput-object p2, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 58
    iget-object p1, p1, Lzd/d;->k:Lhd/i$c;

    iput-object p1, p0, Lzd/d;->k:Lhd/i$c;

    return-void
.end method

.method public constructor <init>(Lzd/d;Ljava/util/Set;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/d;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 29
    iget-object v0, p1, Lzd/U;->a:Ljava/lang/Class;

    invoke-direct {p0, v0}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 30
    iget-object v0, p1, Lzd/d;->c:Lod/g;

    iput-object v0, p0, Lzd/d;->c:Lod/g;

    .line 31
    iget-object v0, p1, Lzd/d;->d:[Lxd/c;

    .line 32
    iget-object v1, p1, Lzd/d;->e:[Lxd/c;

    .line 33
    array-length v2, v0

    .line 34
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    if-nez v1, :cond_0

    move-object v5, v4

    goto :goto_0

    .line 35
    :cond_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    const/4 v6, 0x0

    :goto_1
    if-ge v6, v2, :cond_3

    .line 36
    aget-object v7, v0, v6

    .line 37
    iget-object v8, v7, Lxd/c;->c:Ljd/e;

    .line 38
    iget-object v8, v8, Ljd/e;->a:Ljava/lang/String;

    .line 39
    invoke-interface {p2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_2

    .line 40
    :cond_1
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v1, :cond_2

    .line 41
    aget-object v7, v1, v6

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 42
    :cond_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p2

    new-array p2, p2, [Lxd/c;

    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lxd/c;

    iput-object p2, p0, Lzd/d;->d:[Lxd/c;

    if-nez v5, :cond_4

    goto :goto_3

    .line 43
    :cond_4
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result p2

    new-array p2, p2, [Lxd/c;

    invoke-virtual {v5, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    move-object v4, p2

    check-cast v4, [Lxd/c;

    :goto_3
    iput-object v4, p0, Lzd/d;->e:[Lxd/c;

    .line 44
    iget-object p2, p1, Lzd/d;->h:Lud/g;

    iput-object p2, p0, Lzd/d;->h:Lud/g;

    .line 45
    iget-object p2, p1, Lzd/d;->f:Lxd/a;

    iput-object p2, p0, Lzd/d;->f:Lxd/a;

    .line 46
    iget-object p2, p1, Lzd/d;->j:Lyd/j;

    iput-object p2, p0, Lzd/d;->j:Lyd/j;

    .line 47
    iget-object p2, p1, Lzd/d;->g:Ljava/lang/Object;

    iput-object p2, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 48
    iget-object p1, p1, Lzd/d;->k:Lhd/i$c;

    iput-object p1, p0, Lzd/d;->k:Lhd/i$c;

    return-void
.end method

.method public constructor <init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V
    .locals 1

    .line 20
    iget-object v0, p1, Lzd/U;->a:Ljava/lang/Class;

    invoke-direct {p0, v0}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 21
    iget-object v0, p1, Lzd/d;->c:Lod/g;

    iput-object v0, p0, Lzd/d;->c:Lod/g;

    .line 22
    iget-object v0, p1, Lzd/d;->d:[Lxd/c;

    iput-object v0, p0, Lzd/d;->d:[Lxd/c;

    .line 23
    iget-object v0, p1, Lzd/d;->e:[Lxd/c;

    iput-object v0, p0, Lzd/d;->e:[Lxd/c;

    .line 24
    iget-object v0, p1, Lzd/d;->h:Lud/g;

    iput-object v0, p0, Lzd/d;->h:Lud/g;

    .line 25
    iget-object v0, p1, Lzd/d;->f:Lxd/a;

    iput-object v0, p0, Lzd/d;->f:Lxd/a;

    .line 26
    iput-object p2, p0, Lzd/d;->j:Lyd/j;

    .line 27
    iput-object p3, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 28
    iget-object p1, p1, Lzd/d;->k:Lhd/i$c;

    iput-object p1, p0, Lzd/d;->k:Lhd/i$c;

    return-void
.end method

.method public static final s([Lxd/c;LBd/n;)[Lxd/c;
    .locals 4

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    sget-object v0, LBd/n;->a:LBd/n$b;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    array-length v0, p0

    .line 14
    new-array v1, v0, [Lxd/c;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    if-ge v2, v0, :cond_2

    .line 18
    .line 19
    aget-object v3, p0, v2

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3, p1}, Lxd/c;->h(LBd/n;)Lxd/c;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    aput-object v3, v1, v2

    .line 28
    .line 29
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return-object v1

    .line 33
    :cond_3
    :goto_1
    return-object p0
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    iget-object v2, v1, Lod/w;->a:Lod/u;

    .line 8
    .line 9
    invoke-virtual {v2}, Lqd/f;->c()Lod/a;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v8, :cond_0

    .line 15
    .line 16
    invoke-interface {v8}, Lod/c;->a()Lud/g;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v5, v4

    .line 22
    :goto_0
    iget-object v6, v0, Lzd/U;->a:Ljava/lang/Class;

    .line 23
    .line 24
    invoke-static {v1, v8, v6}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    const/4 v9, 0x1

    .line 29
    iget-object v10, v0, Lzd/d;->k:Lhd/i$c;

    .line 30
    .line 31
    const/4 v11, 0x0

    .line 32
    if-eqz v7, :cond_6

    .line 33
    .line 34
    sget-object v12, Lhd/i$c;->ANY:Lhd/i$c;

    .line 35
    .line 36
    iget-object v13, v7, Lhd/i$d;->b:Lhd/i$c;

    .line 37
    .line 38
    if-eq v13, v12, :cond_6

    .line 39
    .line 40
    if-eq v13, v12, :cond_7

    .line 41
    .line 42
    if-eq v13, v10, :cond_7

    .line 43
    .line 44
    invoke-virtual {v6}, Ljava/lang/Class;->isEnum()Z

    .line 45
    .line 46
    .line 47
    move-result v12

    .line 48
    iget-object v14, v0, Lzd/d;->c:Lod/g;

    .line 49
    .line 50
    if-eqz v12, :cond_2

    .line 51
    .line 52
    sget-object v12, Lzd/d$a;->a:[I

    .line 53
    .line 54
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v15

    .line 58
    aget v12, v12, v15

    .line 59
    .line 60
    if-eq v12, v9, :cond_1

    .line 61
    .line 62
    const/4 v15, 0x2

    .line 63
    if-eq v12, v15, :cond_1

    .line 64
    .line 65
    const/4 v15, 0x3

    .line 66
    if-eq v12, v15, :cond_1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    invoke-virtual {v2, v14}, Lqd/f;->f(Lod/g;)Lud/n;

    .line 70
    .line 71
    .line 72
    iget-object v0, v14, Lod/g;->b:Ljava/lang/Class;

    .line 73
    .line 74
    invoke-static {v2, v0}, LBd/i;->a(Lqd/f;Ljava/lang/Class;)LBd/i;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v0, v7, v9, v4}, Lzd/m;->o(Ljava/lang/Class;Lhd/i$d;ZLjava/lang/Boolean;)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v3, Lzd/m;

    .line 83
    .line 84
    invoke-direct {v3, v2, v0}, Lzd/m;-><init>(LBd/i;Ljava/lang/Boolean;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v3, v8}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0

    .line 92
    :cond_2
    sget-object v7, Lhd/i$c;->NATURAL:Lhd/i$c;

    .line 93
    .line 94
    if-ne v13, v7, :cond_7

    .line 95
    .line 96
    invoke-virtual {v14}, Lod/g;->z1()Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-eqz v7, :cond_3

    .line 101
    .line 102
    const-class v7, Ljava/util/Map;

    .line 103
    .line 104
    invoke-virtual {v7, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_3

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    const-class v7, Ljava/util/Map$Entry;

    .line 112
    .line 113
    invoke-virtual {v7, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    if-eqz v12, :cond_7

    .line 118
    .line 119
    invoke-virtual {v14, v7}, Lod/g;->j1(Ljava/lang/Class;)Lod/g;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v2, v11}, Lod/g;->h1(I)Lod/g;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    if-nez v3, :cond_4

    .line 128
    .line 129
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    :cond_4
    move-object v4, v3

    .line 134
    invoke-virtual {v2, v9}, Lod/g;->h1(I)Lod/g;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    if-nez v2, :cond_5

    .line 139
    .line 140
    invoke-static {}, LAd/n;->j()LAd/k;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    :cond_5
    move-object v5, v2

    .line 145
    new-instance v2, Lyd/i;

    .line 146
    .line 147
    const/4 v7, 0x0

    .line 148
    iget-object v3, v0, Lzd/d;->c:Lod/g;

    .line 149
    .line 150
    const/4 v6, 0x0

    .line 151
    invoke-direct/range {v2 .. v8}, Lyd/i;-><init>(Lod/g;Lod/g;Lod/g;ZLvd/d;Lod/c;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v2, v8}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    return-object v0

    .line 159
    :cond_6
    move-object v13, v4

    .line 160
    :cond_7
    :goto_1
    iget-object v7, v0, Lzd/d;->j:Lyd/j;

    .line 161
    .line 162
    if-eqz v5, :cond_14

    .line 163
    .line 164
    invoke-virtual {v3, v5}, Lod/a;->x(Lde/f;)Lhd/n$a;

    .line 165
    .line 166
    .line 167
    move-result-object v12

    .line 168
    if-eqz v12, :cond_9

    .line 169
    .line 170
    iget-boolean v14, v12, Lhd/n$a;->c:Z

    .line 171
    .line 172
    if-eqz v14, :cond_8

    .line 173
    .line 174
    sget-object v12, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_8
    iget-object v12, v12, Lhd/n$a;->a:Ljava/util/Set;

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_9
    move-object v12, v4

    .line 181
    :goto_2
    invoke-virtual {v3, v5}, Lod/a;->r(Lde/f;)Lud/v;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    if-nez v14, :cond_c

    .line 186
    .line 187
    if-eqz v7, :cond_b

    .line 188
    .line 189
    invoke-virtual {v3, v5, v4}, Lod/a;->s(Lde/f;Lud/v;)Lud/v;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    if-eqz v2, :cond_b

    .line 194
    .line 195
    iget-boolean v6, v7, Lyd/j;->e:Z

    .line 196
    .line 197
    iget-boolean v2, v2, Lud/v;->e:Z

    .line 198
    .line 199
    if-ne v2, v6, :cond_a

    .line 200
    .line 201
    move-object v14, v7

    .line 202
    goto :goto_3

    .line 203
    :cond_a
    new-instance v14, Lyd/j;

    .line 204
    .line 205
    iget-object v6, v7, Lyd/j;->c:Lhd/G;

    .line 206
    .line 207
    iget-object v9, v7, Lyd/j;->d:Lod/l;

    .line 208
    .line 209
    iget-object v15, v7, Lyd/j;->a:Lod/g;

    .line 210
    .line 211
    iget-object v11, v7, Lyd/j;->b:Ljd/e;

    .line 212
    .line 213
    move/from16 v19, v2

    .line 214
    .line 215
    move-object/from16 v17, v6

    .line 216
    .line 217
    move-object/from16 v18, v9

    .line 218
    .line 219
    move-object/from16 v16, v11

    .line 220
    .line 221
    invoke-direct/range {v14 .. v19}, Lyd/j;-><init>(Lod/g;Ljd/e;Lhd/G;Lod/l;Z)V

    .line 222
    .line 223
    .line 224
    :goto_3
    move-object/from16 v18, v4

    .line 225
    .line 226
    :goto_4
    move-object/from16 v20, v10

    .line 227
    .line 228
    goto/16 :goto_7

    .line 229
    .line 230
    :cond_b
    move-object/from16 v18, v4

    .line 231
    .line 232
    move-object v14, v7

    .line 233
    goto :goto_4

    .line 234
    :cond_c
    invoke-virtual {v3, v5, v14}, Lod/a;->s(Lde/f;Lud/v;)Lud/v;

    .line 235
    .line 236
    .line 237
    move-result-object v14

    .line 238
    iget-object v15, v14, Lud/v;->b:Ljava/lang/Class;

    .line 239
    .line 240
    if-nez v15, :cond_d

    .line 241
    .line 242
    move-object v9, v4

    .line 243
    move/from16 v17, v11

    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_d
    invoke-virtual {v1}, Lod/w;->o()LAd/n;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    move/from16 v17, v11

    .line 251
    .line 252
    sget-object v11, LAd/n;->d:LAd/m;

    .line 253
    .line 254
    invoke-virtual {v9, v4, v15, v11}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 255
    .line 256
    .line 257
    move-result-object v9

    .line 258
    :goto_5
    invoke-virtual {v1}, Lod/w;->o()LAd/n;

    .line 259
    .line 260
    .line 261
    move-result-object v11

    .line 262
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    const-class v11, Lhd/G;

    .line 266
    .line 267
    invoke-static {v11, v9}, LAd/n;->h(Ljava/lang/Class;Lod/g;)[Lod/g;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    aget-object v9, v9, v17

    .line 272
    .line 273
    iget-object v11, v14, Lud/v;->d:Ljava/lang/Class;

    .line 274
    .line 275
    const-class v4, Lhd/I;

    .line 276
    .line 277
    move-object/from16 v19, v6

    .line 278
    .line 279
    iget-boolean v6, v14, Lud/v;->e:Z

    .line 280
    .line 281
    move-object/from16 v20, v10

    .line 282
    .line 283
    iget-object v10, v14, Lud/v;->a:Lod/r;

    .line 284
    .line 285
    if-ne v15, v4, :cond_11

    .line 286
    .line 287
    iget-object v2, v10, Lod/r;->a:Ljava/lang/String;

    .line 288
    .line 289
    iget-object v4, v0, Lzd/d;->d:[Lxd/c;

    .line 290
    .line 291
    array-length v9, v4

    .line 292
    move/from16 v10, v17

    .line 293
    .line 294
    :goto_6
    if-eq v10, v9, :cond_10

    .line 295
    .line 296
    aget-object v14, v4, v10

    .line 297
    .line 298
    iget-object v15, v14, Lxd/c;->c:Ljd/e;

    .line 299
    .line 300
    iget-object v15, v15, Ljd/e;->a:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v2, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v15

    .line 306
    if-eqz v15, :cond_f

    .line 307
    .line 308
    if-lez v10, :cond_e

    .line 309
    .line 310
    move/from16 v2, v17

    .line 311
    .line 312
    const/4 v15, 0x1

    .line 313
    invoke-static {v4, v2, v4, v15, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 314
    .line 315
    .line 316
    aput-object v14, v4, v2

    .line 317
    .line 318
    iget-object v4, v0, Lzd/d;->e:[Lxd/c;

    .line 319
    .line 320
    if-eqz v4, :cond_e

    .line 321
    .line 322
    aget-object v9, v4, v10

    .line 323
    .line 324
    invoke-static {v4, v2, v4, v15, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 325
    .line 326
    .line 327
    aput-object v9, v4, v2

    .line 328
    .line 329
    :cond_e
    new-instance v2, Lyd/k;

    .line 330
    .line 331
    invoke-direct {v2, v11, v14}, Lyd/k;-><init>(Ljava/lang/Class;Lxd/c;)V

    .line 332
    .line 333
    .line 334
    iget-object v4, v14, Lxd/c;->e:Lod/g;

    .line 335
    .line 336
    const/4 v14, 0x0

    .line 337
    invoke-static {v4, v14, v2, v6}, Lyd/j;->a(Lod/g;Lod/r;Lhd/G;Z)Lyd/j;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    move-object/from16 v18, v14

    .line 342
    .line 343
    move-object v14, v2

    .line 344
    goto :goto_7

    .line 345
    :cond_f
    const/4 v14, 0x0

    .line 346
    const/4 v15, 0x1

    .line 347
    add-int/lit8 v10, v10, 0x1

    .line 348
    .line 349
    goto :goto_6

    .line 350
    :cond_10
    const/4 v14, 0x0

    .line 351
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    const-string v3, "Invalid Object Id definition for "

    .line 356
    .line 357
    const-string v4, ": cannot find property with name \'"

    .line 358
    .line 359
    const-string v5, "\'"

    .line 360
    .line 361
    invoke-static {v3, v0, v4, v2, v5}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-virtual {v1, v0}, Lod/w;->u(Ljava/lang/String;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    throw v14

    .line 369
    :cond_11
    const/16 v18, 0x0

    .line 370
    .line 371
    invoke-virtual {v2}, Lqd/f;->e()V

    .line 372
    .line 373
    .line 374
    sget-object v4, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 375
    .line 376
    invoke-virtual {v2, v4}, Lqd/f;->g(Lod/n;)Z

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    iget-object v4, v14, Lud/v;->b:Ljava/lang/Class;

    .line 381
    .line 382
    invoke-static {v4, v2}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    check-cast v2, Lhd/G;

    .line 387
    .line 388
    invoke-virtual {v2, v11}, Lhd/G;->b(Ljava/lang/Class;)Lyd/k;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-static {v9, v10, v2, v6}, Lyd/j;->a(Lod/g;Lod/r;Lhd/G;Z)Lyd/j;

    .line 393
    .line 394
    .line 395
    move-result-object v14

    .line 396
    :goto_7
    invoke-virtual {v3, v5}, Lod/a;->g(Lde/f;)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    if-eqz v2, :cond_13

    .line 401
    .line 402
    iget-object v3, v0, Lzd/d;->g:Ljava/lang/Object;

    .line 403
    .line 404
    if-eqz v3, :cond_12

    .line 405
    .line 406
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v3

    .line 410
    if-nez v3, :cond_13

    .line 411
    .line 412
    :cond_12
    move-object v4, v12

    .line 413
    goto :goto_8

    .line 414
    :cond_13
    move-object v4, v12

    .line 415
    move-object/from16 v2, v18

    .line 416
    .line 417
    goto :goto_8

    .line 418
    :cond_14
    move-object/from16 v18, v4

    .line 419
    .line 420
    move-object/from16 v20, v10

    .line 421
    .line 422
    move-object v14, v7

    .line 423
    move-object/from16 v2, v18

    .line 424
    .line 425
    move-object v4, v2

    .line 426
    :goto_8
    if-eqz v14, :cond_15

    .line 427
    .line 428
    iget-object v3, v14, Lyd/j;->a:Lod/g;

    .line 429
    .line 430
    invoke-virtual {v1, v3, v8}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 431
    .line 432
    .line 433
    move-result-object v25

    .line 434
    new-instance v21, Lyd/j;

    .line 435
    .line 436
    iget-object v1, v14, Lyd/j;->c:Lhd/G;

    .line 437
    .line 438
    iget-boolean v3, v14, Lyd/j;->e:Z

    .line 439
    .line 440
    iget-object v5, v14, Lyd/j;->a:Lod/g;

    .line 441
    .line 442
    iget-object v6, v14, Lyd/j;->b:Ljd/e;

    .line 443
    .line 444
    move-object/from16 v24, v1

    .line 445
    .line 446
    move/from16 v26, v3

    .line 447
    .line 448
    move-object/from16 v22, v5

    .line 449
    .line 450
    move-object/from16 v23, v6

    .line 451
    .line 452
    invoke-direct/range {v21 .. v26}, Lyd/j;-><init>(Lod/g;Ljd/e;Lhd/G;Lod/l;Z)V

    .line 453
    .line 454
    .line 455
    move-object/from16 v1, v21

    .line 456
    .line 457
    if-eq v1, v7, :cond_15

    .line 458
    .line 459
    invoke-virtual {v0, v1}, Lzd/d;->x(Lyd/j;)Lzd/d;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    :cond_15
    if-eqz v4, :cond_16

    .line 464
    .line 465
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 466
    .line 467
    .line 468
    move-result v1

    .line 469
    if-nez v1, :cond_16

    .line 470
    .line 471
    invoke-virtual {v0, v4}, Lzd/d;->w(Ljava/util/Set;)Lzd/d;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    :cond_16
    if-eqz v2, :cond_17

    .line 476
    .line 477
    invoke-virtual {v0, v2}, Lzd/d;->v(Ljava/lang/Object;)Lzd/d;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    :cond_17
    if-nez v13, :cond_18

    .line 482
    .line 483
    move-object/from16 v10, v20

    .line 484
    .line 485
    goto :goto_9

    .line 486
    :cond_18
    move-object v10, v13

    .line 487
    :goto_9
    sget-object v1, Lhd/i$c;->ARRAY:Lhd/i$c;

    .line 488
    .line 489
    if-ne v10, v1, :cond_19

    .line 490
    .line 491
    invoke-virtual {v0}, Lzd/d;->r()Lzd/d;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    :cond_19
    return-object v0
.end method

.method public final b(Lod/w;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lzd/d;->e:[Lxd/c;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    move v2, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    array-length v2, v1

    .line 9
    :goto_0
    iget-object v3, p0, Lzd/d;->d:[Lxd/c;

    .line 10
    .line 11
    array-length v4, v3

    .line 12
    :goto_1
    if-ge v0, v4, :cond_b

    .line 13
    .line 14
    aget-object v5, v3, v0

    .line 15
    .line 16
    iget-boolean v6, v5, Lxd/c;->L:Z

    .line 17
    .line 18
    if-nez v6, :cond_2

    .line 19
    .line 20
    iget-object v6, v5, Lxd/c;->x:Lod/l;

    .line 21
    .line 22
    if-eqz v6, :cond_1

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    iget-object v6, p1, Lod/w;->f:Lzd/u;

    .line 26
    .line 27
    if-eqz v6, :cond_2

    .line 28
    .line 29
    invoke-virtual {v5, v6}, Lxd/c;->f(Lod/l;)V

    .line 30
    .line 31
    .line 32
    if-ge v0, v2, :cond_2

    .line 33
    .line 34
    aget-object v7, v1, v0

    .line 35
    .line 36
    if-eqz v7, :cond_2

    .line 37
    .line 38
    invoke-virtual {v7, v6}, Lxd/c;->f(Lod/l;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_2
    iget-object v6, v5, Lxd/c;->l:Lod/l;

    .line 42
    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_3
    iget-object v6, p1, Lod/w;->a:Lod/u;

    .line 48
    .line 49
    invoke-virtual {v6}, Lqd/f;->c()Lod/a;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    const/4 v7, 0x0

    .line 54
    iget-object v8, v5, Lxd/c;->h:Lud/g;

    .line 55
    .line 56
    if-eqz v8, :cond_5

    .line 57
    .line 58
    invoke-virtual {v6, v8}, Lod/a;->E(Lde/f;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    if-eqz v6, :cond_5

    .line 63
    .line 64
    invoke-virtual {p1, v6}, Lod/d;->b(Ljava/lang/Object;)LBd/h;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {p1}, Lod/w;->o()LAd/n;

    .line 69
    .line 70
    .line 71
    invoke-interface {v6}, LBd/h;->a()Lod/g;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-virtual {v8}, Lod/g;->y1()Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-eqz v9, :cond_4

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    invoke-virtual {p1, v8, v5}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    :goto_3
    new-instance v9, Lzd/M;

    .line 87
    .line 88
    invoke-direct {v9, v6, v8, v7}, Lzd/M;-><init>(LBd/h;Lod/g;Lod/l;)V

    .line 89
    .line 90
    .line 91
    move-object v7, v9

    .line 92
    :cond_5
    if-nez v7, :cond_8

    .line 93
    .line 94
    iget-object v6, v5, Lxd/c;->f:Lod/g;

    .line 95
    .line 96
    if-nez v6, :cond_7

    .line 97
    .line 98
    iget-object v6, v5, Lxd/c;->e:Lod/g;

    .line 99
    .line 100
    iget-object v7, v6, Lod/g;->b:Ljava/lang/Class;

    .line 101
    .line 102
    invoke-virtual {v7}, Ljava/lang/Class;->getModifiers()I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    invoke-static {v7}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-nez v7, :cond_7

    .line 111
    .line 112
    invoke-virtual {v6}, Lod/g;->x1()Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-nez v7, :cond_6

    .line 117
    .line 118
    invoke-virtual {v6}, Lod/g;->i1()I

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-lez v7, :cond_a

    .line 123
    .line 124
    :cond_6
    iput-object v6, v5, Lxd/c;->g:Lod/g;

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_7
    invoke-virtual {p1, v6, v5}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v6}, Lod/g;->x1()Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_8

    .line 136
    .line 137
    invoke-virtual {v6}, Lod/g;->l1()Lod/g;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    iget-object v6, v6, Lod/g;->e:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v6, Lvd/d;

    .line 144
    .line 145
    if-eqz v6, :cond_8

    .line 146
    .line 147
    instance-of v8, v7, Lxd/g;

    .line 148
    .line 149
    if-eqz v8, :cond_8

    .line 150
    .line 151
    check-cast v7, Lxd/g;

    .line 152
    .line 153
    invoke-virtual {v7, v6}, Lxd/g;->o(Lvd/d;)Lxd/g;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    :cond_8
    if-ge v0, v2, :cond_9

    .line 158
    .line 159
    aget-object v6, v1, v0

    .line 160
    .line 161
    if-eqz v6, :cond_9

    .line 162
    .line 163
    invoke-virtual {v6, v7}, Lxd/c;->g(Lod/l;)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_9
    invoke-virtual {v5, v7}, Lxd/c;->g(Lod/l;)V

    .line 168
    .line 169
    .line 170
    :cond_a
    :goto_4
    add-int/lit8 v0, v0, 0x1

    .line 171
    .line 172
    goto/16 :goto_1

    .line 173
    .line 174
    :cond_b
    iget-object p0, p0, Lzd/d;->f:Lxd/a;

    .line 175
    .line 176
    if-eqz p0, :cond_c

    .line 177
    .line 178
    iget-object v0, p0, Lxd/a;->c:Lod/l;

    .line 179
    .line 180
    instance-of v1, v0, Lxd/h;

    .line 181
    .line 182
    if-eqz v1, :cond_c

    .line 183
    .line 184
    iget-object v1, p0, Lxd/a;->a:Lod/c$a;

    .line 185
    .line 186
    invoke-virtual {p1, v0, v1}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    iput-object p1, p0, Lxd/a;->c:Lod/l;

    .line 191
    .line 192
    instance-of v0, p1, Lzd/t;

    .line 193
    .line 194
    if-eqz v0, :cond_c

    .line 195
    .line 196
    check-cast p1, Lzd/t;

    .line 197
    .line 198
    iput-object p1, p0, Lxd/a;->d:Lzd/t;

    .line 199
    .line 200
    :cond_c
    return-void
.end method

.method public g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3, p4}, Lzd/d;->o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 16
    .line 17
    invoke-virtual {p0, p4, p1, v0}, Lzd/d;->q(Lvd/d;Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p4, p2, v0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, p3}, Lzd/d;->t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p4, p2, v0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {p0, p3}, Lzd/d;->u(Lod/w;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    throw p0
.end method

.method public final i()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final o(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    iget-object v1, v0, Lyd/j;->c:Lhd/G;

    .line 4
    .line 5
    invoke-virtual {p3, p1, v1}, Lod/w;->j(Ljava/lang/Object;Lhd/G;)Lyd/t;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iget-boolean v3, v0, Lyd/j;->e:Z

    .line 12
    .line 13
    iget-object v4, v0, Lyd/j;->d:Lod/l;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-boolean v5, v1, Lyd/t;->c:Z

    .line 18
    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object p0, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {v4, p0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    if-nez v2, :cond_2

    .line 33
    .line 34
    iget-object v2, v1, Lyd/t;->a:Lhd/G;

    .line 35
    .line 36
    invoke-virtual {v2, p1}, Lhd/G;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iput-object v2, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 41
    .line 42
    :cond_2
    iget-object v2, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 43
    .line 44
    if-eqz v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v4, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    sget-object v2, Lcom/fasterxml/jackson/core/k;->START_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 51
    .line 52
    invoke-virtual {p0, p4, p1, v2}, Lzd/d;->q(Lvd/d;Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {p4, p2, v2}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 57
    .line 58
    .line 59
    const/4 v3, 0x1

    .line 60
    iput-boolean v3, v1, Lyd/t;->c:Z

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iget-object v0, v0, Lyd/j;->b:Ljd/e;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    invoke-virtual {p2, v0}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-virtual {v4, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    iget-object v0, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 78
    .line 79
    if-nez v0, :cond_5

    .line 80
    .line 81
    invoke-virtual {p0, p1, p2, p3}, Lzd/d;->t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p4, p2, v2}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_5
    invoke-virtual {p0, p3}, Lzd/d;->u(Lod/w;)V

    .line 89
    .line 90
    .line 91
    const/4 p0, 0x0

    .line 92
    throw p0
.end method

.method public final p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    iget-object v1, v0, Lyd/j;->c:Lhd/G;

    .line 4
    .line 5
    invoke-virtual {p3, p1, v1}, Lod/w;->j(Ljava/lang/Object;Lhd/G;)Lyd/t;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iget-boolean v3, v0, Lyd/j;->e:Z

    .line 12
    .line 13
    iget-object v4, v0, Lyd/j;->d:Lod/l;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-boolean v5, v1, Lyd/t;->c:Z

    .line 18
    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {v4, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    if-nez v2, :cond_2

    .line 28
    .line 29
    iget-object v2, v1, Lyd/t;->a:Lhd/G;

    .line 30
    .line 31
    invoke-virtual {v2, p1}, Lhd/G;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iput-object v2, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 36
    .line 37
    :cond_2
    iget-object v2, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {v4, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    if-eqz p4, :cond_4

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->l0(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_4
    const/4 v2, 0x1

    .line 51
    iput-boolean v2, v1, Lyd/t;->c:Z

    .line 52
    .line 53
    iget-object v0, v0, Lyd/j;->b:Ljd/e;

    .line 54
    .line 55
    if-eqz v0, :cond_5

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v1, Lyd/t;->b:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-virtual {v4, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 63
    .line 64
    .line 65
    :cond_5
    iget-object v0, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 66
    .line 67
    if-nez v0, :cond_7

    .line 68
    .line 69
    invoke-virtual {p0, p1, p2, p3}, Lzd/d;->t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 70
    .line 71
    .line 72
    if-eqz p4, :cond_6

    .line 73
    .line 74
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->m()V

    .line 75
    .line 76
    .line 77
    :cond_6
    return-void

    .line 78
    :cond_7
    invoke-virtual {p0, p3}, Lzd/d;->u(Lod/w;)V

    .line 79
    .line 80
    .line 81
    const/4 p0, 0x0

    .line 82
    throw p0
.end method

.method public final q(Lvd/d;Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lzd/d;->h:Lud/g;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, p2, p3}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0, p2}, Lud/g;->k1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    const-string p0, ""

    .line 17
    .line 18
    :cond_1
    invoke-virtual {p1, p2, p3}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p0, p1, Lmd/a;->c:Ljava/lang/Object;

    .line 23
    .line 24
    return-object p1
.end method

.method public abstract r()Lzd/d;
.end method

.method public final t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "[anySetter]"

    .line 2
    .line 3
    iget-object v1, p0, Lzd/d;->e:[Lxd/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v1, p0, Lzd/d;->d:[Lxd/c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    :try_start_0
    array-length v3, v1

    .line 14
    :goto_0
    if-ge v2, v3, :cond_2

    .line 15
    .line 16
    aget-object v4, v1, v2

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    invoke-virtual {v4, p1, p2, p3}, Lxd/c;->j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catch_0
    move-exception p0

    .line 25
    goto :goto_2

    .line 26
    :catch_1
    move-exception p0

    .line 27
    goto :goto_4

    .line 28
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget-object p0, p0, Lzd/d;->f:Lxd/a;

    .line 32
    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, p1, p2, p3}, Lxd/a;->a(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void

    .line 39
    :goto_2
    new-instance p3, Lod/i;

    .line 40
    .line 41
    const-string v3, "Infinite recursion (StackOverflowError)"

    .line 42
    .line 43
    invoke-direct {p3, p2, v3, p0}, Lod/i;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    array-length p0, v1

    .line 47
    if-ne v2, p0, :cond_4

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    aget-object p0, v1, v2

    .line 51
    .line 52
    iget-object p0, p0, Lxd/c;->c:Ljd/e;

    .line 53
    .line 54
    iget-object v0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 55
    .line 56
    :goto_3
    new-instance p0, Lod/i$a;

    .line 57
    .line 58
    invoke-direct {p0, p1, v0}, Lod/i$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p3, p0}, Lod/i;->d(Lod/i$a;)V

    .line 62
    .line 63
    .line 64
    throw p3

    .line 65
    :goto_4
    array-length p2, v1

    .line 66
    if-ne v2, p2, :cond_5

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_5
    aget-object p2, v1, v2

    .line 70
    .line 71
    iget-object p2, p2, Lxd/c;->c:Ljd/e;

    .line 72
    .line 73
    iget-object v0, p2, Ljd/e;->a:Ljava/lang/String;

    .line 74
    .line 75
    :goto_5
    invoke-static {p3, p0, p1, v0}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    throw p0
.end method

.method public final u(Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/d;->e:[Lxd/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {p0, v0, p1}, Lzd/U;->l(Ljava/lang/Object;Lod/w;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method

.method public abstract v(Ljava/lang/Object;)Lzd/d;
.end method

.method public abstract w(Ljava/util/Set;)Lzd/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Lzd/d;"
        }
    .end annotation
.end method

.method public abstract x(Lyd/j;)Lzd/d;
.end method
