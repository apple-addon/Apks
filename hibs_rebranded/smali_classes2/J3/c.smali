.class public LJ3/c;
.super LJ3/d;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/c$b;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public transient y:Ljava/lang/Exception;

.field public volatile transient z:La4/s;


# direct methods
.method public constructor <init>(LJ3/d;)V
    .locals 1

    .line 2
    iget-boolean v0, p1, LJ3/d;->q:Z

    invoke-direct {p0, p1, v0}, LJ3/d;-><init>(LJ3/d;Z)V

    return-void
.end method

.method public constructor <init>(LJ3/d;LK3/c;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;LK3/c;)V

    return-void
.end method

.method public constructor <init>(LJ3/d;LK3/s;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;LK3/s;)V

    return-void
.end method

.method public constructor <init>(LJ3/d;La4/s;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;La4/s;)V

    return-void
.end method

.method public constructor <init>(LJ3/d;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/d;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 6
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;Ljava/util/Set;)V

    return-void
.end method

.method public constructor <init>(LJ3/d;Z)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;Z)V

    return-void
.end method

.method public constructor <init>(LJ3/e;LG3/c;LK3/c;Ljava/util/Map;Ljava/util/HashSet;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/e;",
            "LG3/c;",
            "LK3/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p7}, LJ3/d;-><init>(LJ3/e;LG3/c;LK3/c;Ljava/util/Map;Ljava/util/Set;ZZ)V

    return-void
.end method


# virtual methods
.method public A0()LJ3/d;
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/d;->m:LK3/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LK3/c;->q()[LJ3/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LK3/b;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0}, LK3/b;-><init>(LJ3/d;[LJ3/v;)V

    .line 10
    .line 11
    .line 12
    return-object v1
.end method

.method public I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/d;->w:LK3/s;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LK3/s;->e()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/l;->v3(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, LJ3/d;->w:LK3/s;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2, p1}, LK3/s;->d(Ljava/lang/String;Lcom/fasterxml/jackson/core/l;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2}, LJ3/d;->J0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_0
    iget-boolean v0, p0, LJ3/d;->k:Z

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2}, LJ3/c;->s1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_1
    iget-object v0, p0, LJ3/d;->v:LK3/g;

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0, p1, p2}, LJ3/c;->q1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_2
    invoke-virtual {p0, p1, p2}, LJ3/d;->K0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v0, p0, LJ3/d;->n:[LK3/D;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0, p2, p1}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-object p1

    .line 69
    :cond_4
    iget-object v0, p0, LJ3/d;->g:LJ3/y;

    .line 70
    .line 71
    invoke-virtual {v0, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->p()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_5

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->s2()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-eqz v2, :cond_5

    .line 89
    .line 90
    invoke-virtual {p0, p1, p2, v0, v2}, LJ3/d;->u0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    :cond_5
    iget-object v2, p0, LJ3/d;->n:[LK3/D;

    .line 94
    .line 95
    if-eqz v2, :cond_6

    .line 96
    .line 97
    invoke-virtual {p0, p2, v0}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    iget-boolean v2, p0, LJ3/d;->r:Z

    .line 101
    .line 102
    if-eqz v2, :cond_7

    .line 103
    .line 104
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-eqz v2, :cond_7

    .line 109
    .line 110
    invoke-virtual {p0, p1, p2, v0, v2}, LJ3/c;->u1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :cond_7
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/l;->v3(I)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_a

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    :cond_8
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 126
    .line 127
    .line 128
    iget-object v2, p0, LJ3/d;->m:LK3/c;

    .line 129
    .line 130
    invoke-virtual {v2, v1}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    if-eqz v2, :cond_9

    .line 135
    .line 136
    :try_start_0
    invoke-virtual {v2, p1, p2, v0}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :catch_0
    move-exception v2

    .line 141
    invoke-virtual {p0, v2, v0, v1, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_9
    invoke-virtual {p0, p1, p2, v0, v1}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C3()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-nez v1, :cond_8

    .line 153
    .line 154
    :cond_a
    return-object v0
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->z3()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 2
    iget-boolean v0, p0, LJ3/d;->l:Z

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, LJ3/c;->w1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 5
    iget-object v0, p0, LJ3/d;->w:LK3/s;

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {p0, p1, p2}, LJ3/d;->M0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 7
    :cond_1
    invoke-virtual {p0, p1, p2}, LJ3/c;->I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 8
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, LJ3/c;->k1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    invoke-virtual {p1, p3}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 10
    iget-object v0, p0, LJ3/d;->n:[LK3/D;

    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0, p2, p3}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 12
    :cond_0
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {p0, p1, p2, p3}, LJ3/c;->t1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 14
    :cond_1
    iget-object v0, p0, LJ3/d;->v:LK3/g;

    if-eqz v0, :cond_2

    .line 15
    invoke-virtual {p0, p1, p2, p3}, LJ3/c;->r1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 16
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->z3()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 17
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C3()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    return-object p3

    :cond_3
    const/4 v0, 0x5

    .line 18
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->v3(I)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    move-result-object v0

    .line 20
    :cond_4
    iget-boolean v1, p0, LJ3/d;->r:Z

    if-eqz v1, :cond_5

    .line 21
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 22
    invoke-virtual {p0, p1, p2, p3, v1}, LJ3/c;->u1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 23
    :cond_5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 24
    iget-object v1, p0, LJ3/d;->m:LK3/c;

    invoke-virtual {v1, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 25
    :try_start_0
    invoke-virtual {v1, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    .line 26
    invoke-virtual {p0, v1, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    goto :goto_0

    .line 27
    :cond_6
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C3()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    :cond_7
    return-object p3
.end method

.method public e1(LK3/c;)LJ3/d;
    .locals 1

    .line 1
    new-instance v0, LJ3/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/c;-><init>(LJ3/d;LK3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic f1(Ljava/util/Set;)LJ3/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ3/c;->x1(Ljava/util/Set;)LJ3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g1(LK3/s;)LJ3/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ3/c;->y1(LK3/s;)LJ3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j1()Ljava/lang/Exception;
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/c;->y:Ljava/lang/Exception;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/NullPointerException;

    .line 6
    .line 7
    const-string v1, "JSON Creator returned null"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LJ3/c;->y:Ljava/lang/Exception;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LJ3/c;->y:Ljava/lang/Exception;

    .line 15
    .line 16
    return-object v0
.end method

.method public final k1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    sget-object v0, LJ3/c$a;->a:[I

    .line 4
    .line 5
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_0
    iget-boolean v0, p0, LJ3/d;->l:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p3}, LJ3/c;->w1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object p3, p0, LJ3/d;->w:LK3/s;

    .line 25
    .line 26
    if-eqz p3, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, LJ3/d;->M0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    invoke-virtual {p0, p1, p2}, LJ3/c;->I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_1
    invoke-virtual {p0, p1, p2}, LJ3/d;->D0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :pswitch_2
    invoke-virtual {p0, p1, p2}, LJ3/c;->n1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :pswitch_3
    invoke-virtual {p0, p1, p2}, LJ3/d;->E0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :pswitch_4
    invoke-virtual {p0, p1, p2}, LJ3/d;->G0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :pswitch_5
    invoke-virtual {p0, p1, p2}, LJ3/d;->F0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :pswitch_6
    invoke-virtual {p0, p1, p2}, LJ3/d;->H0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :pswitch_7
    invoke-virtual {p0, p1, p2}, LJ3/d;->L0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_2
    :goto_0
    invoke-virtual {p0, p2}, LL3/A;->g0(LG3/g;)LG3/j;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    invoke-virtual {p2, p3, p1}, LG3/g;->i0(LG3/j;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final l1(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;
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
    iget-object v0, p0, LJ3/d;->e:LG3/j;

    .line 8
    .line 9
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p3}, LJ3/v;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p0, p1, v0, p3, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public m1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p1}, LG3/g;->K(Ljava/lang/Class;)LG3/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    throw p1
.end method

.method public n1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->V3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, La4/B;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, La4/B;->i3()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, La4/B;->v4(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    iget-boolean v0, p0, LJ3/d;->l:Z

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    sget-object v0, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, v0}, LJ3/c;->w1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p0, p1, p2}, LJ3/c;->I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 38
    .line 39
    .line 40
    return-object p2

    .line 41
    :cond_1
    invoke-virtual {p0, p2}, LL3/A;->g0(LG3/g;)LG3/j;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p2, v0, p1}, LG3/g;->i0(LG3/j;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public o0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/d;->j:LK3/v;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/d;->w:LK3/s;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, v1}, LK3/v;->h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-boolean v2, p0, LJ3/d;->r:Z

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v2, v3

    .line 20
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    move-object v5, v3

    .line 25
    move-object v6, v5

    .line 26
    :goto_1
    sget-object v7, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    if-ne v4, v7, :cond_d

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v4}, LK3/y;->l(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_1

    .line 42
    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :cond_1
    invoke-virtual {v0, v4}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    if-eqz v7, :cond_6

    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-virtual {v7, v2}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 60
    .line 61
    .line 62
    goto/16 :goto_3

    .line 63
    .line 64
    :cond_2
    invoke-virtual {p0, p1, p2, v7}, LJ3/c;->l1(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v1, v7, v4}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_c

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 75
    .line 76
    .line 77
    :try_start_0
    invoke-virtual {v0, p2, v1}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    goto :goto_2

    .line 82
    :catch_0
    move-exception v0

    .line 83
    invoke-virtual {p0, v0, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :goto_2
    if-nez v0, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p0}, LJ3/c;->j1()Ljava/lang/Exception;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p2, p1, v3, v0}, LG3/g;->d0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iget-object v2, p0, LJ3/d;->e:LG3/j;

    .line 110
    .line 111
    invoke-virtual {v2}, LG3/j;->g()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    if-eq v1, v2, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0, p1, p2, v0, v6}, LJ3/d;->U0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1

    .line 122
    :cond_4
    if-eqz v6, :cond_5

    .line 123
    .line 124
    invoke-virtual {p0, p2, v0, v6}, LJ3/d;->V0(LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :cond_5
    invoke-virtual {p0, p1, p2, v0}, LJ3/c;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    return-object p1

    .line 133
    :cond_6
    iget-object v7, p0, LJ3/d;->m:LK3/c;

    .line 134
    .line 135
    invoke-virtual {v7, v4}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    if-eqz v7, :cond_8

    .line 140
    .line 141
    :try_start_1
    invoke-virtual {p0, p1, p2, v7}, LJ3/c;->l1(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v1, v7, v4}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V
    :try_end_1
    .catch LJ3/w; {:try_start_1 .. :try_end_1} :catch_1

    .line 146
    .line 147
    .line 148
    goto :goto_3

    .line 149
    :catch_1
    move-exception v4

    .line 150
    invoke-virtual {p0, p2, v7, v1, v4}, LJ3/c;->v1(LG3/g;LJ3/v;LK3/y;LJ3/w;)LJ3/c$b;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    if-nez v5, :cond_7

    .line 155
    .line 156
    new-instance v5, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    :cond_7
    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_8
    iget-object v7, p0, LJ3/d;->p:Ljava/util/Set;

    .line 166
    .line 167
    if-eqz v7, :cond_9

    .line 168
    .line 169
    invoke-interface {v7, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-eqz v7, :cond_9

    .line 174
    .line 175
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-virtual {p0, p1, p2, v7, v4}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_9
    iget-object v7, p0, LJ3/d;->o:LJ3/u;

    .line 184
    .line 185
    if-eqz v7, :cond_a

    .line 186
    .line 187
    :try_start_2
    invoke-virtual {v7, p1, p2}, LJ3/u;->b(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    invoke-virtual {v1, v7, v4, v8}, LK3/y;->c(LJ3/u;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :catch_2
    move-exception v7

    .line 196
    iget-object v8, p0, LJ3/d;->e:LG3/j;

    .line 197
    .line 198
    invoke-virtual {v8}, LG3/j;->g()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    invoke-virtual {p0, v7, v8, v4, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 203
    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_a
    if-nez v6, :cond_b

    .line 207
    .line 208
    new-instance v6, La4/B;

    .line 209
    .line 210
    invoke-direct {v6, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 211
    .line 212
    .line 213
    :cond_b
    invoke-virtual {v6, v4}, La4/B;->m3(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v6, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 217
    .line 218
    .line 219
    :cond_c
    :goto_3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :cond_d
    :try_start_3
    invoke-virtual {v0, p2, v1}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 229
    goto :goto_4

    .line 230
    :catch_3
    move-exception p1

    .line 231
    invoke-virtual {p0, p1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-object p1, v3

    .line 235
    :goto_4
    if-eqz v5, :cond_e

    .line 236
    .line 237
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_e

    .line 246
    .line 247
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    check-cast v1, LJ3/c$b;

    .line 252
    .line 253
    invoke-virtual {v1, p1}, LJ3/c$b;->e(Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_e
    if-eqz v6, :cond_10

    .line 258
    .line 259
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    iget-object v1, p0, LJ3/d;->e:LG3/j;

    .line 264
    .line 265
    invoke-virtual {v1}, LG3/j;->g()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    if-eq v0, v1, :cond_f

    .line 270
    .line 271
    invoke-virtual {p0, v3, p2, p1, v6}, LJ3/d;->U0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    return-object p1

    .line 276
    :cond_f
    invoke-virtual {p0, p2, p1, v6}, LJ3/d;->V0(LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    :cond_10
    return-object p1
.end method

.method public o1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/d;->v:LK3/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LK3/g;->i()LK3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LJ3/d;->j:LK3/v;

    .line 8
    .line 9
    iget-object v2, p0, LJ3/d;->w:LK3/s;

    .line 10
    .line 11
    invoke-virtual {v1, p1, p2, v2}, LK3/v;->h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, La4/B;

    .line 16
    .line 17
    invoke-direct {v3, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, La4/B;->W3()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    :goto_0
    sget-object v5, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    if-ne v4, v5, :cond_9

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v4}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const/4 v6, 0x0

    .line 43
    if-eqz v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2, v4, v6}, LK3/g;->g(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_0
    invoke-virtual {p0, p1, p2, v5}, LJ3/c;->l1(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-virtual {v2, v5, v6}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_8

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    :try_start_0
    invoke-virtual {v1, p2, v2}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    :goto_1
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 72
    .line 73
    if-ne v5, v2, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iget-object v3, p0, LJ3/d;->e:LG3/j;

    .line 91
    .line 92
    invoke-virtual {v3}, LG3/j;->g()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-eq v2, v3, :cond_2

    .line 97
    .line 98
    iget-object p1, p0, LJ3/d;->e:LG3/j;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/4 v1, 0x2

    .line 105
    new-array v1, v1, [Ljava/lang/Object;

    .line 106
    .line 107
    const/4 v2, 0x0

    .line 108
    aput-object p1, v1, v2

    .line 109
    .line 110
    const/4 v2, 0x1

    .line 111
    aput-object v0, v1, v2

    .line 112
    .line 113
    const-string v0, "Cannot create polymorphic instances with external type ids (%s -> %s)"

    .line 114
    .line 115
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {p2, p1, v0}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    return-object p1

    .line 124
    :cond_2
    invoke-virtual {v0, p1, p2, v1}, LK3/g;->f(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :catch_0
    move-exception v5

    .line 130
    iget-object v6, p0, LJ3/d;->e:LG3/j;

    .line 131
    .line 132
    invoke-virtual {v6}, LG3/j;->g()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {p0, v5, v6, v4, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    invoke-virtual {v2, v4}, LK3/y;->l(Ljava/lang/String;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_4

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_4
    iget-object v5, p0, LJ3/d;->m:LK3/c;

    .line 148
    .line 149
    invoke-virtual {v5, v4}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    if-eqz v5, :cond_5

    .line 154
    .line 155
    invoke-virtual {v5, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-virtual {v2, v5, v4}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_5
    invoke-virtual {v0, p1, p2, v4, v6}, LK3/g;->g(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_6

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    iget-object v5, p0, LJ3/d;->p:Ljava/util/Set;

    .line 171
    .line 172
    if-eqz v5, :cond_7

    .line 173
    .line 174
    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_7

    .line 179
    .line 180
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {p0, p1, p2, v5, v4}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_7
    iget-object v5, p0, LJ3/d;->o:LJ3/u;

    .line 189
    .line 190
    if-eqz v5, :cond_8

    .line 191
    .line 192
    invoke-virtual {v5, p1, p2}, LJ3/u;->b(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    invoke-virtual {v2, v5, v4, v6}, LK3/y;->c(LJ3/u;Ljava/lang/String;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    :cond_8
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_9
    invoke-virtual {v3}, La4/B;->i3()V

    .line 206
    .line 207
    .line 208
    :try_start_1
    invoke-virtual {v0, p1, p2, v2, v1}, LK3/g;->e(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/y;LK3/v;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 212
    return-object p1

    .line 213
    :catch_1
    move-exception p1

    .line 214
    invoke-virtual {p0, p1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    return-object p1
.end method

.method public p1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LJ3/d;->j:LK3/v;

    .line 3
    .line 4
    iget-object v2, p0, LJ3/d;->w:LK3/s;

    .line 5
    .line 6
    invoke-virtual {v1, p1, p2, v2}, LK3/v;->h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    new-instance v3, La4/B;

    .line 11
    .line 12
    invoke-direct {v3, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v3}, La4/B;->W3()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    :goto_0
    sget-object v5, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    if-ne v4, v5, :cond_9

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v4}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    if-eqz v5, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, v5}, LJ3/c;->l1(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v2, v5, v4}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_8

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    :try_start_0
    invoke-virtual {v1, p2, v2}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-exception v1

    .line 60
    invoke-virtual {p0, v1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_1
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 68
    .line 69
    if-ne v4, v2, :cond_0

    .line 70
    .line 71
    invoke-virtual {v3, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    goto :goto_2

    .line 79
    :cond_0
    sget-object v2, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 80
    .line 81
    if-eq v4, v2, :cond_1

    .line 82
    .line 83
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    const/4 v7, 0x1

    .line 92
    new-array v7, v7, [Ljava/lang/Object;

    .line 93
    .line 94
    aput-object v4, v7, v0

    .line 95
    .line 96
    const-string v4, "Attempted to unwrap \'%s\' value"

    .line 97
    .line 98
    invoke-virtual {p2, p0, v2, v4, v7}, LG3/g;->e1(LG3/k;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    invoke-virtual {v3}, La4/B;->i3()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    iget-object v4, p0, LJ3/d;->e:LG3/j;

    .line 109
    .line 110
    invoke-virtual {v4}, LG3/j;->g()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    if-eq v2, v4, :cond_2

    .line 115
    .line 116
    new-array p1, v0, [Ljava/lang/Object;

    .line 117
    .line 118
    const-string v0, "Cannot create polymorphic instances with unwrapped values"

    .line 119
    .line 120
    invoke-virtual {p2, v5, v0, p1}, LG3/g;->R0(LG3/d;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    return-object v6

    .line 124
    :cond_2
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    .line 125
    .line 126
    invoke-virtual {v0, p1, p2, v1, v3}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    return-object p1

    .line 131
    :cond_3
    invoke-virtual {v2, v4}, LK3/y;->l(Ljava/lang/String;)Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-eqz v5, :cond_4

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    iget-object v5, p0, LJ3/d;->m:LK3/c;

    .line 139
    .line 140
    invoke-virtual {v5, v4}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    if-eqz v5, :cond_5

    .line 145
    .line 146
    invoke-virtual {p0, p1, p2, v5}, LJ3/c;->l1(Lcom/fasterxml/jackson/core/l;LG3/g;LJ3/v;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v2, v5, v4}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_5
    iget-object v5, p0, LJ3/d;->p:Ljava/util/Set;

    .line 155
    .line 156
    if-eqz v5, :cond_6

    .line 157
    .line 158
    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-virtual {p0, p1, p2, v5, v4}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_6
    iget-object v5, p0, LJ3/d;->o:LJ3/u;

    .line 173
    .line 174
    if-nez v5, :cond_7

    .line 175
    .line 176
    invoke-virtual {v3, v4}, La4/B;->m3(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 180
    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_7
    invoke-static {p1}, La4/B;->t4(Lcom/fasterxml/jackson/core/l;)La4/B;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-virtual {v3, v4}, La4/B;->m3(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3, v5}, La4/B;->s4(La4/B;)La4/B;

    .line 191
    .line 192
    .line 193
    :try_start_1
    iget-object v6, p0, LJ3/d;->o:LJ3/u;

    .line 194
    .line 195
    invoke-virtual {v5}, La4/B;->x4()Lcom/fasterxml/jackson/core/l;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-virtual {v6, v5, p2}, LJ3/u;->b(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-virtual {v2, v6, v4, v5}, LK3/y;->c(LJ3/u;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 204
    .line 205
    .line 206
    goto :goto_3

    .line 207
    :catch_1
    move-exception v5

    .line 208
    iget-object v6, p0, LJ3/d;->e:LG3/j;

    .line 209
    .line 210
    invoke-virtual {v6}, LG3/j;->g()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    invoke-virtual {p0, v5, v6, v4, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 215
    .line 216
    .line 217
    :cond_8
    :goto_3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_9
    :try_start_2
    invoke-virtual {v1, p2, v2}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 227
    iget-object v1, p0, LJ3/d;->u:LK3/C;

    .line 228
    .line 229
    invoke-virtual {v1, p1, p2, v0, v3}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    return-object p1

    .line 234
    :catch_2
    move-exception p1

    .line 235
    invoke-virtual {p0, p1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    return-object v6
.end method

.method public q1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/d;->j:LK3/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LJ3/c;->o1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, LJ3/d;->h:LG3/k;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LJ3/d;->g:LJ3/y;

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v1, p2, p1}, LJ3/y;->u(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    iget-object v0, p0, LJ3/d;->g:LJ3/y;

    .line 26
    .line 27
    invoke-virtual {v0, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, p1, p2, v0}, LJ3/c;->r1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public r1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LJ3/d;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, LJ3/d;->v:LK3/g;

    .line 12
    .line 13
    invoke-virtual {v1}, LK3/g;->i()LK3/g;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    :goto_1
    sget-object v3, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    if-ne v2, v3, :cond_7

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v4, p0, LJ3/d;->m:LK3/c;

    .line 34
    .line 35
    invoke-virtual {v4, v2}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    if-eqz v4, :cond_3

    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/fasterxml/jackson/core/p;->g()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v1, p1, p2, v2, p3}, LK3/g;->h(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_1
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-virtual {v4, v0}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    :try_start_0
    invoke-virtual {v4, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :catch_0
    move-exception v3

    .line 67
    invoke-virtual {p0, v3, p3, v2, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object v3, p0, LJ3/d;->p:Ljava/util/Set;

    .line 72
    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0, p1, p2, p3, v2}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    invoke-virtual {v1, p1, p2, v2, p3}, LK3/g;->g(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_5

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    iget-object v3, p0, LJ3/d;->o:LJ3/u;

    .line 93
    .line 94
    if-eqz v3, :cond_6

    .line 95
    .line 96
    :try_start_1
    invoke-virtual {v3, p1, p2, p3, v2}, LJ3/u;->c(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :catch_1
    move-exception v3

    .line 101
    invoke-virtual {p0, v3, p3, v2, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_6
    invoke-virtual {p0, p1, p2, p3, v2}, LJ3/d;->i0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    goto :goto_1

    .line 113
    :cond_7
    invoke-virtual {v1, p1, p2, p3}, LK3/g;->f(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public s1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/d;->h:LG3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LJ3/d;->g:LJ3/y;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v1, p2, p1}, LJ3/y;->u(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, LJ3/d;->j:LK3/v;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2}, LJ3/c;->p1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    new-instance v0, La4/B;

    .line 26
    .line 27
    invoke-direct {v0, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, La4/B;->W3()V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, LJ3/d;->g:LJ3/y;

    .line 34
    .line 35
    invoke-virtual {v1, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, LJ3/d;->n:[LK3/D;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, p2, v1}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-boolean v2, p0, LJ3/d;->r:Z

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    move-object v2, v3

    .line 60
    :goto_0
    const/4 v4, 0x5

    .line 61
    invoke-virtual {p1, v4}, Lcom/fasterxml/jackson/core/l;->v3(I)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    :cond_4
    :goto_1
    if-eqz v3, :cond_9

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    .line 76
    iget-object v4, p0, LJ3/d;->m:LK3/c;

    .line 77
    .line 78
    invoke-virtual {v4, v3}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-eqz v4, :cond_6

    .line 83
    .line 84
    if-eqz v2, :cond_5

    .line 85
    .line 86
    invoke-virtual {v4, v2}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-nez v5, :cond_5

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    :try_start_0
    invoke-virtual {v4, p1, p2, v1}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :catch_0
    move-exception v4

    .line 101
    invoke-virtual {p0, v4, v1, v3, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_6
    iget-object v4, p0, LJ3/d;->p:Ljava/util/Set;

    .line 106
    .line 107
    if-eqz v4, :cond_7

    .line 108
    .line 109
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_7

    .line 114
    .line 115
    invoke-virtual {p0, p1, p2, v1, v3}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_7
    iget-object v4, p0, LJ3/d;->o:LJ3/u;

    .line 120
    .line 121
    if-nez v4, :cond_8

    .line 122
    .line 123
    invoke-virtual {v0, v3}, La4/B;->m3(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_8
    invoke-static {p1}, La4/B;->t4(Lcom/fasterxml/jackson/core/l;)La4/B;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v0, v3}, La4/B;->m3(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v4}, La4/B;->s4(La4/B;)La4/B;

    .line 138
    .line 139
    .line 140
    :try_start_1
    iget-object v5, p0, LJ3/d;->o:LJ3/u;

    .line 141
    .line 142
    invoke-virtual {v4}, La4/B;->x4()Lcom/fasterxml/jackson/core/l;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {v5, v4, p2, v1, v3}, LJ3/u;->c(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :catch_1
    move-exception v4

    .line 151
    invoke-virtual {p0, v4, v1, v3, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 152
    .line 153
    .line 154
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C3()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    goto :goto_1

    .line 159
    :cond_9
    invoke-virtual {v0}, La4/B;->i3()V

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, LJ3/d;->u:LK3/C;

    .line 163
    .line 164
    invoke-virtual {v2, p1, p2, v1, v0}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    return-object v1
.end method

.method public t1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    new-instance v1, La4/B;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, La4/B;->W3()V

    .line 19
    .line 20
    .line 21
    iget-boolean v2, p0, LJ3/d;->r:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_0
    sget-object v3, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    if-ne v0, v3, :cond_6

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v3, p0, LJ3/d;->m:LK3/c;

    .line 40
    .line 41
    invoke-virtual {v3, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    invoke-virtual {v3, v2}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :try_start_0
    invoke-virtual {v3, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catch_0
    move-exception v3

    .line 67
    invoke-virtual {p0, v3, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    iget-object v3, p0, LJ3/d;->p:Ljava/util/Set;

    .line 72
    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    iget-object v3, p0, LJ3/d;->o:LJ3/u;

    .line 86
    .line 87
    if-nez v3, :cond_5

    .line 88
    .line 89
    invoke-virtual {v1, v0}, La4/B;->m3(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    invoke-static {p1}, La4/B;->t4(Lcom/fasterxml/jackson/core/l;)La4/B;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v1, v0}, La4/B;->m3(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v3}, La4/B;->s4(La4/B;)La4/B;

    .line 104
    .line 105
    .line 106
    :try_start_1
    iget-object v4, p0, LJ3/d;->o:LJ3/u;

    .line 107
    .line 108
    invoke-virtual {v3}, La4/B;->x4()Lcom/fasterxml/jackson/core/l;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v4, v3, p2, p3, v0}, LJ3/u;->c(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :catch_1
    move-exception v3

    .line 117
    invoke-virtual {p0, v3, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 118
    .line 119
    .line 120
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    goto :goto_0

    .line 125
    :cond_6
    invoke-virtual {v1}, La4/B;->i3()V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    .line 129
    .line 130
    invoke-virtual {v0, p1, p2, p3, v1}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    return-object p3
.end method

.method public final u1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->v3(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LJ3/d;->m:LK3/c;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1, p4}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :try_start_0
    invoke-virtual {v1, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception v1

    .line 38
    invoke-virtual {p0, v1, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C3()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    :cond_3
    return-object p3
.end method

.method public unwrappingDeserializer(La4/s;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/s;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LJ3/c;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, LJ3/c;->z:La4/s;

    .line 11
    .line 12
    if-ne v0, p1, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    iput-object p1, p0, LJ3/c;->z:La4/s;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :try_start_0
    new-instance v1, LJ3/c;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1}, LJ3/c;-><init>(LJ3/d;La4/s;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LJ3/c;->z:La4/s;

    .line 24
    .line 25
    return-object v1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    iput-object v0, p0, LJ3/c;->z:La4/s;

    .line 28
    .line 29
    throw p1
.end method

.method public final v1(LG3/g;LJ3/v;LK3/y;LJ3/w;)LJ3/c$b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    new-instance v6, LJ3/c$b;

    .line 2
    .line 3
    invoke-virtual {p2}, LJ3/v;->getType()LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    move-object v0, v6

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p4

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LJ3/c$b;-><init>(LG3/g;LJ3/w;LG3/j;LK3/y;LJ3/v;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p4}, LJ3/w;->A()LK3/z;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1, v6}, LK3/z;->a(LK3/z$a;)V

    .line 20
    .line 21
    .line 22
    return-object v6
.end method

.method public final w1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p3, p0, LJ3/d;->g:LJ3/y;

    .line 2
    .line 3
    invoke-virtual {p3, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p1, p3}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->v3(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LJ3/d;->m:LK3/c;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    :try_start_0
    invoke-virtual {v1, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v1

    .line 37
    invoke-virtual {p0, v1, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C3()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    :cond_2
    return-object p3
.end method

.method public x1(Ljava/util/Set;)LJ3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LJ3/c;"
        }
    .end annotation

    .line 1
    new-instance v0, LJ3/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/c;-><init>(LJ3/d;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y1(LK3/s;)LJ3/c;
    .locals 1

    .line 1
    new-instance v0, LJ3/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/c;-><init>(LJ3/d;LK3/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
