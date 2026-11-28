.class public abstract LY3/B;
.super LY3/M;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LY3/M<",
        "TT;>;",
        "LW3/j;"
    }
.end annotation


# static fields
.field public static final k:Ljava/lang/Object;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final c:LG3/j;

.field public final d:LG3/d;

.field public final e:LS3/h;

.field public final f:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final g:La4/s;

.field public transient h:LX3/k;

.field public final i:Ljava/lang/Object;

.field public final j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lv3/u$a;->d:Lv3/u$a;

    .line 2
    .line 3
    sput-object v0, LY3/B;->k:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(LY3/B;LG3/d;LS3/h;LG3/o;La4/s;Ljava/lang/Object;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/B<",
            "*>;",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "La4/s;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 10
    invoke-direct {p0, p1}, LY3/M;-><init>(LY3/M;)V

    .line 11
    iget-object p1, p1, LY3/B;->c:LG3/j;

    iput-object p1, p0, LY3/B;->c:LG3/j;

    .line 12
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p1

    iput-object p1, p0, LY3/B;->h:LX3/k;

    .line 13
    iput-object p2, p0, LY3/B;->d:LG3/d;

    .line 14
    iput-object p3, p0, LY3/B;->e:LS3/h;

    .line 15
    iput-object p4, p0, LY3/B;->f:LG3/o;

    .line 16
    iput-object p5, p0, LY3/B;->g:La4/s;

    .line 17
    iput-object p6, p0, LY3/B;->i:Ljava/lang/Object;

    .line 18
    iput-boolean p7, p0, LY3/B;->j:Z

    return-void
.end method

.method public constructor <init>(LZ3/i;ZLS3/h;LG3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/i;",
            "Z",
            "LS3/h;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LY3/M;-><init>(LG3/j;)V

    .line 2
    invoke-virtual {p1}, LZ3/i;->Q()LG3/j;

    move-result-object p1

    iput-object p1, p0, LY3/B;->c:LG3/j;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, LY3/B;->d:LG3/d;

    .line 4
    iput-object p3, p0, LY3/B;->e:LS3/h;

    .line 5
    iput-object p4, p0, LY3/B;->f:LG3/o;

    .line 6
    iput-object p1, p0, LY3/B;->g:La4/s;

    .line 7
    iput-object p1, p0, LY3/B;->i:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, LY3/B;->j:Z

    .line 9
    invoke-static {}, LX3/k;->c()LX3/k;

    move-result-object p1

    iput-object p1, p0, LY3/B;->h:LX3/k;

    return-void
.end method


# virtual methods
.method public final A(LG3/E;LG3/j;LG3/d;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/j;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2, p3}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract B(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract C(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract D(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation
.end method

.method public E(LG3/E;LG3/d;LG3/j;)Z
    .locals 3

    .line 1
    invoke-virtual {p3}, LG3/j;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p3}, LG3/j;->s()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return v2

    .line 17
    :cond_1
    invoke-virtual {p3}, LG3/j;->c0()Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    if-eqz p3, :cond_4

    .line 29
    .line 30
    if-eqz p2, :cond_4

    .line 31
    .line 32
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_4

    .line 37
    .line 38
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p3, p2}, LG3/b;->k0(LO3/a;)LH3/f$b;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    sget-object p3, LH3/f$b;->b:LH3/f$b;

    .line 47
    .line 48
    if-ne p2, p3, :cond_3

    .line 49
    .line 50
    return v2

    .line 51
    :cond_3
    sget-object p3, LH3/f$b;->a:LH3/f$b;

    .line 52
    .line 53
    if-ne p2, p3, :cond_4

    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    sget-object p2, LG3/q;->q:LG3/q;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, LG3/E;->w(LG3/q;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    return p1
.end method

.method public F()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/B;->c:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract G(Ljava/lang/Object;Z)LY3/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Z)",
            "LY3/B<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract H(LG3/d;LS3/h;LG3/o;La4/s;)LY3/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "LS3/h;",
            "LG3/o<",
            "*>;",
            "La4/s;",
            ")",
            "LY3/B<",
            "TT;>;"
        }
    .end annotation
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p2, p0, LY3/B;->f:LG3/o;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, LQ3/f;->b()LG3/E;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p0, LY3/B;->c:LG3/j;

    .line 10
    .line 11
    iget-object v1, p0, LY3/B;->d:LG3/d;

    .line 12
    .line 13
    invoke-virtual {p0, p2, v0, v1}, LY3/B;->A(LG3/E;LG3/j;LG3/d;)LG3/o;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iget-object v0, p0, LY3/B;->g:La4/s;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2, v0}, LG3/o;->unwrappingSerializer(La4/s;)LG3/o;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :cond_0
    iget-object v0, p0, LY3/B;->c:LG3/j;

    .line 26
    .line 27
    invoke-virtual {p2, p1, v0}, LG3/o;->acceptJsonFormatVisitor(LQ3/g;LG3/j;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/B;->e:LS3/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2}, LS3/h;->b(LG3/d;)LS3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2}, LY3/M;->i(LG3/E;LG3/d;)LG3/o;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, LY3/B;->f:LG3/o;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, LY3/B;->c:LG3/j;

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, v2}, LY3/B;->E(LG3/E;LG3/d;LG3/j;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, LY3/B;->c:LG3/j;

    .line 28
    .line 29
    invoke-virtual {p0, p1, v1, p2}, LY3/B;->A(LG3/E;LG3/j;LG3/d;)LG3/o;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p1, v1, p2}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_2
    :goto_0
    iget-object v2, p0, LY3/B;->d:LG3/d;

    .line 39
    .line 40
    if-ne v2, p2, :cond_3

    .line 41
    .line 42
    iget-object v2, p0, LY3/B;->e:LS3/h;

    .line 43
    .line 44
    if-ne v2, v0, :cond_3

    .line 45
    .line 46
    iget-object v2, p0, LY3/B;->f:LG3/o;

    .line 47
    .line 48
    if-ne v2, v1, :cond_3

    .line 49
    .line 50
    move-object v0, p0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget-object v2, p0, LY3/B;->g:La4/s;

    .line 53
    .line 54
    invoke-virtual {p0, p2, v0, v1, v2}, LY3/B;->H(LG3/d;LS3/h;LG3/o;La4/s;)LY3/B;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_1
    if-eqz p2, :cond_b

    .line 59
    .line 60
    invoke-virtual {p1}, LG3/E;->j0()LG3/C;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {p2, v1, v2}, LG3/d;->d(LI3/i;Ljava/lang/Class;)Lv3/u$b;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-eqz p2, :cond_b

    .line 73
    .line 74
    invoke-virtual {p2}, Lv3/u$b;->g()Lv3/u$a;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v2, Lv3/u$a;->g:Lv3/u$a;

    .line 79
    .line 80
    if-eq v1, v2, :cond_b

    .line 81
    .line 82
    sget-object v2, LY3/B$a;->a:[I

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    aget v1, v2, v1

    .line 89
    .line 90
    const/4 v2, 0x1

    .line 91
    if-eq v1, v2, :cond_8

    .line 92
    .line 93
    const/4 v3, 0x2

    .line 94
    const/4 v4, 0x0

    .line 95
    if-eq v1, v3, :cond_7

    .line 96
    .line 97
    const/4 v3, 0x3

    .line 98
    if-eq v1, v3, :cond_6

    .line 99
    .line 100
    const/4 v3, 0x4

    .line 101
    if-eq v1, v3, :cond_4

    .line 102
    .line 103
    const/4 p1, 0x5

    .line 104
    if-eq v1, p1, :cond_9

    .line 105
    .line 106
    const/4 v2, 0x0

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-virtual {p2}, Lv3/u$b;->f()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p1, v4, p2}, LG3/E;->w0(LO3/s;Ljava/lang/Class;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-nez v4, :cond_5

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_5
    invoke-virtual {p1, v4}, LG3/E;->x0(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    goto :goto_2

    .line 124
    :cond_6
    sget-object v4, LY3/B;->k:Ljava/lang/Object;

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_7
    iget-object p1, p0, LY3/B;->c:LG3/j;

    .line 128
    .line 129
    invoke-virtual {p1}, LE3/a;->w()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_9

    .line 134
    .line 135
    sget-object v4, LY3/B;->k:Ljava/lang/Object;

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_8
    iget-object p1, p0, LY3/B;->c:LG3/j;

    .line 139
    .line 140
    invoke-static {p1}, La4/e;->a(LG3/j;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    if-eqz v4, :cond_9

    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_9

    .line 155
    .line 156
    invoke-static {v4}, La4/c;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    :cond_9
    :goto_2
    iget-object p1, p0, LY3/B;->i:Ljava/lang/Object;

    .line 161
    .line 162
    if-ne p1, v4, :cond_a

    .line 163
    .line 164
    iget-boolean p1, p0, LY3/B;->j:Z

    .line 165
    .line 166
    if-eq p1, v2, :cond_b

    .line 167
    .line 168
    :cond_a
    invoke-virtual {v0, v4, v2}, LY3/B;->G(Ljava/lang/Object;Z)LY3/B;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    :cond_b
    return-object v0
.end method

.method public isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "TT;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LY3/B;->D(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0, p2}, LY3/B;->B(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    iget-boolean p1, p0, LY3/B;->j:Z

    .line 16
    .line 17
    return p1

    .line 18
    :cond_1
    iget-object v0, p0, LY3/B;->i:Ljava/lang/Object;

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_2
    iget-object v0, p0, LY3/B;->f:LG3/o;

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, p1, v0}, LY3/B;->z(LG3/E;Ljava/lang/Class;)LG3/o;

    .line 33
    .line 34
    .line 35
    move-result-object v0
    :try_end_0
    .catch LG3/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p1

    .line 38
    new-instance p2, LG3/A;

    .line 39
    .line 40
    invoke-direct {p2, p1}, LG3/A;-><init>(LG3/l;)V

    .line 41
    .line 42
    .line 43
    throw p2

    .line 44
    :cond_3
    :goto_0
    iget-object v1, p0, LY3/B;->i:Ljava/lang/Object;

    .line 45
    .line 46
    sget-object v2, LY3/B;->k:Ljava/lang/Object;

    .line 47
    .line 48
    if-ne v1, v2, :cond_4

    .line 49
    .line 50
    invoke-virtual {v0, p1, p2}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    return p1

    .line 55
    :cond_4
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method public isUnwrappingSerializer()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY3/B;->g:La4/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LY3/B;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, LY3/B;->g:La4/s;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, LY3/B;->f:LG3/o;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, p3, v0}, LY3/B;->z(LG3/E;Ljava/lang/Class;)LG3/o;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_2
    iget-object v1, p0, LY3/B;->e:LS3/h;

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3, v1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    invoke-virtual {v0, p1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            "LS3/h;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LY3/B;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, LY3/B;->g:La4/s;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, LY3/B;->f:LG3/o;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, p3, v0}, LY3/B;->z(LG3/E;Ljava/lang/Class;)LG3/o;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_2
    invoke-virtual {v0, p1, p2, p3, p4}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public unwrappingSerializer(La4/s;)LG3/o;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/s;",
            ")",
            "LG3/o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/B;->f:LG3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LG3/o;->unwrappingSerializer(La4/s;)LG3/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    iget-object v1, p0, LY3/B;->g:La4/s;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    invoke-static {p1, v1}, La4/s;->a(La4/s;La4/s;)La4/s;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    iget-object v1, p0, LY3/B;->f:LG3/o;

    .line 19
    .line 20
    if-ne v1, v0, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, LY3/B;->g:La4/s;

    .line 23
    .line 24
    if-ne v1, p1, :cond_2

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_2
    iget-object v1, p0, LY3/B;->d:LG3/d;

    .line 28
    .line 29
    iget-object v2, p0, LY3/B;->e:LS3/h;

    .line 30
    .line 31
    invoke-virtual {p0, v1, v2, v0, p1}, LY3/B;->H(LG3/d;LS3/h;LG3/o;La4/s;)LY3/B;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final z(LG3/E;Ljava/lang/Class;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/B;->h:LX3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, LY3/B;->c:LG3/j;

    .line 10
    .line 11
    invoke-virtual {v0}, LG3/j;->i()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LY3/B;->c:LG3/j;

    .line 18
    .line 19
    invoke-virtual {p1, v0, p2}, LG3/e;->k(LG3/j;Ljava/lang/Class;)LG3/j;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, LY3/B;->d:LG3/d;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, LY3/B;->d:LG3/d;

    .line 31
    .line 32
    invoke-virtual {p1, p2, v0}, LG3/E;->i0(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    iget-object v0, p0, LY3/B;->g:La4/s;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1, v0}, LG3/o;->unwrappingSerializer(La4/s;)LG3/o;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_1
    move-object v0, p1

    .line 45
    iget-object p1, p0, LY3/B;->h:LX3/k;

    .line 46
    .line 47
    invoke-virtual {p1, p2, v0}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, LY3/B;->h:LX3/k;

    .line 52
    .line 53
    :cond_2
    return-object v0
.end method
