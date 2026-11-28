.class public LL3/m;
.super LL3/A;
.source "SourceFile"

# interfaces
.implements LJ3/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/A<",
        "Ljava/lang/Object;",
        ">;",
        "LJ3/i;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final e:LG3/j;

.field public final f:Z

.field public final g:LO3/i;

.field public final h:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "*>;"
        }
    .end annotation
.end field

.field public final i:LJ3/y;

.field public final j:[LJ3/v;

.field public transient k:LK3/v;


# direct methods
.method public constructor <init>(LL3/m;LG3/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/m;",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .line 15
    iget-object v0, p1, LL3/A;->a:Ljava/lang/Class;

    invoke-direct {p0, v0}, LL3/A;-><init>(Ljava/lang/Class;)V

    .line 16
    iget-object v0, p1, LL3/m;->e:LG3/j;

    iput-object v0, p0, LL3/m;->e:LG3/j;

    .line 17
    iget-object v0, p1, LL3/m;->g:LO3/i;

    iput-object v0, p0, LL3/m;->g:LO3/i;

    .line 18
    iget-boolean v0, p1, LL3/m;->f:Z

    iput-boolean v0, p0, LL3/m;->f:Z

    .line 19
    iget-object v0, p1, LL3/m;->i:LJ3/y;

    iput-object v0, p0, LL3/m;->i:LJ3/y;

    .line 20
    iget-object p1, p1, LL3/m;->j:[LJ3/v;

    iput-object p1, p0, LL3/m;->j:[LJ3/v;

    .line 21
    iput-object p2, p0, LL3/m;->h:LG3/k;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LO3/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LO3/i;",
            ")V"
        }
    .end annotation

    .line 8
    invoke-direct {p0, p1}, LL3/A;-><init>(Ljava/lang/Class;)V

    .line 9
    iput-object p2, p0, LL3/m;->g:LO3/i;

    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, LL3/m;->f:Z

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, LL3/m;->e:LG3/j;

    .line 12
    iput-object p1, p0, LL3/m;->h:LG3/k;

    .line 13
    iput-object p1, p0, LL3/m;->i:LJ3/y;

    .line 14
    iput-object p1, p0, LL3/m;->j:[LJ3/v;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LO3/i;LG3/j;LJ3/y;[LJ3/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LO3/i;",
            "LG3/j;",
            "LJ3/y;",
            "[",
            "LJ3/v;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LL3/A;-><init>(Ljava/lang/Class;)V

    .line 2
    iput-object p2, p0, LL3/m;->g:LO3/i;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, LL3/m;->f:Z

    .line 4
    const-class p1, Ljava/lang/String;

    invoke-virtual {p3, p1}, LG3/j;->k(Ljava/lang/Class;)Z

    move-result p1

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    move-object p3, p2

    :cond_0
    iput-object p3, p0, LL3/m;->e:LG3/j;

    .line 5
    iput-object p2, p0, LL3/m;->h:LG3/k;

    .line 6
    iput-object p4, p0, LL3/m;->i:LJ3/y;

    .line 7
    iput-object p5, p0, LL3/m;->j:[LJ3/v;

    return-void
.end method

.method private o0(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Throwable;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, La4/h;->M(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, La4/h;->n0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    sget-object v0, LG3/h;->r:LG3/h;

    .line 11
    .line 12
    invoke-virtual {p2, v0}, LG3/g;->z0(LG3/h;)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p2, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 22
    :goto_1
    instance-of v0, p1, Ljava/io/IOException;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    instance-of p2, p1, Lcom/fasterxml/jackson/core/n;

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    check-cast p1, Ljava/io/IOException;

    .line 34
    .line 35
    throw p1

    .line 36
    :cond_3
    if-nez p2, :cond_4

    .line 37
    .line 38
    invoke-static {p1}, La4/h;->p0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 39
    .line 40
    .line 41
    :cond_4
    :goto_2
    return-object p1
.end method


# virtual methods
.method public a(LG3/g;LG3/d;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/d;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/m;->h:LG3/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LL3/m;->e:LG3/j;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LL3/m;->j:[LJ3/v;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LL3/m;

    .line 14
    .line 15
    invoke-virtual {p1, v0, p2}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p0, p1}, LL3/m;-><init>(LL3/m;LG3/k;)V

    .line 20
    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    return-object p0
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/m;->h:LG3/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-boolean v0, p0, LL3/m;->f:Z

    .line 12
    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v2, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    if-eq v0, v2, :cond_4

    .line 22
    .line 23
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, LL3/m;->j:[LJ3/v;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->z3()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    iget-object v0, p0, LL3/m;->k:LK3/v;

    .line 39
    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    iget-object v0, p0, LL3/m;->i:LJ3/y;

    .line 43
    .line 44
    iget-object v1, p0, LL3/m;->j:[LJ3/v;

    .line 45
    .line 46
    sget-object v2, LG3/q;->u:LG3/q;

    .line 47
    .line 48
    invoke-virtual {p2, v2}, LG3/g;->w(LG3/q;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-static {p2, v0, v1, v2}, LK3/v;->d(LG3/g;LJ3/y;[LJ3/v;Z)LK3/v;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, LL3/m;->k:LK3/v;

    .line 57
    .line 58
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LL3/m;->k:LK3/v;

    .line 62
    .line 63
    invoke-virtual {p0, p1, p2, v0}, LL3/m;->n0(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/v;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :cond_3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->q3()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->F2()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :goto_1
    :try_start_0
    iget-object v0, p0, LL3/m;->g:LO3/i;

    .line 78
    .line 79
    iget-object v2, p0, LL3/A;->a:Ljava/lang/Class;

    .line 80
    .line 81
    const/4 v3, 0x1

    .line 82
    new-array v3, v3, [Ljava/lang/Object;

    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    aput-object p1, v3, v4

    .line 86
    .line 87
    invoke-virtual {v0, v2, v3}, LO3/i;->I(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    return-object p1

    .line 92
    :catch_0
    move-exception v0

    .line 93
    invoke-static {v0}, La4/h;->q0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sget-object v2, LG3/h;->z:LG3/h;

    .line 98
    .line 99
    invoke-virtual {p2, v2}, LG3/g;->z0(LG3/h;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_5

    .line 104
    .line 105
    instance-of v2, v0, Ljava/lang/IllegalArgumentException;

    .line 106
    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    return-object v1

    .line 110
    :cond_5
    iget-object v1, p0, LL3/A;->a:Ljava/lang/Class;

    .line 111
    .line 112
    invoke-virtual {p2, v1, p1, v0}, LG3/g;->d0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :cond_6
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 118
    .line 119
    .line 120
    :try_start_1
    iget-object p1, p0, LL3/m;->g:LO3/i;

    .line 121
    .line 122
    invoke-virtual {p1}, LO3/i;->w()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 126
    return-object p1

    .line 127
    :catch_1
    move-exception p1

    .line 128
    invoke-static {p1}, La4/h;->q0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iget-object v0, p0, LL3/A;->a:Ljava/lang/Class;

    .line 133
    .line 134
    invoke-virtual {p2, v0, v1, p1}, LG3/g;->d0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    return-object p1
.end method

.method public deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/m;->h:LG3/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LL3/m;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p3, p1, p2}, LS3/e;->c(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public isCachable()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final m0(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p3, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    move-exception p1

    .line 7
    invoke-virtual {p0}, LL3/A;->handledType()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p3}, LJ3/v;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p0, p1, v0, p3, p2}, LL3/m;->q0(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public n0(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/v;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p3, p1, p2, v0}, LK3/v;->h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    if-ne v1, v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, v1}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2, v2}, LL3/m;->m0(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v2, v1}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-virtual {v0, v1}, LK3/y;->l(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p3, p2, v0}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public q0(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p4}, LL3/m;->o0(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p2, p3}, LG3/l;->y(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)LG3/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    throw p1
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p1
.end method
