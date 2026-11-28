.class public final LRe/w4;
.super LRe/d;
.source "MusicApp"


# instance fields
.field public final g:Lcom/google/android/gms/internal/measurement/j1;

.field public final synthetic h:LRe/s4;


# direct methods
.method public constructor <init>(LRe/s4;Ljava/lang/String;ILcom/google/android/gms/internal/measurement/j1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/w4;->h:LRe/s4;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, LRe/d;-><init>(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    iput-object p4, p0, LRe/w4;->g:Lcom/google/android/gms/internal/measurement/j1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, LRe/w4;->g:Lcom/google/android/gms/internal/measurement/j1;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, LRe/w4;->g:Lcom/google/android/gms/internal/measurement/j1;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/j1;->G()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h(Ljava/lang/Long;Ljava/lang/Long;Lcom/google/android/gms/internal/measurement/J1;JLRe/C;Z)Z
    .locals 18

    move-object/from16 v0, p0

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/Z4;->a()Z

    iget-object v1, v0, LRe/d;->a:Ljava/lang/String;

    .line 2
    iget-object v2, v0, LRe/w4;->h:LRe/s4;

    iget-object v3, v2, LRe/u1;->a:LRe/R0;

    .line 3
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 4
    sget-object v4, LRe/I;->D0:LRe/S;

    .line 5
    invoke-virtual {v3, v1, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    move-result v3

    .line 6
    iget-object v4, v0, LRe/w4;->g:Lcom/google/android/gms/internal/measurement/j1;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->F()Z

    move-result v5

    if-eqz v5, :cond_0

    move-object/from16 v5, p6

    .line 7
    iget-wide v5, v5, LRe/C;->e:J

    goto :goto_0

    :cond_0
    move-wide/from16 v5, p4

    .line 8
    :goto_0
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v7

    const/4 v8, 0x2

    invoke-virtual {v7, v8}, LRe/m0;->q(I)Z

    move-result v7

    iget v9, v0, LRe/d;->b:I

    const/4 v11, 0x0

    iget-object v13, v2, LRe/u1;->a:LRe/R0;

    if-eqz v7, :cond_6

    .line 9
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v7

    .line 10
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    .line 11
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    move-result v15

    if-eqz v15, :cond_1

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v15

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    goto :goto_1

    :cond_1
    const/4 v15, 0x0

    .line 12
    :goto_1
    iget-object v10, v13, LRe/R0;->y:LRe/f0;

    .line 13
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->B()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v10, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 14
    iget-object v7, v7, LRe/m0;->H:LRe/o0;

    const-string v10, "Evaluating filter. audience, filter, event"

    invoke-virtual {v7, v10, v14, v15, v8}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v7

    .line 16
    invoke-virtual {v2}, LRe/T3;->h()LRe/j4;

    move-result-object v8

    .line 17
    const-string v10, "\nevent_filter {\n"

    .line 18
    invoke-static {v10}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    .line 19
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    move-result v14

    if-eqz v14, :cond_2

    .line 20
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v14

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    const-string v15, "filter_id"

    invoke-static {v11, v14, v15, v10}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 21
    :cond_2
    iget-object v14, v8, LRe/u1;->a:LRe/R0;

    iget-object v14, v14, LRe/R0;->y:LRe/f0;

    .line 22
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->B()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14, v15}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 23
    const-string v15, "event_name"

    invoke-static {v11, v14, v15, v10}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 24
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->D()Z

    move-result v14

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->E()Z

    move-result v15

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->F()Z

    move-result v12

    .line 25
    invoke-static {v14, v15, v12}, LRe/j4;->A(ZZZ)Ljava/lang/String;

    move-result-object v12

    .line 26
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_3

    .line 27
    const-string v14, "filter_type"

    invoke-static {v11, v12, v14, v10}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 28
    :cond_3
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->G()Z

    move-result v12

    if-eqz v12, :cond_4

    .line 29
    const-string v12, "event_count_filter"

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->A()Lcom/google/android/gms/internal/measurement/l1;

    move-result-object v14

    const/4 v15, 0x1

    invoke-static {v10, v15, v12, v14}, LRe/j4;->N(Ljava/lang/StringBuilder;ILjava/lang/String;Lcom/google/android/gms/internal/measurement/l1;)V

    .line 30
    :cond_4
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->t()I

    move-result v12

    if-lez v12, :cond_5

    .line 31
    const-string v12, "  filters {\n"

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->C()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_5

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/google/android/gms/internal/measurement/k1;

    const/4 v15, 0x2

    .line 33
    invoke-virtual {v8, v10, v15, v14}, LRe/j4;->L(Ljava/lang/StringBuilder;ILcom/google/android/gms/internal/measurement/k1;)V

    goto :goto_2

    :cond_5
    const/4 v15, 0x1

    .line 34
    invoke-static {v15, v10}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 35
    const-string v8, "}\n}\n"

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 37
    iget-object v7, v7, LRe/m0;->H:LRe/o0;

    const-string v10, "Filter definition"

    invoke-virtual {v7, v8, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    :cond_6
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v7

    const/16 v8, 0x100

    if-le v7, v8, :cond_8

    :cond_7
    move/from16 p5, v11

    goto/16 :goto_15

    .line 39
    :cond_8
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->D()Z

    move-result v1

    .line 40
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->E()Z

    move-result v7

    .line 41
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->F()Z

    move-result v8

    if-nez v1, :cond_a

    if-nez v7, :cond_a

    if-eqz v8, :cond_9

    goto :goto_3

    :cond_9
    move v15, v11

    goto :goto_4

    :cond_a
    :goto_3
    const/4 v15, 0x1

    :goto_4
    if-eqz p7, :cond_c

    if-nez v15, :cond_c

    .line 42
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v0

    .line 43
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 44
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    goto :goto_5

    :cond_b
    const/4 v10, 0x0

    .line 45
    :goto_5
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    const-string v2, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"

    invoke-virtual {v0, v2, v1, v10}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v15, 0x1

    return v15

    .line 46
    :cond_c
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    move-result-object v1

    .line 47
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->G()Z

    move-result v7

    if-eqz v7, :cond_e

    .line 48
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->A()Lcom/google/android/gms/internal/measurement/l1;

    move-result-object v7

    invoke-static {v5, v6, v7}, LRe/d;->b(JLcom/google/android/gms/internal/measurement/l1;)Ljava/lang/Boolean;

    move-result-object v5

    if-nez v5, :cond_d

    :goto_6
    move/from16 p5, v11

    :goto_7
    const/4 v10, 0x0

    goto/16 :goto_11

    .line 49
    :cond_d
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_e

    .line 50
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_8
    move/from16 p5, v11

    goto/16 :goto_11

    .line 51
    :cond_e
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 52
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->C()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_9
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/google/android/gms/internal/measurement/k1;

    .line 53
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->y()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_f

    .line 54
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 55
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 56
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 57
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v6, "null or empty param name in filter. event"

    invoke-virtual {v5, v1, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_6

    .line 58
    :cond_f
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->y()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_9

    .line 59
    :cond_10
    new-instance v6, LF/a;

    invoke-direct {v6}, LF/a;-><init>()V

    .line 60
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1;->J()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_11
    :goto_a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_17

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/google/android/gms/internal/measurement/L1;

    .line 61
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_11

    .line 62
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    move-result v9

    if-eqz v9, :cond_13

    .line 63
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    move-result v10

    if-eqz v10, :cond_12

    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    goto :goto_b

    :cond_12
    const/4 v8, 0x0

    :goto_b
    invoke-virtual {v6, v9, v8}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    .line 64
    :cond_13
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    move-result v9

    if-eqz v9, :cond_15

    .line 65
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    move-result v10

    if-eqz v10, :cond_14

    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v8

    goto :goto_c

    :cond_14
    const/4 v8, 0x0

    .line 66
    :goto_c
    invoke-virtual {v6, v9, v8}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    .line 67
    :cond_15
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    move-result v9

    if-eqz v9, :cond_16

    .line 68
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v9, v8}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    .line 69
    :cond_16
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 70
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 71
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 72
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 73
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 74
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v7, "Unknown value for param. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 75
    :cond_17
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->C()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_18
    :goto_d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_29

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/google/android/gms/internal/measurement/k1;

    .line 76
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->A()Z

    move-result v8

    if-eqz v8, :cond_19

    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->z()Z

    move-result v8

    if-eqz v8, :cond_19

    const/4 v8, 0x1

    goto :goto_e

    :cond_19
    move v8, v11

    .line 77
    :goto_e
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->y()Ljava/lang/String;

    move-result-object v9

    .line 78
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_1a

    .line 79
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 80
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 81
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 82
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v6, "Event has empty param name. event"

    invoke-virtual {v5, v1, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    goto/16 :goto_6

    .line 83
    :cond_1a
    invoke-virtual {v6, v9}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    .line 84
    instance-of v12, v10, Ljava/lang/Long;

    if-eqz v12, :cond_1d

    .line 85
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    move-result v12

    if-nez v12, :cond_1b

    .line 86
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 87
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 88
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 89
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 90
    invoke-virtual {v6, v9}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 91
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v7, "No number filter for long param. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 92
    :cond_1b
    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    move-result-object v7

    invoke-static {v9, v10, v7}, LRe/d;->b(JLcom/google/android/gms/internal/measurement/l1;)Ljava/lang/Boolean;

    move-result-object v7

    if-nez v7, :cond_1c

    goto/16 :goto_6

    .line 93
    :cond_1c
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-ne v7, v8, :cond_18

    .line 94
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto/16 :goto_8

    .line 95
    :cond_1d
    instance-of v12, v10, Ljava/lang/Double;

    if-eqz v12, :cond_20

    .line 96
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    move-result v12

    if-nez v12, :cond_1e

    .line 97
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 98
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 99
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 100
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 101
    invoke-virtual {v6, v9}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 102
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v7, "No number filter for double param. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 103
    :cond_1e
    check-cast v10, Ljava/lang/Double;

    invoke-virtual {v10}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    move-result-object v7

    .line 104
    :try_start_0
    new-instance v12, Ljava/math/BigDecimal;

    invoke-direct {v12, v9, v10}, Ljava/math/BigDecimal;-><init>(D)V

    invoke-static {v9, v10}, Ljava/lang/Math;->ulp(D)D

    move-result-wide v9

    invoke-static {v12, v7, v9, v10}, LRe/d;->e(Ljava/math/BigDecimal;Lcom/google/android/gms/internal/measurement/l1;D)Ljava/lang/Boolean;

    move-result-object v7
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_f

    :catch_0
    const/4 v7, 0x0

    :goto_f
    if-nez v7, :cond_1f

    goto/16 :goto_6

    .line 105
    :cond_1f
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-ne v7, v8, :cond_18

    .line 106
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto/16 :goto_8

    .line 107
    :cond_20
    instance-of v12, v10, Ljava/lang/String;

    if-eqz v12, :cond_27

    .line 108
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->D()Z

    move-result v12

    if-eqz v12, :cond_21

    .line 109
    check-cast v10, Ljava/lang/String;

    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->x()Lcom/google/android/gms/internal/measurement/n1;

    move-result-object v7

    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v9

    invoke-static {v10, v7, v9}, LRe/d;->d(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/n1;LRe/m0;)Ljava/lang/Boolean;

    move-result-object v7

    move/from16 p5, v11

    goto :goto_10

    .line 110
    :cond_21
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    move-result v12

    if-eqz v12, :cond_26

    .line 111
    check-cast v10, Ljava/lang/String;

    invoke-static {v10}, LRe/j4;->S(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_25

    .line 112
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    move-result-object v7

    .line 113
    invoke-static {v10}, LRe/j4;->S(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_22

    :catch_1
    move/from16 p5, v11

    :catch_2
    const/4 v7, 0x0

    goto :goto_10

    .line 114
    :cond_22
    :try_start_1
    new-instance v9, Ljava/math/BigDecimal;

    invoke-direct {v9, v10}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    move/from16 p5, v11

    const-wide/16 v11, 0x0

    :try_start_2
    invoke-static {v9, v7, v11, v12}, LRe/d;->e(Ljava/math/BigDecimal;Lcom/google/android/gms/internal/measurement/l1;D)Ljava/lang/Boolean;

    move-result-object v7
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    :goto_10
    if-nez v7, :cond_23

    goto/16 :goto_7

    .line 115
    :cond_23
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-ne v7, v8, :cond_24

    .line 116
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto/16 :goto_11

    :cond_24
    move/from16 v11, p5

    goto/16 :goto_d

    :cond_25
    move/from16 p5, v11

    .line 117
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 118
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 119
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 120
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 121
    invoke-virtual {v6, v9}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 122
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v7, "Invalid param value for number filter. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_26
    move/from16 p5, v11

    .line 123
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 124
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 125
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 126
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 127
    invoke-virtual {v6, v9}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 128
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v7, "No filter for String param. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_27
    move/from16 p5, v11

    if-nez v10, :cond_28

    .line 129
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 130
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 131
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 132
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 133
    invoke-virtual {v6, v9}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 134
    iget-object v5, v5, LRe/m0;->H:LRe/o0;

    const-string v7, "Missing param for filter. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_11

    .line 136
    :cond_28
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v5

    .line 137
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 138
    invoke-virtual {v6, v1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 139
    iget-object v6, v13, LRe/R0;->y:LRe/f0;

    .line 140
    invoke-virtual {v6, v9}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 141
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    const-string v7, "Unknown param type. event, param"

    invoke-virtual {v5, v7, v1, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_29
    move/from16 p5, v11

    .line 142
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 143
    :goto_11
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v1

    if-nez v10, :cond_2a

    const-string v2, "null"

    goto :goto_12

    :cond_2a
    move-object v2, v10

    :goto_12
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    const-string v5, "Event filter result"

    invoke-virtual {v1, v2, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez v10, :cond_2b

    return p5

    .line 144
    :cond_2b
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v1, v0, LRe/d;->c:Ljava/lang/Boolean;

    .line 145
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2d

    :cond_2c
    :goto_13
    const/4 v15, 0x1

    goto :goto_14

    .line 146
    :cond_2d
    iput-object v1, v0, LRe/d;->d:Ljava/lang/Boolean;

    if-eqz v15, :cond_2c

    .line 147
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1;->M()Z

    move-result v1

    if-eqz v1, :cond_2c

    .line 148
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 149
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->E()Z

    move-result v2

    if-eqz v2, :cond_2f

    if-eqz v3, :cond_2e

    .line 150
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->G()Z

    move-result v2

    if-eqz v2, :cond_2e

    move-object/from16 v1, p1

    .line 151
    :cond_2e
    iput-object v1, v0, LRe/d;->f:Ljava/lang/Long;

    goto :goto_13

    :cond_2f
    if-eqz v3, :cond_30

    .line 152
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->G()Z

    move-result v2

    if-eqz v2, :cond_30

    move-object/from16 v1, p2

    .line 153
    :cond_30
    iput-object v1, v0, LRe/d;->e:Ljava/lang/Long;

    goto :goto_13

    :goto_14
    return v15

    .line 154
    :goto_15
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    move-result-object v0

    .line 155
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v1

    .line 156
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    move-result v2

    if-eqz v2, :cond_31

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    goto :goto_16

    :cond_31
    const/4 v10, 0x0

    :goto_16
    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 157
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    const-string v3, "Invalid event filter ID. appId, id"

    invoke-virtual {v0, v3, v1, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    return p5
.end method
