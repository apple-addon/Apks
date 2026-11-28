.class public LJ3/h;
.super LJ3/d;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final y:LO3/i;

.field public final z:LG3/j;


# direct methods
.method public constructor <init>(LJ3/e;LG3/c;LG3/j;LK3/c;Ljava/util/Map;Ljava/util/Set;ZZ)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/e;",
            "LG3/c;",
            "LG3/j;",
            "LK3/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;ZZ)V"
        }
    .end annotation

    .line 1
    move-object v8, p0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move-object v4, p5

    move-object v5, p6

    move/from16 v6, p7

    move/from16 v7, p8

    .line 2
    invoke-direct/range {v0 .. v7}, LJ3/d;-><init>(LJ3/e;LG3/c;LK3/c;Ljava/util/Map;Ljava/util/Set;ZZ)V

    move-object v0, p3

    .line 3
    iput-object v0, v8, LJ3/h;->z:LG3/j;

    .line 4
    invoke-virtual {p1}, LJ3/e;->q()LO3/i;

    move-result-object v0

    iput-object v0, v8, LJ3/h;->y:LO3/i;

    .line 5
    iget-object v0, v8, LJ3/d;->w:LK3/s;

    if-nez v0, :cond_0

    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot use Object Id with Builder-based deserialization (type "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    invoke-virtual {p2}, LG3/c;->E()LG3/j;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>(LJ3/e;LG3/c;LK3/c;Ljava/util/Map;Ljava/util/Set;ZZ)V
    .locals 9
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
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;ZZ)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 8
    invoke-virtual {p2}, LG3/c;->E()LG3/j;

    move-result-object v3

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move v7, p6

    move/from16 v8, p7

    .line 9
    invoke-direct/range {v0 .. v8}, LJ3/h;-><init>(LJ3/e;LG3/c;LG3/j;LK3/c;Ljava/util/Map;Ljava/util/Set;ZZ)V

    return-void
.end method

.method public constructor <init>(LJ3/h;)V
    .locals 1

    .line 10
    iget-boolean v0, p1, LJ3/d;->q:Z

    invoke-direct {p0, p1, v0}, LJ3/h;-><init>(LJ3/h;Z)V

    return-void
.end method

.method public constructor <init>(LJ3/h;LK3/c;)V
    .locals 0

    .line 23
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;LK3/c;)V

    .line 24
    iget-object p2, p1, LJ3/h;->y:LO3/i;

    iput-object p2, p0, LJ3/h;->y:LO3/i;

    .line 25
    iget-object p1, p1, LJ3/h;->z:LG3/j;

    iput-object p1, p0, LJ3/h;->z:LG3/j;

    return-void
.end method

.method public constructor <init>(LJ3/h;LK3/s;)V
    .locals 0

    .line 17
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;LK3/s;)V

    .line 18
    iget-object p2, p1, LJ3/h;->y:LO3/i;

    iput-object p2, p0, LJ3/h;->y:LO3/i;

    .line 19
    iget-object p1, p1, LJ3/h;->z:LG3/j;

    iput-object p1, p0, LJ3/h;->z:LG3/j;

    return-void
.end method

.method public constructor <init>(LJ3/h;La4/s;)V
    .locals 0

    .line 14
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;La4/s;)V

    .line 15
    iget-object p2, p1, LJ3/h;->y:LO3/i;

    iput-object p2, p0, LJ3/h;->y:LO3/i;

    .line 16
    iget-object p1, p1, LJ3/h;->z:LG3/j;

    iput-object p1, p0, LJ3/h;->z:LG3/j;

    return-void
.end method

.method public constructor <init>(LJ3/h;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/h;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 20
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;Ljava/util/Set;)V

    .line 21
    iget-object p2, p1, LJ3/h;->y:LO3/i;

    iput-object p2, p0, LJ3/h;->y:LO3/i;

    .line 22
    iget-object p1, p1, LJ3/h;->z:LG3/j;

    iput-object p1, p0, LJ3/h;->z:LG3/j;

    return-void
.end method

.method public constructor <init>(LJ3/h;Z)V
    .locals 0

    .line 11
    invoke-direct {p0, p1, p2}, LJ3/d;-><init>(LJ3/d;Z)V

    .line 12
    iget-object p2, p1, LJ3/h;->y:LO3/i;

    iput-object p2, p0, LJ3/h;->y:LO3/i;

    .line 13
    iget-object p1, p1, LJ3/h;->z:LG3/j;

    iput-object p1, p0, LJ3/h;->z:LG3/j;

    return-void
.end method

.method private final s1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;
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
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LJ3/d;->m:LK3/c;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    :try_start_0
    invoke-virtual {v1, p1, p2, p3}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_1

    .line 35
    :catch_0
    move-exception v1

    .line 36
    invoke-virtual {p0, v1, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-object p3
.end method


# virtual methods
.method public A0()LJ3/d;
    .locals 4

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
    new-instance v1, LK3/a;

    .line 8
    .line 9
    iget-object v2, p0, LJ3/h;->z:LG3/j;

    .line 10
    .line 11
    iget-object v3, p0, LJ3/h;->y:LO3/i;

    .line 12
    .line 13
    invoke-direct {v1, p0, v2, v0, v3}, LK3/a;-><init>(LJ3/d;LG3/j;[LJ3/v;LO3/i;)V

    .line 14
    .line 15
    .line 16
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
    iget-boolean v0, p0, LJ3/d;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, LJ3/h;->o1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, LJ3/d;->v:LK3/g;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, LJ3/h;->m1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-virtual {p0, p1, p2}, LJ3/d;->K0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_2
    iget-object v0, p0, LJ3/d;->g:LJ3/y;

    .line 29
    .line 30
    invoke-virtual {v0, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, LJ3/d;->n:[LK3/D;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, p2, v0}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-boolean v1, p0, LJ3/d;->r:Z

    .line 42
    .line 43
    if-eqz v1, :cond_4

    .line 44
    .line 45
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2, v0, v1}, LJ3/h;->q1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_4
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    if-ne v1, v2, :cond_6

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    .line 71
    iget-object v2, p0, LJ3/d;->m:LK3/c;

    .line 72
    .line 73
    invoke-virtual {v2, v1}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-eqz v2, :cond_5

    .line 78
    .line 79
    :try_start_0
    invoke-virtual {v2, p1, p2, v0}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    goto :goto_1

    .line 84
    :catch_0
    move-exception v2

    .line 85
    invoke-virtual {p0, v2, v0, v1, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    invoke-virtual {p0, p1, p2, v0, v1}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_6
    return-object v0
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 10
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->z3()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v0

    .line 12
    iget-boolean v1, p0, LJ3/d;->l:Z

    if-eqz v1, :cond_0

    .line 13
    invoke-direct {p0, p1, p2, v0}, LJ3/h;->s1(Lcom/fasterxml/jackson/core/l;LG3/g;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, LJ3/h;->I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    .line 15
    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 16
    :cond_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->c1()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    .line 17
    :pswitch_0
    invoke-virtual {p0, p2}, LL3/A;->g0(LG3/g;)LG3/j;

    move-result-object v0

    invoke-virtual {p2, v0, p1}, LG3/g;->i0(LG3/j;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 18
    :pswitch_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->A1()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 19
    :pswitch_2
    invoke-virtual {p0, p1, p2}, LJ3/d;->E0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 20
    :pswitch_3
    invoke-virtual {p0, p1, p2}, LJ3/d;->F0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 21
    :pswitch_4
    invoke-virtual {p0, p1, p2}, LJ3/d;->H0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 22
    :pswitch_5
    invoke-virtual {p0, p1, p2}, LJ3/d;->L0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 23
    :pswitch_6
    invoke-virtual {p0, p1, p2}, LJ3/d;->D0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 24
    :pswitch_7
    invoke-virtual {p0, p1, p2}, LJ3/h;->I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LJ3/h;->r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_7
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x2

    .line 2
    iget-object v2, p0, LJ3/h;->z:LG3/j;

    .line 3
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    move-result-object v3

    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    .line 5
    invoke-virtual {v3, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 6
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p3

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    aput-object p3, v1, p1

    .line 7
    const-string p1, "Deserialization of %s by passing existing Builder (%s) instance not supported"

    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v2, p1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p3

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    aput-object p3, v1, p1

    .line 9
    const-string p1, "Deserialization of %s by passing existing instance (of %s) not supported"

    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v2, p1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e1(LK3/c;)LJ3/d;
    .locals 1

    .line 1
    new-instance v0, LJ3/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/h;-><init>(LJ3/h;LK3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public f1(Ljava/util/Set;)LJ3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LJ3/d;"
        }
    .end annotation

    .line 1
    new-instance v0, LJ3/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/h;-><init>(LJ3/h;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public g1(LK3/s;)LJ3/d;
    .locals 1

    .line 1
    new-instance v0, LJ3/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/h;-><init>(LJ3/h;LK3/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final j1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/d;->n:[LK3/D;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2, p3}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    .line 23
    :cond_1
    new-instance v0, La4/B;

    .line 24
    .line 25
    invoke-direct {v0, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, La4/B;->W3()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/h;->p1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_2
    iget-object v0, p0, LJ3/d;->v:LK3/g;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, p3}, LJ3/h;->n1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_3
    iget-boolean v0, p0, LJ3/d;->r:Z

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/h;->q1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_4
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 65
    .line 66
    if-ne v0, v1, :cond_5

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :cond_5
    :goto_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 73
    .line 74
    if-ne v0, v1, :cond_7

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, LJ3/d;->m:LK3/c;

    .line 84
    .line 85
    invoke-virtual {v1, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-eqz v1, :cond_6

    .line 90
    .line 91
    :try_start_0
    invoke-virtual {v1, p1, p2, p3}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 95
    goto :goto_1

    .line 96
    :catch_0
    move-exception v1

    .line 97
    invoke-virtual {p0, v1, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_6
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    goto :goto_0

    .line 109
    :cond_7
    return-object p3
.end method

.method public k1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LJ3/h;->z:LG3/j;

    .line 2
    .line 3
    const-string v0, "Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p1, v1, v2

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p2, p1, v0}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public l1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 6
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
    new-instance v2, La4/B;

    .line 10
    .line 11
    invoke-direct {v2, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2}, La4/B;->W3()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    :goto_0
    sget-object v4, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    if-ne v3, v4, :cond_6

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v3}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-virtual {v4, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v1, v4, v5}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_5

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 49
    .line 50
    .line 51
    :try_start_0
    invoke-virtual {v0, p2, v1}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget-object v3, p0, LJ3/d;->e:LG3/j;

    .line 60
    .line 61
    invoke-virtual {v3}, LG3/j;->g()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    if-eq v1, v3, :cond_0

    .line 66
    .line 67
    invoke-virtual {p0, p1, p2, v0, v2}, LJ3/d;->U0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_0
    invoke-virtual {p0, p1, p2, v0, v2}, LJ3/h;->p1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    return-object p1

    .line 77
    :catch_0
    move-exception v4

    .line 78
    iget-object v5, p0, LJ3/d;->e:LG3/j;

    .line 79
    .line 80
    invoke-virtual {v5}, LG3/j;->g()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {p0, v4, v5, v3, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_1
    invoke-virtual {v1, v3}, LK3/y;->l(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_2

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iget-object v4, p0, LJ3/d;->m:LK3/c;

    .line 96
    .line 97
    invoke-virtual {v4, v3}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    invoke-virtual {v4, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v1, v4, v3}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    iget-object v4, p0, LJ3/d;->p:Ljava/util/Set;

    .line 112
    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_4

    .line 120
    .line 121
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {p0, p1, p2, v4, v3}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_4
    invoke-virtual {v2, v3}, La4/B;->m3(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 133
    .line 134
    .line 135
    iget-object v4, p0, LJ3/d;->o:LJ3/u;

    .line 136
    .line 137
    if-eqz v4, :cond_5

    .line 138
    .line 139
    invoke-virtual {v4, p1, p2}, LJ3/u;->b(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    invoke-virtual {v1, v4, v3, v5}, LK3/y;->c(LJ3/u;Ljava/lang/String;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_5
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_6
    invoke-virtual {v2}, La4/B;->i3()V

    .line 153
    .line 154
    .line 155
    :try_start_1
    invoke-virtual {v0, p2, v1}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 159
    iget-object v1, p0, LJ3/d;->u:LK3/C;

    .line 160
    .line 161
    invoke-virtual {v1, p1, p2, v0, v2}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    return-object p1

    .line 166
    :catch_1
    move-exception p1

    .line 167
    invoke-virtual {p0, p1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    return-object p1
.end method

.method public m1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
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
    invoke-virtual {p0, p1, p2}, LJ3/h;->k1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, LJ3/d;->g:LJ3/y;

    .line 11
    .line 12
    invoke-virtual {v0, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, p1, p2, v0}, LJ3/h;->n1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public n1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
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
    invoke-virtual {v4, p1, p2, p3}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    goto :goto_2

    .line 67
    :catch_0
    move-exception v3

    .line 68
    invoke-virtual {p0, v3, p3, v2, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    iget-object v3, p0, LJ3/d;->p:Ljava/util/Set;

    .line 73
    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0, p1, p2, p3, v2}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    invoke-virtual {v1, p1, p2, v2, p3}, LK3/g;->g(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_5

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    iget-object v3, p0, LJ3/d;->o:LJ3/u;

    .line 94
    .line 95
    if-eqz v3, :cond_6

    .line 96
    .line 97
    :try_start_1
    invoke-virtual {v3, p1, p2, p3, v2}, LJ3/u;->c(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :catch_1
    move-exception v3

    .line 102
    invoke-virtual {p0, v3, p3, v2, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_6
    invoke-virtual {p0, p1, p2, p3, v2}, LJ3/d;->i0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    goto :goto_1

    .line 114
    :cond_7
    invoke-virtual {v1, p1, p2, p3}, LK3/g;->f(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    return-object p1
.end method

.method public o0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 8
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
    :goto_1
    sget-object v6, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    if-ne v4, v6, :cond_b

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v4}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    if-eqz v6, :cond_4

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {v6, v2}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-nez v7, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 51
    .line 52
    .line 53
    goto/16 :goto_2

    .line 54
    .line 55
    :cond_1
    invoke-virtual {v6, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {v1, v6, v7}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_a

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 66
    .line 67
    .line 68
    :try_start_0
    invoke-virtual {v0, p2, v1}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iget-object v2, p0, LJ3/d;->e:LG3/j;

    .line 77
    .line 78
    invoke-virtual {v2}, LG3/j;->g()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eq v1, v2, :cond_2

    .line 83
    .line 84
    invoke-virtual {p0, p1, p2, v0, v5}, LJ3/d;->U0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_2
    if-eqz v5, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0, p2, v0, v5}, LJ3/d;->V0(LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :cond_3
    invoke-virtual {p0, p1, p2, v0}, LJ3/h;->j1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    return-object p1

    .line 100
    :catch_0
    move-exception v6

    .line 101
    iget-object v7, p0, LJ3/d;->e:LG3/j;

    .line 102
    .line 103
    invoke-virtual {v7}, LG3/j;->g()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-virtual {p0, v6, v7, v4, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_4
    invoke-virtual {v1, v4}, LK3/y;->l(Ljava/lang/String;)Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-eqz v6, :cond_5

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_5
    iget-object v6, p0, LJ3/d;->m:LK3/c;

    .line 119
    .line 120
    invoke-virtual {v6, v4}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    if-eqz v6, :cond_6

    .line 125
    .line 126
    invoke-virtual {v6, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v1, v6, v4}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_6
    iget-object v6, p0, LJ3/d;->p:Ljava/util/Set;

    .line 135
    .line 136
    if-eqz v6, :cond_7

    .line 137
    .line 138
    invoke-interface {v6, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_7

    .line 143
    .line 144
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-virtual {p0, p1, p2, v6, v4}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_7
    iget-object v6, p0, LJ3/d;->o:LJ3/u;

    .line 153
    .line 154
    if-eqz v6, :cond_8

    .line 155
    .line 156
    invoke-virtual {v6, p1, p2}, LJ3/u;->b(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-virtual {v1, v6, v4, v7}, LK3/y;->c(LJ3/u;Ljava/lang/String;Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_8
    if-nez v5, :cond_9

    .line 165
    .line 166
    new-instance v5, La4/B;

    .line 167
    .line 168
    invoke-direct {v5, p1, p2}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;)V

    .line 169
    .line 170
    .line 171
    :cond_9
    invoke-virtual {v5, v4}, La4/B;->m3(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v5, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 175
    .line 176
    .line 177
    :cond_a
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :cond_b
    :try_start_1
    invoke-virtual {v0, p2, v1}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 187
    goto :goto_3

    .line 188
    :catch_1
    move-exception p1

    .line 189
    invoke-virtual {p0, p1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    :goto_3
    if-eqz v5, :cond_d

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iget-object v1, p0, LJ3/d;->e:LG3/j;

    .line 200
    .line 201
    invoke-virtual {v1}, LG3/j;->g()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    if-eq v0, v1, :cond_c

    .line 206
    .line 207
    invoke-virtual {p0, v3, p2, p1, v5}, LJ3/d;->U0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    return-object p1

    .line 212
    :cond_c
    invoke-virtual {p0, p2, p1, v5}, LJ3/d;->V0(LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :cond_d
    return-object p1
.end method

.method public o1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, LJ3/h;->l1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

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
    iget-object v2, p0, LJ3/d;->n:[LK3/D;

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, p2, v1}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-boolean v2, p0, LJ3/d;->r:Z

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v2, 0x0

    .line 56
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    sget-object v4, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    if-ne v3, v4, :cond_8

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    .line 71
    iget-object v4, p0, LJ3/d;->m:LK3/c;

    .line 72
    .line 73
    invoke-virtual {v4, v3}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-eqz v4, :cond_5

    .line 78
    .line 79
    if-eqz v2, :cond_4

    .line 80
    .line 81
    invoke-virtual {v4, v2}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-nez v5, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    :try_start_0
    invoke-virtual {v4, p1, p2, v1}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 95
    goto :goto_1

    .line 96
    :catch_0
    move-exception v4

    .line 97
    invoke-virtual {p0, v4, v1, v3, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    iget-object v4, p0, LJ3/d;->p:Ljava/util/Set;

    .line 102
    .line 103
    if-eqz v4, :cond_6

    .line 104
    .line 105
    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_6

    .line 110
    .line 111
    invoke-virtual {p0, p1, p2, v1, v3}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_6
    invoke-virtual {v0, v3}, La4/B;->m3(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 119
    .line 120
    .line 121
    iget-object v4, p0, LJ3/d;->o:LJ3/u;

    .line 122
    .line 123
    if-eqz v4, :cond_7

    .line 124
    .line 125
    :try_start_1
    invoke-virtual {v4, p1, p2, v1, v3}, LJ3/u;->c(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :catch_1
    move-exception v4

    .line 130
    invoke-virtual {p0, v4, v1, v3, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 131
    .line 132
    .line 133
    :cond_7
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_8
    invoke-virtual {v0}, La4/B;->i3()V

    .line 138
    .line 139
    .line 140
    iget-object v2, p0, LJ3/d;->u:LK3/C;

    .line 141
    .line 142
    invoke-virtual {v2, p1, p2, v1, v0}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    return-object p1
.end method

.method public p1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;
    .locals 4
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
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_1
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    if-ne v1, v2, :cond_5

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, LJ3/d;->m:LK3/c;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v2, v0}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :try_start_0
    invoke-virtual {v2, p1, p2, p3}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    goto :goto_2

    .line 51
    :catch_0
    move-exception v2

    .line 52
    invoke-virtual {p0, v2, p3, v1, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    iget-object v2, p0, LJ3/d;->p:Ljava/util/Set;

    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0, p1, p2, p3, v1}, LJ3/d;->T0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-virtual {p4, v1}, La4/B;->m3(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p4, p1}, La4/B;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, LJ3/d;->o:LJ3/u;

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    invoke-virtual {v2, p1, p2, p3, v1}, LJ3/u;->c(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    invoke-virtual {p4}, La4/B;->i3()V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, LJ3/d;->u:LK3/C;

    .line 92
    .line 93
    invoke-virtual {v0, p1, p2, p3, p4}, LK3/C;->b(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;La4/B;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    return-object p1
.end method

.method public final q1(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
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
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    if-ne v0, v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LJ3/d;->m:LK3/c;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, LK3/c;->n(Ljava/lang/String;)LJ3/v;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, p4}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :try_start_0
    invoke-virtual {v1, p1, p2, p3}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception v1

    .line 40
    invoke-virtual {p0, v1, p3, v0, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {p0, p1, p2, p3, v0}, LJ3/d;->W0(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-object p3
.end method

.method public r1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/h;->y:LO3/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p2

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0}, LO3/i;->M()Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object p1

    .line 16
    :catch_0
    move-exception p2

    .line 17
    invoke-virtual {p0, p2, p1}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p1
.end method

.method public unwrappingDeserializer(La4/s;)LG3/k;
    .locals 1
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
    new-instance v0, LJ3/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/h;-><init>(LJ3/h;La4/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
