.class public final Lyd/i;
.super Lxd/g;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lxd/g<",
        "Ljava/util/Map$Entry<",
        "**>;>;",
        "Lxd/h;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# static fields
.field public static final y:Lhd/p$a;


# instance fields
.field public final c:Lod/c;

.field public final d:Z

.field public final e:Lod/g;

.field public final f:Lod/g;

.field public final g:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lvd/d;

.field public k:Lyd/l;

.field public final l:Ljava/lang/Object;

.field public final x:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lhd/p$a;->NON_EMPTY:Lhd/p$a;

    .line 2
    .line 3
    sput-object v0, Lyd/i;->y:Lhd/p$a;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Lod/g;Lod/g;Lod/g;ZLvd/d;Lod/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lzd/U;-><init>(Lod/g;)V

    .line 2
    iput-object p2, p0, Lyd/i;->e:Lod/g;

    .line 3
    iput-object p3, p0, Lyd/i;->f:Lod/g;

    .line 4
    iput-boolean p4, p0, Lyd/i;->d:Z

    .line 5
    iput-object p5, p0, Lyd/i;->j:Lvd/d;

    .line 6
    iput-object p6, p0, Lyd/i;->c:Lod/c;

    .line 7
    sget-object p1, Lyd/l$b;->a:Lyd/l$b;

    iput-object p1, p0, Lyd/i;->k:Lyd/l;

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lyd/i;->l:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lyd/i;->x:Z

    return-void
.end method

.method public constructor <init>(Lyd/i;Lod/l;Lod/l;Ljava/lang/Object;Z)V
    .locals 2

    .line 10
    const-class v0, Ljava/util/Map;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v0, p1, Lyd/i;->e:Lod/g;

    iput-object v0, p0, Lyd/i;->e:Lod/g;

    .line 13
    iget-object v0, p1, Lyd/i;->f:Lod/g;

    iput-object v0, p0, Lyd/i;->f:Lod/g;

    .line 14
    iget-boolean v0, p1, Lyd/i;->d:Z

    iput-boolean v0, p0, Lyd/i;->d:Z

    .line 15
    iget-object v0, p1, Lyd/i;->j:Lvd/d;

    iput-object v0, p0, Lyd/i;->j:Lvd/d;

    .line 16
    iput-object p2, p0, Lyd/i;->g:Lod/l;

    .line 17
    iput-object p3, p0, Lyd/i;->h:Lod/l;

    .line 18
    sget-object p2, Lyd/l$b;->a:Lyd/l$b;

    iput-object p2, p0, Lyd/i;->k:Lyd/l;

    .line 19
    iget-object p1, p1, Lyd/i;->c:Lod/c;

    iput-object p1, p0, Lyd/i;->c:Lod/c;

    .line 20
    iput-object p4, p0, Lyd/i;->l:Ljava/lang/Object;

    .line 21
    iput-boolean p5, p0, Lyd/i;->x:Z

    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 11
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
    iget-object v0, p1, Lod/w;->a:Lod/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lqd/f;->c()Lod/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    move-object v3, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p2}, Lod/c;->a()Lud/g;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    :goto_0
    if-eqz v3, :cond_3

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Lod/a;->l(Lde/f;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1, v3, v4}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v4, v2

    .line 30
    :goto_1
    invoke-virtual {v1, v3}, Lod/a;->c(Lde/f;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1, v3, v1}, Lod/w;->x(Lde/f;Ljava/lang/Object;)Lod/l;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move-object v1, v2

    .line 42
    goto :goto_2

    .line 43
    :cond_3
    move-object v1, v2

    .line 44
    move-object v4, v1

    .line 45
    :goto_2
    if-nez v1, :cond_4

    .line 46
    .line 47
    iget-object v1, p0, Lyd/i;->h:Lod/l;

    .line 48
    .line 49
    :cond_4
    invoke-static {p1, p2, v1}, Lzd/U;->j(Lod/w;Lod/c;Lod/l;)Lod/l;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v3, p0, Lyd/i;->f:Lod/g;

    .line 54
    .line 55
    if-nez v1, :cond_5

    .line 56
    .line 57
    iget-boolean v5, p0, Lyd/i;->d:Z

    .line 58
    .line 59
    if-eqz v5, :cond_5

    .line 60
    .line 61
    invoke-virtual {v3}, Lod/g;->y1()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1, v3, p2}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    :cond_5
    move-object v8, v1

    .line 72
    if-nez v4, :cond_6

    .line 73
    .line 74
    iget-object v4, p0, Lyd/i;->g:Lod/l;

    .line 75
    .line 76
    :cond_6
    if-nez v4, :cond_7

    .line 77
    .line 78
    iget-object v1, p0, Lyd/i;->e:Lod/g;

    .line 79
    .line 80
    invoke-virtual {p1, v1, p2}, Lod/w;->i(Lod/g;Lod/c;)Lod/l;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    :goto_3
    move-object v7, v1

    .line 85
    goto :goto_4

    .line 86
    :cond_7
    invoke-virtual {p1, v4, p2}, Lod/w;->r(Lod/l;Lod/c;)Lod/l;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    goto :goto_3

    .line 91
    :goto_4
    if-eqz p2, :cond_e

    .line 92
    .line 93
    invoke-interface {p2, v0, v2}, Lod/c;->c(Lqd/f;Ljava/lang/Class;)Lhd/p$b;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_e

    .line 98
    .line 99
    sget-object v0, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 100
    .line 101
    iget-object v1, p2, Lhd/p$b;->b:Lhd/p$a;

    .line 102
    .line 103
    if-eq v1, v0, :cond_e

    .line 104
    .line 105
    sget-object v0, Lyd/i$a;->a:[I

    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    aget v0, v0, v1

    .line 112
    .line 113
    const/4 v1, 0x1

    .line 114
    if-eq v0, v1, :cond_d

    .line 115
    .line 116
    const/4 v4, 0x2

    .line 117
    sget-object v5, Lyd/i;->y:Lhd/p$a;

    .line 118
    .line 119
    if-eq v0, v4, :cond_c

    .line 120
    .line 121
    const/4 v3, 0x3

    .line 122
    if-eq v0, v3, :cond_b

    .line 123
    .line 124
    const/4 v3, 0x4

    .line 125
    if-eq v0, v3, :cond_9

    .line 126
    .line 127
    const/4 p1, 0x5

    .line 128
    if-eq v0, p1, :cond_8

    .line 129
    .line 130
    const/4 v1, 0x0

    .line 131
    :cond_8
    :goto_5
    move v10, v1

    .line 132
    move-object v9, v2

    .line 133
    goto :goto_6

    .line 134
    :cond_9
    iget-object p2, p2, Lhd/p$b;->d:Ljava/lang/Class;

    .line 135
    .line 136
    invoke-virtual {p1, p2}, Lod/w;->s(Ljava/lang/Class;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    if-nez v2, :cond_a

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_a
    invoke-virtual {p1, v2}, Lod/w;->t(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    goto :goto_5

    .line 148
    :cond_b
    move v10, v1

    .line 149
    move-object v9, v5

    .line 150
    goto :goto_6

    .line 151
    :cond_c
    invoke-virtual {v3}, Lde/f;->Y0()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    move-object v2, v5

    .line 158
    goto :goto_5

    .line 159
    :cond_d
    invoke-static {v3}, LBd/e;->a(Lod/g;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    if-eqz v2, :cond_8

    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_8

    .line 174
    .line 175
    invoke-static {v2}, LBd/c;->j(Ljava/lang/Object;)LBd/b;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    goto :goto_5

    .line 180
    :cond_e
    iget-object v2, p0, Lyd/i;->l:Ljava/lang/Object;

    .line 181
    .line 182
    iget-boolean v1, p0, Lyd/i;->x:Z

    .line 183
    .line 184
    goto :goto_5

    .line 185
    :goto_6
    new-instance v5, Lyd/i;

    .line 186
    .line 187
    move-object v6, p0

    .line 188
    invoke-direct/range {v5 .. v10}, Lyd/i;-><init>(Lyd/i;Lod/l;Lod/l;Ljava/lang/Object;Z)V

    .line 189
    .line 190
    .line 191
    return-object v5
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 4

    .line 1
    check-cast p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-boolean p0, p0, Lyd/i;->x:Z

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    iget-object v0, p0, Lyd/i;->l:Ljava/lang/Object;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object v1, p0, Lyd/i;->h:Lod/l;

    .line 18
    .line 19
    if-nez v1, :cond_4

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lyd/i;->k:Lyd/l;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-nez v2, :cond_3

    .line 32
    .line 33
    :try_start_0
    iget-object v2, p0, Lyd/i;->k:Lyd/l;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lyd/i;->c:Lod/c;

    .line 39
    .line 40
    invoke-virtual {p2, v1, v3}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v1, v3}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eq v2, v1, :cond_2

    .line 49
    .line 50
    iput-object v1, p0, Lyd/i;->k:Lyd/l;
    :try_end_0
    .catch Lod/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    :cond_2
    move-object v1, v3

    .line 53
    goto :goto_1

    .line 54
    :catch_0
    :goto_0
    const/4 p0, 0x0

    .line 55
    return p0

    .line 56
    :cond_3
    move-object v1, v2

    .line 57
    :cond_4
    :goto_1
    sget-object p0, Lyd/i;->y:Lhd/p$a;

    .line 58
    .line 59
    if-ne v0, p0, :cond_5

    .line 60
    .line 61
    invoke-virtual {v1, p1, p2}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0

    .line 66
    :cond_5
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->l0(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lyd/i;->p(Ljava/util/Map$Entry;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->m()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/fasterxml/jackson/core/k;->START_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 7
    .line 8
    invoke-virtual {p4, p1, v0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p4, p2, v0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, p1, p2, p3}, Lyd/i;->p(Ljava/util/Map$Entry;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p4, p2, v0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final o(Lvd/d;)Lxd/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/d;",
            ")",
            "Lxd/g<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lyd/i;

    .line 2
    .line 3
    iget-object v2, p0, Lyd/i;->g:Lod/l;

    .line 4
    .line 5
    iget-object v3, p0, Lyd/i;->h:Lod/l;

    .line 6
    .line 7
    iget-object v4, p0, Lyd/i;->l:Ljava/lang/Object;

    .line 8
    .line 9
    iget-boolean v5, p0, Lyd/i;->x:Z

    .line 10
    .line 11
    move-object v1, p0

    .line 12
    invoke-direct/range {v0 .. v5}, Lyd/i;-><init>(Lyd/i;Lod/l;Lod/l;Ljava/lang/Object;Z)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final p(Ljava/util/Map$Entry;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;",
            "Lcom/fasterxml/jackson/core/f;",
            "Lod/w;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p3, Lod/w;->g:Lyd/c;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lyd/i;->g:Lod/l;

    .line 11
    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_2

    .line 17
    .line 18
    iget-boolean v3, p0, Lyd/i;->x:Z

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    iget-object v3, p3, Lod/w;->f:Lzd/u;

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_2
    iget-object v3, p0, Lyd/i;->h:Lod/l;

    .line 27
    .line 28
    if-nez v3, :cond_7

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v4, p0, Lyd/i;->k:Lyd/l;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-nez v4, :cond_6

    .line 41
    .line 42
    iget-object v4, p0, Lyd/i;->f:Lod/g;

    .line 43
    .line 44
    invoke-virtual {v4}, Lod/g;->t1()Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    iget-object v6, p0, Lyd/i;->c:Lod/c;

    .line 49
    .line 50
    if-eqz v5, :cond_4

    .line 51
    .line 52
    iget-object v5, p0, Lyd/i;->k:Lyd/l;

    .line 53
    .line 54
    invoke-virtual {p3, v3, v4}, Lod/d;->a(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v5, v3, p3, v6}, Lyd/l;->a(Lod/g;Lod/w;Lod/c;)Lyd/l$d;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    iget-object v4, v3, Lyd/l$d;->b:Lyd/l;

    .line 63
    .line 64
    if-eq v5, v4, :cond_3

    .line 65
    .line 66
    iput-object v4, p0, Lyd/i;->k:Lyd/l;

    .line 67
    .line 68
    :cond_3
    iget-object v3, v3, Lyd/l$d;->a:Lod/l;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    iget-object v4, p0, Lyd/i;->k:Lyd/l;

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p3, v3, v6}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v4, v3, v5}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    if-eq v4, v3, :cond_5

    .line 85
    .line 86
    iput-object v3, p0, Lyd/i;->k:Lyd/l;

    .line 87
    .line 88
    :cond_5
    move-object v3, v5

    .line 89
    goto :goto_1

    .line 90
    :cond_6
    move-object v3, v4

    .line 91
    :cond_7
    :goto_1
    iget-object v4, p0, Lyd/i;->l:Ljava/lang/Object;

    .line 92
    .line 93
    if-eqz v4, :cond_9

    .line 94
    .line 95
    sget-object v5, Lyd/i;->y:Lhd/p$a;

    .line 96
    .line 97
    if-ne v4, v5, :cond_8

    .line 98
    .line 99
    invoke-virtual {v3, v2, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_8

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_8
    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_9

    .line 111
    .line 112
    :goto_2
    return-void

    .line 113
    :cond_9
    :goto_3
    invoke-virtual {v1, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 114
    .line 115
    .line 116
    iget-object p0, p0, Lyd/i;->j:Lvd/d;

    .line 117
    .line 118
    if-nez p0, :cond_a

    .line 119
    .line 120
    :try_start_0
    invoke-virtual {v3, v2, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :catch_0
    move-exception p0

    .line 125
    goto :goto_4

    .line 126
    :cond_a
    invoke-virtual {v3, v2, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :goto_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const-string v1, ""

    .line 133
    .line 134
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const/4 p0, 0x0

    .line 148
    throw p0
.end method
