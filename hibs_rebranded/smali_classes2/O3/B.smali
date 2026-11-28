.class public LO3/B;
.super LO3/s;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO3/B$k;,
        LO3/B$l;,
        LO3/B$m;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO3/s;",
        "Ljava/lang/Comparable<",
        "LO3/B;",
        ">;"
    }
.end annotation


# static fields
.field public static final m:LG3/b$a;


# instance fields
.field public final b:Z

.field public final c:LI3/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI3/i<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:LG3/b;

.field public final e:LG3/y;

.field public final f:LG3/y;

.field public g:LO3/B$k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO3/B$k<",
            "LO3/f;",
            ">;"
        }
    .end annotation
.end field

.field public h:LO3/B$k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO3/B$k<",
            "LO3/l;",
            ">;"
        }
    .end annotation
.end field

.field public i:LO3/B$k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO3/B$k<",
            "LO3/i;",
            ">;"
        }
    .end annotation
.end field

.field public j:LO3/B$k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO3/B$k<",
            "LO3/i;",
            ">;"
        }
    .end annotation
.end field

.field public transient k:LG3/x;

.field public transient l:LG3/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {v0}, LG3/b$a;->f(Ljava/lang/String;)LG3/b$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LO3/B;->m:LG3/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LI3/i;LG3/b;ZLG3/y;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/b;",
            "Z",
            "LG3/y;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p4

    .line 2
    invoke-direct/range {v0 .. v5}, LO3/B;-><init>(LI3/i;LG3/b;ZLG3/y;LG3/y;)V

    return-void
.end method

.method public constructor <init>(LI3/i;LG3/b;ZLG3/y;LG3/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/b;",
            "Z",
            "LG3/y;",
            "LG3/y;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, LO3/s;-><init>()V

    .line 4
    iput-object p1, p0, LO3/B;->c:LI3/i;

    .line 5
    iput-object p2, p0, LO3/B;->d:LG3/b;

    .line 6
    iput-object p4, p0, LO3/B;->f:LG3/y;

    .line 7
    iput-object p5, p0, LO3/B;->e:LG3/y;

    .line 8
    iput-boolean p3, p0, LO3/B;->b:Z

    return-void
.end method

.method public constructor <init>(LO3/B;LG3/y;)V
    .locals 1

    .line 9
    invoke-direct {p0}, LO3/s;-><init>()V

    .line 10
    iget-object v0, p1, LO3/B;->c:LI3/i;

    iput-object v0, p0, LO3/B;->c:LI3/i;

    .line 11
    iget-object v0, p1, LO3/B;->d:LG3/b;

    iput-object v0, p0, LO3/B;->d:LG3/b;

    .line 12
    iget-object v0, p1, LO3/B;->f:LG3/y;

    iput-object v0, p0, LO3/B;->f:LG3/y;

    .line 13
    iput-object p2, p0, LO3/B;->e:LG3/y;

    .line 14
    iget-object p2, p1, LO3/B;->g:LO3/B$k;

    iput-object p2, p0, LO3/B;->g:LO3/B$k;

    .line 15
    iget-object p2, p1, LO3/B;->h:LO3/B$k;

    iput-object p2, p0, LO3/B;->h:LO3/B$k;

    .line 16
    iget-object p2, p1, LO3/B;->i:LO3/B$k;

    iput-object p2, p0, LO3/B;->i:LO3/B$k;

    .line 17
    iget-object p2, p1, LO3/B;->j:LO3/B$k;

    iput-object p2, p0, LO3/B;->j:LO3/B$k;

    .line 18
    iget-boolean p1, p1, LO3/B;->b:Z

    iput-boolean p1, p0, LO3/B;->b:Z

    return-void
.end method

.method public static v0(LO3/B$k;LO3/B$k;)LO3/B$k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;",
            "LO3/B$k<",
            "TT;>;)",
            "LO3/B$k<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_1
    invoke-virtual {p0, p1}, LO3/B$k;->a(LO3/B$k;)LO3/B$k;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public A0()V
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->h0(LO3/B$k;)LO3/B$k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LO3/B;->h0(LO3/B$k;)LO3/B$k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 16
    .line 17
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LO3/B;->h0(LO3/B$k;)LO3/B$k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 24
    .line 25
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LO3/B;->h0(LO3/B$k;)LO3/B$k;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 32
    .line 33
    return-void
.end method

.method public B()LO3/h;
    .locals 1

    .line 1
    iget-boolean v0, p0, LO3/B;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LO3/s;->r()LO3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, LO3/s;->z()LO3/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, LO3/s;->r()LO3/h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    return-object v0
.end method

.method public B0(LG3/y;)LO3/B;
    .locals 1

    .line 1
    new-instance v0, LO3/B;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LO3/B;-><init>(LO3/B;LG3/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public C()LG3/j;
    .locals 2

    .line 1
    iget-boolean v0, p0, LO3/B;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, LO3/B;->x()LO3/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LO3/B;->w()LO3/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-virtual {v0}, LO3/a;->h()LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_1
    invoke-virtual {v0}, LO3/a;->h()LG3/j;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_2
    invoke-virtual {p0}, LO3/B;->t()LO3/l;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_4

    .line 37
    .line 38
    invoke-virtual {p0}, LO3/B;->E()LO3/i;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {v0, v1}, LO3/i;->E(I)LG3/j;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_3
    invoke-virtual {p0}, LO3/B;->w()LO3/f;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_4
    if-nez v0, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0}, LO3/B;->x()LO3/i;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-nez v0, :cond_5

    .line 61
    .line 62
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    return-object v0

    .line 67
    :cond_5
    invoke-virtual {v0}, LO3/a;->h()LG3/j;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method

.method public C0(Ljava/lang/String;)LO3/B;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->e:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/y;->l(Ljava/lang/String;)LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LO3/B;->e:LG3/y;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, LO3/B;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, LO3/B;-><init>(LO3/B;LG3/y;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public D()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/B;->C()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public E()LO3/i;
    .locals 6

    .line 1
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, v0, LO3/B$k;->b:LO3/B$k;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, LO3/i;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    :goto_0
    if-eqz v1, :cond_8

    .line 17
    .line 18
    iget-object v2, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, LO3/i;

    .line 21
    .line 22
    invoke-virtual {v2}, LO3/i;->o()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, v1, LO3/B$k;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, LO3/i;

    .line 29
    .line 30
    invoke-virtual {v3}, LO3/i;->o()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eq v2, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    iget-object v2, v1, LO3/B$k;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v2, LO3/i;

    .line 53
    .line 54
    iget-object v3, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v3, LO3/i;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, LO3/B;->g0(LO3/i;)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    invoke-virtual {p0, v3}, LO3/B;->g0(LO3/i;)I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eq v4, v5, :cond_4

    .line 67
    .line 68
    if-ge v4, v5, :cond_6

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    iget-object v4, p0, LO3/B;->d:LG3/b;

    .line 72
    .line 73
    if-eqz v4, :cond_7

    .line 74
    .line 75
    iget-object v5, p0, LO3/B;->c:LI3/i;

    .line 76
    .line 77
    invoke-virtual {v4, v5, v3, v2}, LG3/b;->N0(LI3/i;LO3/i;LO3/i;)LO3/i;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-ne v4, v3, :cond_5

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_5
    if-ne v4, v2, :cond_7

    .line 85
    .line 86
    :goto_1
    move-object v0, v1

    .line 87
    :cond_6
    :goto_2
    iget-object v1, v1, LO3/B$k;->b:LO3/B$k;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_7
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 91
    .line 92
    invoke-virtual {p0}, LO3/B;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v0, LO3/i;

    .line 99
    .line 100
    invoke-virtual {v0}, LO3/i;->p()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object v1, v1, LO3/B$k;->a:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v1, LO3/i;

    .line 107
    .line 108
    invoke-virtual {v1}, LO3/i;->p()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    const/4 v4, 0x3

    .line 113
    new-array v4, v4, [Ljava/lang/Object;

    .line 114
    .line 115
    const/4 v5, 0x0

    .line 116
    aput-object v3, v4, v5

    .line 117
    .line 118
    const/4 v3, 0x1

    .line 119
    aput-object v0, v4, v3

    .line 120
    .line 121
    const/4 v0, 0x2

    .line 122
    aput-object v1, v4, v0

    .line 123
    .line 124
    const-string v0, "Conflicting setter definitions for property \"%s\": %s vs %s"

    .line 125
    .line 126
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v2

    .line 134
    :cond_8
    invoke-virtual {v0}, LO3/B$k;->f()LO3/B$k;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iput-object v1, p0, LO3/B;->j:LO3/B$k;

    .line 139
    .line 140
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v0, LO3/i;

    .line 143
    .line 144
    return-object v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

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

.method public G()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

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

.method public H()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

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

.method public I(LG3/y;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->e:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/y;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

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

.method public K()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->Q(LO3/B$k;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LO3/B;->Q(LO3/B$k;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LO3/B;->Q(LO3/B$k;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LO3/B;->P(LO3/B$k;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    :goto_1
    return v0
.end method

.method public L()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->P(LO3/B$k;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LO3/B;->P(LO3/B$k;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LO3/B;->P(LO3/B$k;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LO3/B;->P(LO3/B$k;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    :goto_1
    return v0
.end method

.method public M()Z
    .locals 1

    .line 1
    new-instance v0, LO3/B$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$d;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Boolean;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    return v0
.end method

.method public bridge synthetic N(LG3/y;)LO3/s;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/B;->B0(LG3/y;)LO3/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic O(Ljava/lang/String;)LO3/s;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/B;->C0(Ljava/lang/String;)LO3/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final P(LO3/B$k;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)Z"
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, LO3/B$k;->c:LG3/y;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p1, LO3/B$k;->d:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object p1, p1, LO3/B$k;->b:LO3/B$k;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final Q(LO3/B$k;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)Z"
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, LO3/B$k;->c:LG3/y;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LG3/y;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    iget-object p1, p1, LO3/B$k;->b:LO3/B$k;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final R(LO3/B$k;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)Z"
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p1, LO3/B$k;->f:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p1, p1, LO3/B$k;->b:LO3/B$k;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public final S(LO3/B$k;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)Z"
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p1, LO3/B$k;->e:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p1, p1, LO3/B$k;->b:LO3/B$k;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public final T(LO3/B$k;LO3/p;)LO3/B$k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LO3/h;",
            ">(",
            "LO3/B$k<",
            "TT;>;",
            "LO3/p;",
            ")",
            "LO3/B$k<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LO3/B$k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LO3/h;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, LO3/h;->u(LO3/p;)LO3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LO3/h;

    .line 10
    .line 11
    iget-object v1, p1, LO3/B$k;->b:LO3/B$k;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v1, p2}, LO3/B;->T(LO3/B$k;LO3/p;)LO3/B$k;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, LO3/B$k;->c(LO3/B$k;)LO3/B$k;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_0
    invoke-virtual {p1, v0}, LO3/B$k;->d(Ljava/lang/Object;)LO3/B$k;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final U(Ljava/util/Collection;Ljava/util/Map;LO3/B$k;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LG3/y;",
            ">;",
            "Ljava/util/Map<",
            "LG3/y;",
            "LO3/B;",
            ">;",
            "LO3/B$k<",
            "*>;)V"
        }
    .end annotation

    .line 1
    move-object v0, p3

    .line 2
    :goto_0
    if-eqz v0, :cond_8

    .line 3
    .line 4
    iget-object v7, v0, LO3/B$k;->c:LG3/y;

    .line 5
    .line 6
    iget-boolean v1, v0, LO3/B$k;->d:Z

    .line 7
    .line 8
    if-eqz v1, :cond_6

    .line 9
    .line 10
    if-nez v7, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-interface {p2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LO3/B;

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    new-instance v8, LO3/B;

    .line 22
    .line 23
    iget-object v2, p0, LO3/B;->c:LI3/i;

    .line 24
    .line 25
    iget-object v3, p0, LO3/B;->d:LG3/b;

    .line 26
    .line 27
    iget-boolean v4, p0, LO3/B;->b:Z

    .line 28
    .line 29
    iget-object v5, p0, LO3/B;->f:LG3/y;

    .line 30
    .line 31
    move-object v1, v8

    .line 32
    move-object v6, v7

    .line 33
    invoke-direct/range {v1 .. v6}, LO3/B;-><init>(LI3/i;LG3/b;ZLG3/y;LG3/y;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v2, p0, LO3/B;->g:LO3/B$k;

    .line 40
    .line 41
    if-ne p3, v2, :cond_2

    .line 42
    .line 43
    iget-object v2, v1, LO3/B;->g:LO3/B$k;

    .line 44
    .line 45
    invoke-virtual {v0, v2}, LO3/B$k;->c(LO3/B$k;)LO3/B$k;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iput-object v2, v1, LO3/B;->g:LO3/B$k;

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iget-object v2, p0, LO3/B;->i:LO3/B$k;

    .line 53
    .line 54
    if-ne p3, v2, :cond_3

    .line 55
    .line 56
    iget-object v2, v1, LO3/B;->i:LO3/B$k;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, LO3/B$k;->c(LO3/B$k;)LO3/B$k;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iput-object v2, v1, LO3/B;->i:LO3/B$k;

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    iget-object v2, p0, LO3/B;->j:LO3/B$k;

    .line 66
    .line 67
    if-ne p3, v2, :cond_4

    .line 68
    .line 69
    iget-object v2, v1, LO3/B;->j:LO3/B$k;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, LO3/B$k;->c(LO3/B$k;)LO3/B$k;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iput-object v2, v1, LO3/B;->j:LO3/B$k;

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    iget-object v2, p0, LO3/B;->h:LO3/B$k;

    .line 79
    .line 80
    if-ne p3, v2, :cond_5

    .line 81
    .line 82
    iget-object v2, v1, LO3/B;->h:LO3/B$k;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, LO3/B$k;->c(LO3/B$k;)LO3/B$k;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iput-object v2, v1, LO3/B;->h:LO3/B$k;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 92
    .line 93
    new-instance p2, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string p3, "Internal error: mismatched accessors, property: "

    .line 99
    .line 100
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p1

    .line 114
    :cond_6
    :goto_1
    iget-boolean v1, v0, LO3/B$k;->e:Z

    .line 115
    .line 116
    if-nez v1, :cond_7

    .line 117
    .line 118
    :goto_2
    iget-object v0, v0, LO3/B$k;->b:LO3/B$k;

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_7
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 122
    .line 123
    new-instance p3, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v1, "Conflicting/ambiguous property name definitions (implicit name \'"

    .line 129
    .line 130
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    iget-object v1, p0, LO3/B;->e:LG3/y;

    .line 134
    .line 135
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v1, "\'): found multiple explicit names: "

    .line 139
    .line 140
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string p1, ", but also implicit accessor: "

    .line 147
    .line 148
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw p2

    .line 162
    :cond_8
    return-void
.end method

.method public V()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, LO3/B$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$h;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/String;

    .line 11
    .line 12
    return-object v0
.end method

.method public W()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, LO3/B$f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$f;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/String;

    .line 11
    .line 12
    return-object v0
.end method

.method public final X(LO3/B$k;Ljava/util/Set;)Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/B$k<",
            "+",
            "LO3/h;",
            ">;",
            "Ljava/util/Set<",
            "LG3/y;",
            ">;)",
            "Ljava/util/Set<",
            "LG3/y;",
            ">;"
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-boolean v0, p1, LO3/B$k;->d:Z

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p1, LO3/B$k;->c:LG3/y;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    if-nez p2, :cond_1

    .line 13
    .line 14
    new-instance p2, Ljava/util/HashSet;

    .line 15
    .line 16
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p1, LO3/B$k;->c:LG3/y;

    .line 20
    .line 21
    invoke-interface {p2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_1
    iget-object p1, p1, LO3/B$k;->b:LO3/B$k;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_3
    return-object p2
.end method

.method public Y()Ljava/lang/Integer;
    .locals 1

    .line 1
    new-instance v0, LO3/B$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$g;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Integer;

    .line 11
    .line 12
    return-object v0
.end method

.method public Z()Ljava/lang/Boolean;
    .locals 1

    .line 1
    new-instance v0, LO3/B$e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$e;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Boolean;

    .line 11
    .line 12
    return-object v0
.end method

.method public final a0(LO3/B$k;)LO3/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LO3/h;",
            ">(",
            "LO3/B$k<",
            "TT;>;)",
            "LO3/p;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LO3/B$k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LO3/h;

    .line 4
    .line 5
    invoke-virtual {v0}, LO3/h;->n()LO3/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p1, p1, LO3/B$k;->b:LO3/B$k;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO3/B;->a0(LO3/B$k;)LO3/p;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {v0, p1}, LO3/p;->g(LO3/p;LO3/p;)LO3/p;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    return-object v0
.end method

.method public b0(LG3/x;)LG3/x;
    .locals 7

    .line 1
    invoke-virtual {p0}, LO3/B;->B()LO3/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LO3/s;->r()LO3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v0, :cond_7

    .line 12
    .line 13
    iget-object v4, p0, LO3/B;->d:LG3/b;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    if-eqz v4, :cond_2

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v4, v0}, LG3/b;->D(LO3/a;)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-static {v1}, LG3/x$a;->b(LO3/h;)LG3/x$a;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p1, v2}, LG3/x;->p(LG3/x$a;)LG3/x;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_0
    const/4 v2, 0x0

    .line 41
    :cond_1
    iget-object v4, p0, LO3/B;->d:LG3/b;

    .line 42
    .line 43
    invoke-virtual {v4, v0}, LG3/b;->m0(LO3/a;)Lv3/C$a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Lv3/C$a;->m()Lv3/K;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v0}, Lv3/C$a;->l()Lv3/K;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    move-object v0, v3

    .line 59
    :goto_0
    if-nez v2, :cond_3

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    if-nez v0, :cond_8

    .line 64
    .line 65
    :cond_3
    invoke-virtual {p0}, LO3/B;->D()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    iget-object v6, p0, LO3/B;->c:LI3/i;

    .line 70
    .line 71
    invoke-virtual {v6, v4}, LI3/i;->p(Ljava/lang/Class;)LI3/c;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v4}, LI3/c;->h()Lv3/C$a;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    if-eqz v6, :cond_5

    .line 80
    .line 81
    if-nez v3, :cond_4

    .line 82
    .line 83
    invoke-virtual {v6}, Lv3/C$a;->m()Lv3/K;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    :cond_4
    if-nez v0, :cond_5

    .line 88
    .line 89
    invoke-virtual {v6}, Lv3/C$a;->l()Lv3/K;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_5
    if-eqz v2, :cond_8

    .line 94
    .line 95
    if-eqz v1, :cond_8

    .line 96
    .line 97
    invoke-virtual {v4}, LI3/c;->g()Ljava/lang/Boolean;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    if-eqz v4, :cond_8

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_6

    .line 108
    .line 109
    invoke-static {v1}, LG3/x$a;->c(LO3/h;)LG3/x$a;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {p1, v2}, LG3/x;->p(LG3/x$a;)LG3/x;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    :cond_6
    const/4 v2, 0x0

    .line 118
    goto :goto_1

    .line 119
    :cond_7
    move-object v0, v3

    .line 120
    :cond_8
    :goto_1
    if-nez v2, :cond_9

    .line 121
    .line 122
    if-eqz v3, :cond_9

    .line 123
    .line 124
    if-nez v0, :cond_c

    .line 125
    .line 126
    :cond_9
    iget-object v4, p0, LO3/B;->c:LI3/i;

    .line 127
    .line 128
    invoke-virtual {v4}, LI3/i;->B()Lv3/C$a;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-nez v3, :cond_a

    .line 133
    .line 134
    invoke-virtual {v4}, Lv3/C$a;->m()Lv3/K;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    :cond_a
    if-nez v0, :cond_b

    .line 139
    .line 140
    invoke-virtual {v4}, Lv3/C$a;->l()Lv3/K;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    :cond_b
    if-eqz v2, :cond_c

    .line 145
    .line 146
    iget-object v2, p0, LO3/B;->c:LI3/i;

    .line 147
    .line 148
    invoke-virtual {v2}, LI3/i;->t()Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 153
    .line 154
    invoke-virtual {v4, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_c

    .line 159
    .line 160
    if-eqz v1, :cond_c

    .line 161
    .line 162
    invoke-static {v1}, LG3/x$a;->a(LO3/h;)LG3/x$a;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {p1, v1}, LG3/x;->p(LG3/x$a;)LG3/x;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    :cond_c
    if-nez v3, :cond_d

    .line 171
    .line 172
    if-eqz v0, :cond_e

    .line 173
    .line 174
    :cond_d
    invoke-virtual {p1, v3, v0}, LG3/x;->q(Lv3/K;Lv3/K;)LG3/x;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    :cond_e
    return-object p1
.end method

.method public c()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->e:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public c0(LO3/i;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, LO3/i;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "get"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x3

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-le v0, v1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const-string v0, "is"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v0, 0x2

    .line 35
    if-le p1, v0, :cond_1

    .line 36
    .line 37
    return v0

    .line 38
    :cond_1
    return v1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LO3/B;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO3/B;->p0(LO3/B;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final varargs d0(I[LO3/B$k;)LO3/p;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "LO3/B$k<",
            "+",
            "LO3/h;",
            ">;)",
            "LO3/p;"
        }
    .end annotation

    .line 1
    aget-object v0, p2, p1

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->a0(LO3/B$k;)LO3/p;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    array-length v1, p2

    .line 10
    if-ge p1, v1, :cond_1

    .line 11
    .line 12
    aget-object v1, p2, p1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, LO3/B;->d0(I[LO3/B$k;)LO3/p;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {v0, p1}, LO3/p;->g(LO3/p;LO3/p;)LO3/p;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    return-object v0
.end method

.method public final e0(LO3/B$k;)LO3/B$k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)",
            "LO3/B$k<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    invoke-virtual {p1}, LO3/B$k;->e()LO3/B$k;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final f0(LO3/B$k;)LO3/B$k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)",
            "LO3/B$k<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    invoke-virtual {p1}, LO3/B$k;->g()LO3/B$k;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public g0(LO3/i;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, LO3/i;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "set"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x3

    .line 18
    if-le p1, v0, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x2

    .line 23
    return p1
.end method

.method public getMetadata()LG3/x;
    .locals 4

    .line 1
    iget-object v0, p0, LO3/B;->k:LG3/x;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, LO3/B;->Z()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, LO3/B;->W()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, LO3/B;->Y()Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p0}, LO3/B;->V()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    sget-object v0, LG3/x;->j:LG3/x;

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0, v1}, LG3/x;->n(Ljava/lang/String;)LG3/x;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    iput-object v0, p0, LO3/B;->k:LG3/x;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-static {v0, v1, v2, v3}, LG3/x;->a(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)LG3/x;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, LO3/B;->k:LG3/x;

    .line 44
    .line 45
    :goto_1
    iget-boolean v0, p0, LO3/B;->b:Z

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, LO3/B;->k:LG3/x;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, LO3/B;->b0(LG3/x;)LG3/x;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, LO3/B;->k:LG3/x;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LO3/B;->k:LG3/x;

    .line 58
    .line 59
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->e:LG3/y;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, LG3/y;->d()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final h0(LO3/B$k;)LO3/B$k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$k<",
            "TT;>;)",
            "LO3/B$k<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    invoke-virtual {p1}, LO3/B$k;->b()LO3/B$k;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public i()LG3/y;
    .locals 2

    .line 1
    invoke-virtual {p0}, LO3/B;->B()LO3/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LO3/B;->d:LG3/b;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v1, v0}, LG3/b;->v0(LO3/a;)LG3/y;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 18
    :goto_1
    return-object v0
.end method

.method public i0(LO3/B;)V
    .locals 2

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    iget-object v1, p1, LO3/B;->g:LO3/B$k;

    .line 4
    .line 5
    invoke-static {v0, v1}, LO3/B;->v0(LO3/B$k;LO3/B$k;)LO3/B$k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 10
    .line 11
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 12
    .line 13
    iget-object v1, p1, LO3/B;->h:LO3/B$k;

    .line 14
    .line 15
    invoke-static {v0, v1}, LO3/B;->v0(LO3/B$k;LO3/B$k;)LO3/B$k;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 20
    .line 21
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 22
    .line 23
    iget-object v1, p1, LO3/B;->i:LO3/B$k;

    .line 24
    .line 25
    invoke-static {v0, v1}, LO3/B;->v0(LO3/B$k;LO3/B$k;)LO3/B$k;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 30
    .line 31
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 32
    .line 33
    iget-object p1, p1, LO3/B;->j:LO3/B$k;

    .line 34
    .line 35
    invoke-static {v0, p1}, LO3/B;->v0(LO3/B$k;LO3/B$k;)LO3/B$k;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, LO3/B;->j:LO3/B$k;

    .line 40
    .line 41
    return-void
.end method

.method public j0(LO3/l;LG3/y;ZZZ)V
    .locals 8

    .line 1
    new-instance v7, LO3/B$k;

    .line 2
    .line 3
    iget-object v2, p0, LO3/B;->h:LO3/B$k;

    .line 4
    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p1

    .line 7
    move-object v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    invoke-direct/range {v0 .. v6}, LO3/B$k;-><init>(Ljava/lang/Object;LO3/B$k;LG3/y;ZZZ)V

    .line 12
    .line 13
    .line 14
    iput-object v7, p0, LO3/B;->h:LO3/B$k;

    .line 15
    .line 16
    return-void
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public k0(LO3/f;LG3/y;ZZZ)V
    .locals 8

    .line 1
    new-instance v7, LO3/B$k;

    .line 2
    .line 3
    iget-object v2, p0, LO3/B;->g:LO3/B$k;

    .line 4
    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p1

    .line 7
    move-object v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    invoke-direct/range {v0 .. v6}, LO3/B$k;-><init>(Ljava/lang/Object;LO3/B$k;LG3/y;ZZZ)V

    .line 12
    .line 13
    .line 14
    iput-object v7, p0, LO3/B;->g:LO3/B$k;

    .line 15
    .line 16
    return-void
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public l0(LO3/i;LG3/y;ZZZ)V
    .locals 8

    .line 1
    new-instance v7, LO3/B$k;

    .line 2
    .line 3
    iget-object v2, p0, LO3/B;->i:LO3/B$k;

    .line 4
    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p1

    .line 7
    move-object v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    invoke-direct/range {v0 .. v6}, LO3/B$k;-><init>(Ljava/lang/Object;LO3/B$k;LG3/y;ZZZ)V

    .line 12
    .line 13
    .line 14
    iput-object v7, p0, LO3/B;->i:LO3/B$k;

    .line 15
    .line 16
    return-void
.end method

.method public m()Lv3/u$b;
    .locals 2

    .line 1
    invoke-virtual {p0}, LO3/s;->r()LO3/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LO3/B;->d:LG3/b;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v1, v0}, LG3/b;->V(LO3/a;)Lv3/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lv3/u$b;->d()Lv3/u$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_1
    return-object v0
.end method

.method public m0(LO3/i;LG3/y;ZZZ)V
    .locals 8

    .line 1
    new-instance v7, LO3/B$k;

    .line 2
    .line 3
    iget-object v2, p0, LO3/B;->j:LO3/B$k;

    .line 4
    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p1

    .line 7
    move-object v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    invoke-direct/range {v0 .. v6}, LO3/B$k;-><init>(Ljava/lang/Object;LO3/B$k;LG3/y;ZZZ)V

    .line 12
    .line 13
    .line 14
    iput-object v7, p0, LO3/B;->j:LO3/B$k;

    .line 15
    .line 16
    return-void
.end method

.method public n()LO3/z;
    .locals 1

    .line 1
    new-instance v0, LO3/B$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$i;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LO3/z;

    .line 11
    .line 12
    return-object v0
.end method

.method public n0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->R(LO3/B$k;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LO3/B;->R(LO3/B$k;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LO3/B;->R(LO3/B$k;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LO3/B;->R(LO3/B$k;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    :goto_1
    return v0
.end method

.method public o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->S(LO3/B$k;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LO3/B;->S(LO3/B$k;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LO3/B;->S(LO3/B$k;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LO3/B;->S(LO3/B$k;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    :goto_1
    return v0
.end method

.method public p()LG3/b$a;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/B;->l:LG3/b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v1, LO3/B;->m:LG3/b$a;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :cond_0
    return-object v0

    .line 11
    :cond_1
    new-instance v0, LO3/B$c;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LO3/B$c;-><init>(LO3/B;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LG3/b$a;

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    sget-object v1, LO3/B;->m:LG3/b$a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    move-object v1, v0

    .line 28
    :goto_0
    iput-object v1, p0, LO3/B;->l:LG3/b$a;

    .line 29
    .line 30
    return-object v0
.end method

.method public p0(LO3/B;)I
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, LO3/B;->h:LO3/B$k;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p1, LO3/B;->h:LO3/B$k;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    invoke-virtual {p0}, LO3/B;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, LO3/B;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public q()[Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, LO3/B$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$b;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/B;->t0(LO3/B$m;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, [Ljava/lang/Class;

    .line 11
    .line 12
    return-object v0
.end method

.method public q0(Ljava/util/Collection;)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LG3/y;",
            ">;)",
            "Ljava/util/Collection<",
            "LO3/B;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LO3/B;->g:LO3/B$k;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0, v1}, LO3/B;->U(Ljava/util/Collection;Ljava/util/Map;LO3/B$k;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LO3/B;->i:LO3/B$k;

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0, v1}, LO3/B;->U(Ljava/util/Collection;Ljava/util/Map;LO3/B$k;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LO3/B;->j:LO3/B$k;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0, v1}, LO3/B;->U(Ljava/util/Collection;Ljava/util/Map;LO3/B$k;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LO3/B;->h:LO3/B$k;

    .line 22
    .line 23
    invoke-virtual {p0, p1, v0, v1}, LO3/B;->U(Ljava/util/Collection;Ljava/util/Map;LO3/B$k;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public r0()Lv3/x$a;
    .locals 2

    .line 1
    new-instance v0, LO3/B$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO3/B$j;-><init>(LO3/B;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lv3/x$a;->a:Lv3/x$a;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, LO3/B;->u0(LO3/B$m;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lv3/x$a;

    .line 13
    .line 14
    return-object v0
.end method

.method public s0()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "LG3/y;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LO3/B;->g:LO3/B$k;

    .line 3
    .line 4
    invoke-virtual {p0, v1, v0}, LO3/B;->X(LO3/B$k;Ljava/util/Set;)Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, LO3/B;->i:LO3/B$k;

    .line 9
    .line 10
    invoke-virtual {p0, v1, v0}, LO3/B;->X(LO3/B$k;Ljava/util/Set;)Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LO3/B;->j:LO3/B$k;

    .line 15
    .line 16
    invoke-virtual {p0, v1, v0}, LO3/B;->X(LO3/B$k;Ljava/util/Set;)Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LO3/B;->h:LO3/B$k;

    .line 21
    .line 22
    invoke-virtual {p0, v1, v0}, LO3/B;->X(LO3/B$k;Ljava/util/Set;)Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_0
    return-object v0
.end method

.method public t()LO3/l;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LO3/l;

    .line 10
    .line 11
    invoke-virtual {v1}, LO3/l;->w()LO3/m;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v1, v1, LO3/d;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, LO3/l;

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    iget-object v0, v0, LO3/B$k;->b:LO3/B$k;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 29
    .line 30
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, LO3/l;

    .line 33
    .line 34
    return-object v0
.end method

.method public t0(LO3/B$m;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$m<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/B;->d:LG3/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-boolean v0, p0, LO3/B;->b:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LO3/h;

    .line 17
    .line 18
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, LO3/h;

    .line 30
    .line 31
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :cond_1
    if-nez v1, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, LO3/h;

    .line 44
    .line 45
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_2
    :goto_0
    if-nez v1, :cond_3

    .line 50
    .line 51
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, LO3/h;

    .line 58
    .line 59
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_3
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[Property \'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LO3/B;->e:LG3/y;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "\'; ctors: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LO3/B;->h:LO3/B$k;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", field(s): "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, LO3/B;->g:LO3/B$k;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", getter(s): "

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LO3/B;->i:LO3/B$k;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", setter(s): "

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, LO3/B;->j:LO3/B$k;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, "]"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method

.method public u0(LO3/B$m;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LO3/B$m<",
            "TT;>;TT;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/B;->d:LG3/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-boolean v0, p0, LO3/B;->b:Z

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, LO3/h;

    .line 18
    .line 19
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    if-eq v0, p2, :cond_1

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, LO3/h;

    .line 35
    .line 36
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    if-eq v0, p2, :cond_2

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, LO3/h;

    .line 52
    .line 53
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    if-eq v0, p2, :cond_3

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_3
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 63
    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, LO3/h;

    .line 69
    .line 70
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    if-eq p1, p2, :cond_4

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_4
    return-object v1

    .line 80
    :cond_5
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 81
    .line 82
    if-eqz v0, :cond_6

    .line 83
    .line 84
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, LO3/h;

    .line 87
    .line 88
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    if-eq v0, p2, :cond_6

    .line 95
    .line 96
    return-object v0

    .line 97
    :cond_6
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 98
    .line 99
    if-eqz v0, :cond_7

    .line 100
    .line 101
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, LO3/h;

    .line 104
    .line 105
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    if-eq v0, p2, :cond_7

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_7
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 115
    .line 116
    if-eqz v0, :cond_8

    .line 117
    .line 118
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, LO3/h;

    .line 121
    .line 122
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    if-eq v0, p2, :cond_8

    .line 129
    .line 130
    return-object v0

    .line 131
    :cond_8
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 132
    .line 133
    if-eqz v0, :cond_9

    .line 134
    .line 135
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, LO3/h;

    .line 138
    .line 139
    invoke-interface {p1, v0}, LO3/B$m;->a(LO3/h;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-eqz p1, :cond_9

    .line 144
    .line 145
    if-eq p1, p2, :cond_9

    .line 146
    .line 147
    return-object p1

    .line 148
    :cond_9
    return-object v1
.end method

.method public v()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LO3/l;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, La4/h;->n()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, LO3/B$l;

    .line 11
    .line 12
    invoke-direct {v1, v0}, LO3/B$l;-><init>(LO3/B$k;)V

    .line 13
    .line 14
    .line 15
    return-object v1
.end method

.method public w()LO3/f;
    .locals 6

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LO3/f;

    .line 10
    .line 11
    iget-object v0, v0, LO3/B$k;->b:LO3/B$k;

    .line 12
    .line 13
    :goto_0
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget-object v2, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, LO3/f;

    .line 18
    .line 19
    invoke-virtual {v1}, LO3/f;->o()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2}, LO3/f;->o()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    if-eq v3, v4, :cond_2

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    move-object v1, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v4, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    :goto_1
    iget-object v0, v0, LO3/B$k;->b:LO3/B$k;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    new-instance v3, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v4, "Multiple fields representing property \""

    .line 54
    .line 55
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, LO3/B;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v4, "\": "

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, LO3/h;->p()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v1, " vs "

    .line 78
    .line 79
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, LO3/h;->p()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_3
    return-object v1
.end method

.method public w0(Z)V
    .locals 8

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x0

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, LO3/B;->i:LO3/B$k;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object v5, p0, LO3/B;->g:LO3/B$k;

    .line 13
    .line 14
    iget-object v6, p0, LO3/B;->h:LO3/B$k;

    .line 15
    .line 16
    iget-object v7, p0, LO3/B;->j:LO3/B$k;

    .line 17
    .line 18
    new-array v0, v0, [LO3/B$k;

    .line 19
    .line 20
    aput-object p1, v0, v4

    .line 21
    .line 22
    aput-object v5, v0, v3

    .line 23
    .line 24
    aput-object v6, v0, v2

    .line 25
    .line 26
    aput-object v7, v0, v1

    .line 27
    .line 28
    invoke-virtual {p0, v4, v0}, LO3/B;->d0(I[LO3/B$k;)LO3/p;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 33
    .line 34
    invoke-virtual {p0, v0, p1}, LO3/B;->T(LO3/B$k;LO3/p;)LO3/B$k;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LO3/B;->i:LO3/B$k;

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, LO3/B;->g:LO3/B$k;

    .line 43
    .line 44
    if-eqz p1, :cond_4

    .line 45
    .line 46
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 47
    .line 48
    iget-object v5, p0, LO3/B;->j:LO3/B$k;

    .line 49
    .line 50
    new-array v1, v1, [LO3/B$k;

    .line 51
    .line 52
    aput-object p1, v1, v4

    .line 53
    .line 54
    aput-object v0, v1, v3

    .line 55
    .line 56
    aput-object v5, v1, v2

    .line 57
    .line 58
    invoke-virtual {p0, v4, v1}, LO3/B;->d0(I[LO3/B$k;)LO3/p;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 63
    .line 64
    invoke-virtual {p0, v0, p1}, LO3/B;->T(LO3/B$k;LO3/p;)LO3/B$k;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, LO3/B;->g:LO3/B$k;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object p1, p0, LO3/B;->h:LO3/B$k;

    .line 72
    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    iget-object v5, p0, LO3/B;->j:LO3/B$k;

    .line 76
    .line 77
    iget-object v6, p0, LO3/B;->g:LO3/B$k;

    .line 78
    .line 79
    iget-object v7, p0, LO3/B;->i:LO3/B$k;

    .line 80
    .line 81
    new-array v0, v0, [LO3/B$k;

    .line 82
    .line 83
    aput-object p1, v0, v4

    .line 84
    .line 85
    aput-object v5, v0, v3

    .line 86
    .line 87
    aput-object v6, v0, v2

    .line 88
    .line 89
    aput-object v7, v0, v1

    .line 90
    .line 91
    invoke-virtual {p0, v4, v0}, LO3/B;->d0(I[LO3/B$k;)LO3/p;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 96
    .line 97
    invoke-virtual {p0, v0, p1}, LO3/B;->T(LO3/B$k;LO3/p;)LO3/B$k;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p1, p0, LO3/B;->h:LO3/B$k;

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_2
    iget-object p1, p0, LO3/B;->j:LO3/B$k;

    .line 105
    .line 106
    if-eqz p1, :cond_3

    .line 107
    .line 108
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 109
    .line 110
    iget-object v5, p0, LO3/B;->i:LO3/B$k;

    .line 111
    .line 112
    new-array v1, v1, [LO3/B$k;

    .line 113
    .line 114
    aput-object p1, v1, v4

    .line 115
    .line 116
    aput-object v0, v1, v3

    .line 117
    .line 118
    aput-object v5, v1, v2

    .line 119
    .line 120
    invoke-virtual {p0, v4, v1}, LO3/B;->d0(I[LO3/B$k;)LO3/p;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 125
    .line 126
    invoke-virtual {p0, v0, p1}, LO3/B;->T(LO3/B$k;LO3/p;)LO3/B$k;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iput-object p1, p0, LO3/B;->j:LO3/B$k;

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_3
    iget-object p1, p0, LO3/B;->g:LO3/B$k;

    .line 134
    .line 135
    if-eqz p1, :cond_4

    .line 136
    .line 137
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 138
    .line 139
    new-array v1, v2, [LO3/B$k;

    .line 140
    .line 141
    aput-object p1, v1, v4

    .line 142
    .line 143
    aput-object v0, v1, v3

    .line 144
    .line 145
    invoke-virtual {p0, v4, v1}, LO3/B;->d0(I[LO3/B$k;)LO3/p;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 150
    .line 151
    invoke-virtual {p0, v0, p1}, LO3/B;->T(LO3/B$k;LO3/p;)LO3/B$k;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, LO3/B;->g:LO3/B$k;

    .line 156
    .line 157
    :cond_4
    :goto_0
    return-void
.end method

.method public x()LO3/i;
    .locals 5

    .line 1
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, v0, LO3/B$k;->b:LO3/B$k;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, LO3/i;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    :goto_0
    if-eqz v1, :cond_6

    .line 17
    .line 18
    iget-object v2, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, LO3/i;

    .line 21
    .line 22
    invoke-virtual {v2}, LO3/i;->o()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, v1, LO3/B$k;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, LO3/i;

    .line 29
    .line 30
    invoke-virtual {v3}, LO3/i;->o()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eq v2, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    iget-object v2, v1, LO3/B$k;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v2, LO3/i;

    .line 53
    .line 54
    invoke-virtual {p0, v2}, LO3/B;->c0(LO3/i;)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iget-object v3, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v3, LO3/i;

    .line 61
    .line 62
    invoke-virtual {p0, v3}, LO3/B;->c0(LO3/i;)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eq v2, v3, :cond_5

    .line 67
    .line 68
    if-ge v2, v3, :cond_4

    .line 69
    .line 70
    :goto_1
    move-object v0, v1

    .line 71
    :cond_4
    :goto_2
    iget-object v1, v1, LO3/B$k;->b:LO3/B$k;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_5
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 75
    .line 76
    new-instance v3, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v4, "Conflicting getter definitions for property \""

    .line 82
    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, LO3/B;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v4, "\": "

    .line 94
    .line 95
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, LO3/i;

    .line 101
    .line 102
    invoke-virtual {v0}, LO3/i;->p()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v0, " vs "

    .line 110
    .line 111
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget-object v0, v1, LO3/B$k;->a:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v0, LO3/i;

    .line 117
    .line 118
    invoke-virtual {v0}, LO3/i;->p()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw v2

    .line 133
    :cond_6
    invoke-virtual {v0}, LO3/B$k;->f()LO3/B$k;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iput-object v1, p0, LO3/B;->i:LO3/B$k;

    .line 138
    .line 139
    iget-object v0, v0, LO3/B$k;->a:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v0, LO3/i;

    .line 142
    .line 143
    return-object v0
.end method

.method public x0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 3
    .line 4
    return-void
.end method

.method public y()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->f:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/y;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public y0()V
    .locals 1

    .line 1
    iget-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO3/B;->e0(LO3/B$k;)LO3/B$k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, LO3/B;->g:LO3/B$k;

    .line 8
    .line 9
    iget-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LO3/B;->e0(LO3/B$k;)LO3/B$k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LO3/B;->i:LO3/B$k;

    .line 16
    .line 17
    iget-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LO3/B;->e0(LO3/B$k;)LO3/B$k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LO3/B;->j:LO3/B$k;

    .line 24
    .line 25
    iget-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LO3/B;->e0(LO3/B$k;)LO3/B$k;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, LO3/B;->h:LO3/B$k;

    .line 32
    .line 33
    return-void
.end method

.method public z0(Z)Lv3/x$a;
    .locals 4

    .line 1
    invoke-virtual {p0}, LO3/B;->r0()Lv3/x$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lv3/x$a;->a:Lv3/x$a;

    .line 8
    .line 9
    :cond_0
    sget-object v1, LO3/B$a;->a:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    aget v1, v1, v2

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eq v1, v2, :cond_3

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    if-eq v1, v2, :cond_4

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, LO3/B;->i:LO3/B$k;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, LO3/B;->f0(LO3/B$k;)LO3/B$k;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, LO3/B;->i:LO3/B$k;

    .line 34
    .line 35
    iget-object v1, p0, LO3/B;->h:LO3/B$k;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, LO3/B;->f0(LO3/B$k;)LO3/B$k;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, LO3/B;->h:LO3/B$k;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, LO3/B;->i:LO3/B$k;

    .line 46
    .line 47
    if-nez p1, :cond_4

    .line 48
    .line 49
    :cond_1
    iget-object p1, p0, LO3/B;->g:LO3/B$k;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, LO3/B;->f0(LO3/B$k;)LO3/B$k;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LO3/B;->g:LO3/B$k;

    .line 56
    .line 57
    iget-object p1, p0, LO3/B;->j:LO3/B$k;

    .line 58
    .line 59
    invoke-virtual {p0, p1}, LO3/B;->f0(LO3/B$k;)LO3/B$k;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, LO3/B;->j:LO3/B$k;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iput-object v3, p0, LO3/B;->i:LO3/B$k;

    .line 67
    .line 68
    iget-boolean p1, p0, LO3/B;->b:Z

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    iput-object v3, p0, LO3/B;->g:LO3/B$k;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    iput-object v3, p0, LO3/B;->j:LO3/B$k;

    .line 76
    .line 77
    iput-object v3, p0, LO3/B;->h:LO3/B$k;

    .line 78
    .line 79
    iget-boolean p1, p0, LO3/B;->b:Z

    .line 80
    .line 81
    if-nez p1, :cond_4

    .line 82
    .line 83
    iput-object v3, p0, LO3/B;->g:LO3/B$k;

    .line 84
    .line 85
    :cond_4
    :goto_0
    return-object v0
.end method
