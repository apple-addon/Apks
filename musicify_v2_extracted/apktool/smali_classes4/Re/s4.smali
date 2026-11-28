.class public final LRe/s4;
.super LRe/Y3;
.source "MusicApp"


# instance fields
.field public d:Ljava/lang/String;

.field public e:Ljava/util/HashSet;

.field public f:LF/a;

.field public g:Ljava/lang/Long;

.field public h:Ljava/lang/Long;


# virtual methods
.method public final o()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(Ljava/lang/Integer;)LRe/u4;
    .locals 2

    .line 1
    iget-object v0, p0, LRe/s4;->f:LF/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LRe/s4;->f:LF/a;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LRe/u4;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v0, LRe/u4;

    .line 19
    .line 20
    iget-object v1, p0, LRe/s4;->d:Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct {v0, p0, v1}, LRe/u4;-><init>(LRe/s4;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LRe/s4;->f:LF/a;

    .line 26
    .line 27
    invoke-virtual {p0, p1, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final q(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Z)Ljava/util/ArrayList;
    .locals 39

    move-object/from16 v1, p0

    .line 1
    const-string v8, "current_results"

    invoke-static/range {p1 .. p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    invoke-static/range {p2 .. p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 3
    invoke-static/range {p3 .. p3}, Lne/m;->h(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    .line 4
    iput-object v0, v1, LRe/s4;->d:Ljava/lang/String;

    .line 5
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, v1, LRe/s4;->e:Ljava/util/HashSet;

    .line 6
    new-instance v0, LF/a;

    invoke-direct {v0}, LF/a;-><init>()V

    iput-object v0, v1, LRe/s4;->f:LF/a;

    move-object/from16 v0, p4

    .line 7
    iput-object v0, v1, LRe/s4;->g:Ljava/lang/Long;

    move-object/from16 v0, p5

    .line 8
    iput-object v0, v1, LRe/s4;->h:Ljava/lang/Long;

    .line 9
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/measurement/J1;

    .line 10
    const-string v3, "_s"

    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v9

    goto :goto_0

    :cond_1
    move v2, v10

    .line 11
    :goto_0
    invoke-static {}, Lcom/google/android/gms/internal/measurement/Z4;->a()Z

    .line 12
    iget-object v11, v1, LRe/u1;->a:LRe/R0;

    iget-object v0, v11, LRe/R0;->g:LRe/j;

    .line 13
    iget-object v3, v1, LRe/s4;->d:Ljava/lang/String;

    sget-object v4, LRe/I;->D0:LRe/S;

    .line 14
    invoke-virtual {v0, v3, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    move-result v12

    .line 15
    invoke-static {}, Lcom/google/android/gms/internal/measurement/Z4;->a()Z

    .line 16
    iget-object v0, v11, LRe/R0;->g:LRe/j;

    .line 17
    iget-object v3, v1, LRe/s4;->d:Ljava/lang/String;

    sget-object v4, LRe/I;->C0:LRe/S;

    .line 18
    invoke-virtual {v0, v3, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    move-result v13

    .line 19
    const-string v14, "events"

    if-eqz v2, :cond_2

    .line 20
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v3

    iget-object v4, v1, LRe/s4;->d:Ljava/lang/String;

    .line 21
    invoke-virtual {v3}, LRe/Y3;->m()V

    .line 22
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 23
    invoke-static {v4}, Lne/m;->e(Ljava/lang/String;)V

    .line 24
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 25
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "current_session_count"

    invoke-virtual {v0, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 26
    :try_start_0
    invoke-virtual {v3}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v5

    .line 27
    const-string v6, "app_id = ?"

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v14, v0, v6, v7}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 28
    invoke-virtual {v3}, LRe/u1;->j()LRe/m0;

    move-result-object v3

    .line 29
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v4

    .line 30
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    const-string v5, "Error resetting session-scoped event counts. appId"

    invoke-virtual {v3, v5, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    :cond_2
    :goto_1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 32
    const-string v15, "audience_id"

    if-eqz v13, :cond_7

    if-eqz v12, :cond_7

    .line 33
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v4

    iget-object v5, v1, LRe/s4;->d:Ljava/lang/String;

    .line 34
    invoke-static {v5}, Lne/m;->e(Ljava/lang/String;)V

    .line 35
    new-instance v6, LF/a;

    invoke-direct {v6}, LF/a;-><init>()V

    .line 36
    invoke-virtual {v4}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v16

    .line 37
    :try_start_1
    const-string v17, "event_filters"

    const-string v7, "data"

    filled-new-array {v15, v7}, [Ljava/lang/String;

    move-result-object v18

    const-string v19, "app_id=?"

    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v20

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    .line 38
    invoke-virtual/range {v16 .. v23}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v7
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v16
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v16, :cond_3

    .line 40
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    goto/16 :goto_6

    .line 41
    :cond_3
    :goto_2
    :try_start_3
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v0
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 42
    :try_start_4
    invoke-static {}, Lcom/google/android/gms/internal/measurement/j1;->y()Lcom/google/android/gms/internal/measurement/j1$a;

    move-result-object v3

    invoke-static {v3, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/j1$a;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/j1;
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 43
    :try_start_5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/j1;->G()Z

    move-result v3

    if-eqz v3, :cond_5

    .line 44
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v3

    .line 45
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v6, v9}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    if-nez v9, :cond_4

    .line 46
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 47
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v3, v9}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v3, v7

    goto :goto_7

    :catch_1
    move-exception v0

    goto :goto_5

    .line 48
    :cond_4
    :goto_3
    invoke-interface {v9, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :catch_2
    move-exception v0

    .line 49
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    move-result-object v3

    .line 50
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 51
    const-string v9, "Failed to merge filter. appId"

    .line 52
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v10

    invoke-virtual {v3, v9, v10, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    :cond_5
    :goto_4
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-nez v0, :cond_6

    .line 54
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    move-object v0, v6

    goto :goto_6

    :cond_6
    const/4 v9, 0x1

    const/4 v10, 0x0

    goto :goto_2

    :catchall_1
    move-exception v0

    const/4 v3, 0x0

    goto :goto_7

    :catch_3
    move-exception v0

    const/4 v7, 0x0

    .line 55
    :goto_5
    :try_start_6
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    move-result-object v3

    .line 56
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 57
    const-string v4, "Database error querying filters. appId"

    .line 58
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v5

    invoke-virtual {v3, v4, v5, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    if-eqz v7, :cond_7

    .line 60
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    :cond_7
    :goto_6
    move-object v9, v0

    goto :goto_8

    :goto_7
    if-eqz v3, :cond_8

    .line 61
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 62
    :cond_8
    throw v0

    .line 63
    :goto_8
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v3

    iget-object v4, v1, LRe/s4;->d:Ljava/lang/String;

    .line 64
    invoke-virtual {v3}, LRe/Y3;->m()V

    .line 65
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 66
    invoke-static {v4}, Lne/m;->e(Ljava/lang/String;)V

    .line 67
    invoke-virtual {v3}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v16

    .line 68
    :try_start_7
    const-string v17, "audience_filter_values"

    filled-new-array {v15, v8}, [Ljava/lang/String;

    move-result-object v18

    const-string v19, "app_id=?"

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v20

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    .line 69
    invoke-virtual/range {v16 .. v23}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v5
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_8
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 70
    :try_start_8
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-nez v0, :cond_9

    .line 71
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 72
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    move-object v10, v0

    move/from16 v16, v2

    goto/16 :goto_d

    :catchall_2
    move-exception v0

    move-object v3, v5

    goto/16 :goto_3d

    :catch_4
    move-exception v0

    move/from16 v16, v2

    :goto_9
    move-object/from16 v17, v3

    goto :goto_c

    .line 73
    :cond_9
    :try_start_9
    new-instance v6, LF/a;

    invoke-direct {v6}, LF/a;-><init>()V

    :goto_a
    const/4 v7, 0x0

    .line 74
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    const/4 v7, 0x1

    .line 75
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v0
    :try_end_9
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 76
    :try_start_a
    invoke-static {}, Lcom/google/android/gms/internal/measurement/Q1;->F()Lcom/google/android/gms/internal/measurement/Q1$a;

    move-result-object v7

    invoke-static {v7, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/Q1$a;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/Q1;
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 77
    :try_start_b
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move/from16 v16, v2

    move-object/from16 v17, v3

    goto :goto_b

    :catch_5
    move-exception v0

    .line 78
    invoke-virtual {v3}, LRe/u1;->j()LRe/m0;

    move-result-object v7

    .line 79
    iget-object v7, v7, LRe/m0;->f:LRe/o0;
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    move/from16 v16, v2

    .line 80
    :try_start_c
    const-string v2, "Failed to merge filter results. appId, audienceId, error"
    :try_end_c
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_c .. :try_end_c} :catch_7
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    move-object/from16 v17, v3

    .line 81
    :try_start_d
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v3

    .line 82
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    .line 83
    invoke-virtual {v7, v2, v3, v10, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    :goto_b
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0
    :try_end_d
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_d .. :try_end_d} :catch_6
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    if-nez v0, :cond_a

    .line 85
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    move-object v10, v6

    goto :goto_d

    :cond_a
    move/from16 v2, v16

    move-object/from16 v3, v17

    goto :goto_a

    :catch_6
    move-exception v0

    goto :goto_c

    :catch_7
    move-exception v0

    goto :goto_9

    :catchall_3
    move-exception v0

    const/4 v3, 0x0

    goto/16 :goto_3d

    :catch_8
    move-exception v0

    move/from16 v16, v2

    move-object/from16 v17, v3

    const/4 v5, 0x0

    .line 86
    :goto_c
    :try_start_e
    invoke-virtual/range {v17 .. v17}, LRe/u1;->j()LRe/m0;

    move-result-object v2

    .line 87
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 88
    const-string v3, "Database error querying filter results. appId"

    .line 89
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v4

    invoke-virtual {v2, v3, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    if-eqz v5, :cond_b

    .line 91
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    :cond_b
    move-object v10, v0

    .line 92
    :goto_d
    invoke-interface {v10}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_28

    .line 93
    new-instance v2, Ljava/util/HashSet;

    invoke-interface {v10}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    if-eqz v16, :cond_18

    .line 94
    iget-object v3, v1, LRe/s4;->d:Ljava/lang/String;

    .line 95
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v4

    iget-object v5, v1, LRe/s4;->d:Ljava/lang/String;

    .line 96
    invoke-virtual {v4}, LRe/Y3;->m()V

    .line 97
    invoke-virtual {v4}, LRe/u1;->g()V

    .line 98
    invoke-static {v5}, Lne/m;->e(Ljava/lang/String;)V

    .line 99
    new-instance v0, LF/a;

    invoke-direct {v0}, LF/a;-><init>()V

    .line 100
    invoke-virtual {v4}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v6

    .line 101
    :try_start_f
    const-string v7, "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;"
    :try_end_f
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_f .. :try_end_f} :catch_b
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    move-object/from16 v16, v2

    :try_start_10
    filled-new-array {v5, v5}, [Ljava/lang/String;

    move-result-object v2

    .line 102
    invoke-virtual {v6, v7, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_10
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_10 .. :try_end_10} :catch_a
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 103
    :try_start_11
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v6

    if-nez v6, :cond_c

    .line 104
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_11
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_11 .. :try_end_11} :catch_9
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 105
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    goto :goto_10

    :catchall_4
    move-exception v0

    move-object v3, v2

    goto/16 :goto_16

    :catch_9
    move-exception v0

    goto :goto_f

    :cond_c
    const/4 v7, 0x0

    .line 106
    :try_start_12
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v6

    .line 107
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v0, v7}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    if-nez v7, :cond_d

    .line 108
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 109
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v6, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    const/4 v6, 0x1

    .line 110
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v17

    .line 111
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v6
    :try_end_12
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_12 .. :try_end_12} :catch_9
    .catchall {:try_start_12 .. :try_end_12} :catchall_4

    if-nez v6, :cond_c

    .line 113
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    goto :goto_10

    :catchall_5
    move-exception v0

    const/4 v3, 0x0

    goto/16 :goto_16

    :catch_a
    move-exception v0

    :goto_e
    const/4 v2, 0x0

    goto :goto_f

    :catch_b
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_e

    .line 114
    :goto_f
    :try_start_13
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    move-result-object v4

    .line 115
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 116
    const-string v6, "Database error querying scoped filters. appId"

    .line 117
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v5

    invoke-virtual {v4, v6, v5, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    if-eqz v2, :cond_e

    .line 119
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 120
    :cond_e
    :goto_10
    invoke-static {v3}, Lne/m;->e(Ljava/lang/String;)V

    .line 121
    new-instance v2, LF/a;

    invoke-direct {v2}, LF/a;-><init>()V

    .line 122
    invoke-interface {v10}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_16

    .line 123
    invoke-interface {v10}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_16

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    invoke-interface {v10, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/measurement/Q1;

    .line 125
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_f

    .line 126
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_10

    :cond_f
    move-object/from16 v18, v0

    move-object/from16 v19, v3

    move/from16 v21, v12

    goto/16 :goto_15

    .line 127
    :cond_10
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    move-result-object v7

    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/Q1;->J()Ljava/util/List;

    move-result-object v17

    move-object/from16 v18, v0

    move-object/from16 v0, v17

    check-cast v0, Lcom/google/android/gms/internal/measurement/z3;

    invoke-virtual {v7, v0, v6}, LRe/j4;->D(Lcom/google/android/gms/internal/measurement/z3;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 128
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_15

    .line 129
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    move-result-object v7

    .line 130
    check-cast v7, Lcom/google/android/gms/internal/measurement/Q1$a;

    .line 131
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    move-object/from16 v17, v0

    .line 132
    iget-object v0, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v0, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/Q1;->x(Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 133
    move-object/from16 v0, v17

    check-cast v0, Ljava/util/List;

    .line 134
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    move-object/from16 v17, v0

    .line 135
    iget-object v0, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v0, Lcom/google/android/gms/internal/measurement/Q1;

    move-object/from16 v19, v3

    move-object/from16 v3, v17

    check-cast v3, Ljava/util/List;

    invoke-static {v0, v3}, Lcom/google/android/gms/internal/measurement/Q1;->y(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V

    .line 136
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    move-result-object v0

    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/Q1;->L()Ljava/util/List;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/measurement/z3;

    invoke-virtual {v0, v3, v6}, LRe/j4;->D(Lcom/google/android/gms/internal/measurement/z3;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 137
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 138
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/Q1;->D(Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 139
    check-cast v0, Ljava/util/List;

    .line 140
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 141
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    check-cast v0, Ljava/util/List;

    invoke-static {v3, v0}, Lcom/google/android/gms/internal/measurement/Q1;->E(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V

    .line 142
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 143
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/Q1;->I()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v20, v3

    move-object/from16 v3, v17

    check-cast v3, Lcom/google/android/gms/internal/measurement/I1;

    .line 144
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/I1;->t()I

    move-result v17

    move/from16 v21, v12

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v6, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_11

    .line 145
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_11
    move-object/from16 v3, v20

    move/from16 v12, v21

    goto :goto_12

    :cond_12
    move/from16 v21, v12

    .line 146
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 147
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/Q1;->u(Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 148
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 149
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v3, v0}, Lcom/google/android/gms/internal/measurement/Q1;->v(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/ArrayList;)V

    .line 150
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 151
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/Q1;->K()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_13
    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/measurement/R1;

    .line 152
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/R1;->x()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v6, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_13

    .line 153
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 154
    :cond_14
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 155
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v3}, Lcom/google/android/gms/internal/measurement/Q1;->A(Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 156
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 157
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v3, v0}, Lcom/google/android/gms/internal/measurement/Q1;->B(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V

    .line 158
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-virtual {v2, v4, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_14
    move-object/from16 v0, v18

    move-object/from16 v3, v19

    move/from16 v12, v21

    goto/16 :goto_11

    :cond_15
    move-object/from16 v0, v18

    goto/16 :goto_11

    .line 159
    :goto_15
    invoke-virtual {v2, v4, v5}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_14

    :cond_16
    move/from16 v21, v12

    move-object v12, v2

    goto :goto_17

    :goto_16
    if-eqz v3, :cond_17

    .line 160
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 161
    :cond_17
    throw v0

    :cond_18
    move-object/from16 v16, v2

    move/from16 v21, v12

    move-object v12, v10

    .line 162
    :goto_17
    invoke-virtual/range {v16 .. v16}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_18
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_28

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    invoke-interface {v12, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/measurement/Q1;

    .line 164
    new-instance v4, Ljava/util/BitSet;

    invoke-direct {v4}, Ljava/util/BitSet;-><init>()V

    .line 165
    new-instance v5, Ljava/util/BitSet;

    invoke-direct {v5}, Ljava/util/BitSet;-><init>()V

    .line 166
    new-instance v6, LF/a;

    invoke-direct {v6}, LF/a;-><init>()V

    if-eqz v2, :cond_1c

    .line 167
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/Q1;->t()I

    move-result v3

    if-nez v3, :cond_19

    goto :goto_1c

    .line 168
    :cond_19
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/Q1;->I()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_19
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/google/android/gms/internal/measurement/I1;

    .line 169
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->A()Z

    move-result v17

    if-eqz v17, :cond_1b

    .line 170
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->t()I

    move-result v17

    move-object/from16 v18, v2

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 171
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->z()Z

    move-result v17

    if-eqz v17, :cond_1a

    .line 172
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->w()J

    move-result-wide v19

    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    goto :goto_1a

    :cond_1a
    const/4 v7, 0x0

    .line 173
    :goto_1a
    invoke-virtual {v6, v2, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1b

    :cond_1b
    move-object/from16 v18, v2

    :goto_1b
    move-object/from16 v2, v18

    goto :goto_19

    :cond_1c
    :goto_1c
    move-object/from16 v18, v2

    .line 174
    new-instance v7, LF/a;

    invoke-direct {v7}, LF/a;-><init>()V

    if-eqz v18, :cond_1f

    .line 175
    invoke-virtual/range {v18 .. v18}, Lcom/google/android/gms/internal/measurement/Q1;->z()I

    move-result v2

    if-nez v2, :cond_1d

    goto :goto_1f

    .line 176
    :cond_1d
    invoke-virtual/range {v18 .. v18}, Lcom/google/android/gms/internal/measurement/Q1;->K()Lcom/google/android/gms/internal/measurement/C3;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/measurement/R1;

    .line 177
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/R1;->B()Z

    move-result v17

    if-eqz v17, :cond_1e

    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/R1;->t()I

    move-result v17

    if-lez v17, :cond_1e

    .line 178
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/R1;->x()I

    move-result v17

    move-object/from16 v19, v2

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 179
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/R1;->t()I

    move-result v17

    move-object/from16 v22, v12

    const/16 v20, 0x1

    add-int/lit8 v12, v17, -0x1

    invoke-virtual {v3, v12}, Lcom/google/android/gms/internal/measurement/R1;->u(I)J

    move-result-wide v23

    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    .line 180
    invoke-virtual {v7, v2, v3}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1e

    :cond_1e
    move-object/from16 v19, v2

    move-object/from16 v22, v12

    :goto_1e
    move-object/from16 v2, v19

    move-object/from16 v12, v22

    goto :goto_1d

    :cond_1f
    :goto_1f
    move-object/from16 v22, v12

    if-eqz v18, :cond_22

    const/4 v2, 0x0

    .line 181
    :goto_20
    invoke-virtual/range {v18 .. v18}, Lcom/google/android/gms/internal/measurement/Q1;->C()I

    move-result v3

    shl-int/lit8 v3, v3, 0x6

    if-ge v2, v3, :cond_22

    .line 182
    invoke-virtual/range {v18 .. v18}, Lcom/google/android/gms/internal/measurement/Q1;->L()Ljava/util/List;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/measurement/z3;

    invoke-static {v3, v2}, LRe/j4;->Q(Lcom/google/android/gms/internal/measurement/z3;I)Z

    move-result v3

    if-eqz v3, :cond_20

    .line 183
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v3

    .line 184
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    iget-object v3, v3, LRe/m0;->H:LRe/o0;

    move/from16 v17, v13

    const-string v13, "Filter already evaluated. audience ID, filter ID"

    invoke-virtual {v3, v13, v0, v12}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 185
    invoke-virtual {v5, v2}, Ljava/util/BitSet;->set(I)V

    .line 186
    invoke-virtual/range {v18 .. v18}, Lcom/google/android/gms/internal/measurement/Q1;->J()Ljava/util/List;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/measurement/z3;

    invoke-static {v3, v2}, LRe/j4;->Q(Lcom/google/android/gms/internal/measurement/z3;I)Z

    move-result v3

    if-eqz v3, :cond_21

    .line 187
    invoke-virtual {v4, v2}, Ljava/util/BitSet;->set(I)V

    goto :goto_21

    :cond_20
    move/from16 v17, v13

    .line 188
    :cond_21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v3}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_21
    add-int/lit8 v2, v2, 0x1

    move/from16 v13, v17

    goto :goto_20

    :cond_22
    move/from16 v17, v13

    .line 189
    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/google/android/gms/internal/measurement/Q1;

    if-eqz v17, :cond_27

    if-eqz v21, :cond_27

    .line 190
    invoke-interface {v9, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_27

    .line 191
    iget-object v12, v1, LRe/s4;->h:Ljava/lang/Long;

    if-eqz v12, :cond_27

    iget-object v12, v1, LRe/s4;->g:Ljava/lang/Long;

    if-nez v12, :cond_23

    goto :goto_23

    .line 192
    :cond_23
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_22
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_27

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/google/android/gms/internal/measurement/j1;

    .line 193
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v13

    move-object/from16 v18, v0

    .line 194
    iget-object v0, v1, LRe/s4;->h:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v19

    const-wide/16 v23, 0x3e8

    div-long v19, v19, v23

    .line 195
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/j1;->E()Z

    move-result v0

    if-eqz v0, :cond_24

    .line 196
    iget-object v0, v1, LRe/s4;->g:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v19

    div-long v19, v19, v23

    .line 197
    :cond_24
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v6, v0}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_25

    .line 198
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-virtual {v6, v0, v12}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    :cond_25
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    .line 200
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-virtual {v7, v0, v12}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_26
    move-object/from16 v0, v18

    goto :goto_22

    :cond_27
    :goto_23
    move-object/from16 v18, v0

    .line 201
    new-instance v0, LRe/u4;

    iget-object v2, v1, LRe/s4;->d:Ljava/lang/String;

    move-object/from16 v13, v18

    const/4 v12, 0x0

    invoke-direct/range {v0 .. v7}, LRe/u4;-><init>(LRe/s4;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/BitSet;Ljava/util/BitSet;LF/a;LF/a;)V

    .line 202
    iget-object v2, v1, LRe/s4;->f:LF/a;

    invoke-virtual {v2, v13, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move/from16 v13, v17

    move-object/from16 v12, v22

    goto/16 :goto_18

    :cond_28
    const/4 v12, 0x0

    .line 203
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const-string v2, "Skipping failed audience ID"

    if-nez v0, :cond_32

    .line 204
    new-instance v0, LRe/b;

    invoke-direct {v0, v1}, LRe/b;-><init>(LRe/s4;)V

    .line 205
    new-instance v3, LF/a;

    invoke-direct {v3}, LF/a;-><init>()V

    .line 206
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_29
    :goto_24
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_32

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/measurement/J1;

    .line 207
    iget-object v6, v1, LRe/s4;->d:Ljava/lang/String;

    .line 208
    invoke-virtual {v0, v5, v6}, LRe/b;->a(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/J1;

    move-result-object v19

    if-eqz v19, :cond_29

    .line 209
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v6

    iget-object v7, v1, LRe/s4;->d:Ljava/lang/String;

    invoke-virtual/range {v19 .. v19}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    move-result-object v9

    .line 210
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    move-result-object v10

    .line 211
    invoke-virtual {v6, v14, v7, v10}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    move-result-object v10

    if-nez v10, :cond_2a

    .line 212
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    move-result-object v10

    .line 213
    invoke-static {v7}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v13

    .line 214
    iget-object v6, v6, LRe/u1;->a:LRe/R0;

    iget-object v6, v6, LRe/R0;->y:LRe/f0;

    .line 215
    invoke-virtual {v6, v9}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 216
    iget-object v9, v10, LRe/m0;->j:LRe/o0;

    const-string v10, "Event aggregate wasn\'t created during raw event logging. appId, event"

    invoke-virtual {v9, v10, v13, v6}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    new-instance v20, LRe/C;

    .line 218
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    move-result-object v22

    .line 219
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    move-result-wide v29

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v23, 0x1

    const-wide/16 v25, 0x1

    const-wide/16 v27, 0x1

    const-wide/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v20 .. v36}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    move-object/from16 v38, v0

    move-object/from16 p2, v4

    move-object/from16 v0, v20

    goto :goto_25

    .line 220
    :cond_2a
    new-instance v21, LRe/C;

    iget-wide v5, v10, LRe/C;->c:J

    const-wide/16 v16, 0x1

    add-long v24, v5, v16

    iget-wide v5, v10, LRe/C;->d:J

    add-long v26, v5, v16

    iget-wide v5, v10, LRe/C;->e:J

    add-long v28, v5, v16

    iget-object v5, v10, LRe/C;->h:Ljava/lang/Long;

    iget-object v6, v10, LRe/C;->i:Ljava/lang/Long;

    iget-object v7, v10, LRe/C;->a:Ljava/lang/String;

    iget-object v9, v10, LRe/C;->b:Ljava/lang/String;

    iget-wide v12, v10, LRe/C;->f:J

    move-object/from16 p2, v4

    move-object/from16 v34, v5

    iget-wide v4, v10, LRe/C;->g:J

    move-object/from16 v38, v0

    iget-object v0, v10, LRe/C;->j:Ljava/lang/Long;

    iget-object v10, v10, LRe/C;->k:Ljava/lang/Boolean;

    move-object/from16 v36, v0

    move-wide/from16 v32, v4

    move-object/from16 v35, v6

    move-object/from16 v22, v7

    move-object/from16 v23, v9

    move-object/from16 v37, v10

    move-wide/from16 v30, v12

    invoke-direct/range {v21 .. v37}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    move-object/from16 v0, v21

    .line 221
    :goto_25
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v4

    .line 222
    invoke-virtual {v4, v14, v0}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    if-nez p6, :cond_31

    .line 223
    invoke-virtual/range {v19 .. v19}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    move-result-object v4

    .line 224
    invoke-virtual {v3, v4}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    if-nez v5, :cond_2b

    .line 225
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v5

    iget-object v6, v1, LRe/s4;->d:Ljava/lang/String;

    invoke-virtual {v5, v6, v4}, LRe/o;->k0(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v5

    .line 226
    invoke-virtual {v3, v4, v5}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    :cond_2b
    invoke-interface {v5}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_26
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_31

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v7

    .line 228
    iget-object v9, v1, LRe/s4;->e:Ljava/util/HashSet;

    invoke-virtual {v9, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2c

    .line 229
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v7

    iget-object v7, v7, LRe/m0;->H:LRe/o0;

    invoke-virtual {v7, v6, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_26

    .line 230
    :cond_2c
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    .line 231
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    const/4 v10, 0x1

    :goto_27
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_2f

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/google/android/gms/internal/measurement/j1;

    .line 232
    new-instance v12, LRe/w4;

    iget-object v13, v1, LRe/s4;->d:Ljava/lang/String;

    invoke-direct {v12, v1, v13, v7, v10}, LRe/w4;-><init>(LRe/s4;Ljava/lang/String;ILcom/google/android/gms/internal/measurement/j1;)V

    .line 233
    iget-object v13, v1, LRe/s4;->g:Ljava/lang/Long;

    move-object/from16 v24, v3

    iget-object v3, v1, LRe/s4;->h:Ljava/lang/Long;

    .line 234
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    move-result v10

    move-object/from16 v18, v3

    .line 235
    iget-object v3, v1, LRe/s4;->f:LF/a;

    invoke-virtual {v3, v6}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRe/u4;

    if-nez v3, :cond_2d

    const/16 v23, 0x0

    :goto_28
    move-object/from16 v25, v4

    goto :goto_29

    .line 236
    :cond_2d
    iget-object v3, v3, LRe/u4;->d:Ljava/util/BitSet;

    invoke-virtual {v3, v10}, Ljava/util/BitSet;->get(I)Z

    move-result v3

    move/from16 v23, v3

    goto :goto_28

    .line 237
    :goto_29
    iget-wide v3, v0, LRe/C;->c:J

    move-object/from16 v22, v0

    move-wide/from16 v20, v3

    move-object/from16 v16, v12

    move-object/from16 v17, v13

    invoke-virtual/range {v16 .. v23}, LRe/w4;->h(Ljava/lang/Long;Ljava/lang/Long;Lcom/google/android/gms/internal/measurement/J1;JLRe/C;Z)Z

    move-result v10

    move-object/from16 v0, v16

    if-eqz v10, :cond_2e

    .line 238
    invoke-virtual {v1, v6}, LRe/s4;->p(Ljava/lang/Integer;)LRe/u4;

    move-result-object v3

    .line 239
    invoke-virtual {v3, v0}, LRe/u4;->a(LRe/d;)V

    move-object/from16 v0, v22

    move-object/from16 v3, v24

    move-object/from16 v4, v25

    goto :goto_27

    .line 240
    :cond_2e
    iget-object v0, v1, LRe/s4;->e:Ljava/util/HashSet;

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_2a

    :cond_2f
    move-object/from16 v22, v0

    move-object/from16 v24, v3

    move-object/from16 v25, v4

    :goto_2a
    if-nez v10, :cond_30

    .line 241
    iget-object v0, v1, LRe/s4;->e:Ljava/util/HashSet;

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_30
    move-object/from16 v0, v22

    move-object/from16 v3, v24

    move-object/from16 v4, v25

    goto/16 :goto_26

    :cond_31
    move-object/from16 v4, p2

    move-object/from16 v0, v38

    const/4 v12, 0x0

    goto/16 :goto_24

    :cond_32
    if-eqz p6, :cond_33

    .line 242
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0

    .line 243
    :cond_33
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_42

    .line 244
    new-instance v0, LF/a;

    invoke-direct {v0}, LF/a;-><init>()V

    .line 245
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_34
    :goto_2b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_42

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/measurement/T1;

    .line 246
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    move-result-object v5

    .line 247
    invoke-virtual {v0, v5}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    if-nez v6, :cond_35

    .line 248
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v6

    iget-object v7, v1, LRe/s4;->d:Ljava/lang/String;

    invoke-virtual {v6, v7, v5}, LRe/o;->m0(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v6

    .line 249
    invoke-virtual {v0, v5, v6}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    :cond_35
    invoke-interface {v6}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_34

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v9

    .line 251
    iget-object v10, v1, LRe/s4;->e:Ljava/util/HashSet;

    invoke-virtual {v10, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_36

    .line 252
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v4

    iget-object v4, v4, LRe/m0;->H:LRe/o0;

    invoke-virtual {v4, v7, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2b

    .line 253
    :cond_36
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    .line 254
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    const/4 v12, 0x1

    :goto_2d
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_40

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/google/android/gms/internal/measurement/m1;

    .line 255
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v13

    const/4 v14, 0x2

    invoke-virtual {v13, v14}, LRe/m0;->q(I)Z

    move-result v13

    if-eqz v13, :cond_3a

    .line 256
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v13

    .line 257
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    move-result v14

    if-eqz v14, :cond_37

    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    move-result v14

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    :goto_2e
    move-object/from16 p2, v0

    goto :goto_2f

    :cond_37
    const/4 v14, 0x0

    goto :goto_2e

    .line 258
    :goto_2f
    iget-object v0, v11, LRe/R0;->y:LRe/f0;

    move-object/from16 v16, v2

    .line 259
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->y()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 260
    iget-object v2, v13, LRe/m0;->H:LRe/o0;

    const-string v13, "Evaluating filter. audience, filter, property"

    invoke-virtual {v2, v13, v7, v14, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 261
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v0

    .line 262
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    move-result-object v2

    .line 263
    const-string v13, "\nproperty_filter {\n"

    .line 264
    invoke-static {v13}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    .line 265
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    move-result v14

    if-eqz v14, :cond_38

    .line 266
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    move-result v14

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    move-object/from16 p3, v3

    const-string v3, "filter_id"

    move-object/from16 p6, v5

    const/4 v5, 0x0

    invoke-static {v5, v14, v3, v13}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    goto :goto_30

    :cond_38
    move-object/from16 p3, v3

    move-object/from16 p6, v5

    const/4 v5, 0x0

    .line 267
    :goto_30
    iget-object v3, v2, LRe/u1;->a:LRe/R0;

    iget-object v3, v3, LRe/R0;->y:LRe/f0;

    .line 268
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->y()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v3, v14}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 269
    const-string v14, "property_name"

    invoke-static {v5, v3, v14, v13}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 270
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->z()Z

    move-result v3

    .line 271
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->A()Z

    move-result v14

    .line 272
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->B()Z

    move-result v5

    .line 273
    invoke-static {v3, v14, v5}, LRe/j4;->A(ZZZ)Ljava/lang/String;

    move-result-object v3

    .line 274
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_39

    .line 275
    const-string v5, "filter_type"

    const/4 v14, 0x0

    invoke-static {v14, v3, v5, v13}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    goto :goto_31

    :cond_39
    const/4 v14, 0x0

    .line 276
    :goto_31
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->v()Lcom/google/android/gms/internal/measurement/k1;

    move-result-object v3

    const/4 v5, 0x1

    invoke-virtual {v2, v13, v5, v3}, LRe/j4;->L(Ljava/lang/StringBuilder;ILcom/google/android/gms/internal/measurement/k1;)V

    .line 277
    const-string v2, "}\n"

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 279
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    const-string v3, "Filter definition"

    invoke-virtual {v0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_32

    :cond_3a
    move-object/from16 p2, v0

    move-object/from16 v16, v2

    move-object/from16 p3, v3

    move-object/from16 p6, v5

    const/4 v5, 0x1

    const/4 v14, 0x0

    .line 280
    :goto_32
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    move-result v0

    if-eqz v0, :cond_3e

    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    move-result v0

    const/16 v2, 0x100

    if-le v0, v2, :cond_3b

    goto :goto_34

    .line 281
    :cond_3b
    new-instance v0, LRe/c;

    iget-object v2, v1, LRe/s4;->d:Ljava/lang/String;

    invoke-direct {v0, v1, v2, v9, v12}, LRe/c;-><init>(LRe/s4;Ljava/lang/String;ILcom/google/android/gms/internal/measurement/m1;)V

    .line 282
    iget-object v2, v1, LRe/s4;->g:Ljava/lang/Long;

    iget-object v3, v1, LRe/s4;->h:Ljava/lang/Long;

    .line 283
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    move-result v12

    .line 284
    iget-object v13, v1, LRe/s4;->f:LF/a;

    invoke-virtual {v13, v7}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LRe/u4;

    if-nez v13, :cond_3c

    move v12, v14

    goto :goto_33

    .line 285
    :cond_3c
    iget-object v13, v13, LRe/u4;->d:Ljava/util/BitSet;

    invoke-virtual {v13, v12}, Ljava/util/BitSet;->get(I)Z

    move-result v12

    .line 286
    :goto_33
    invoke-virtual {v0, v2, v3, v4, v12}, LRe/c;->h(Ljava/lang/Long;Ljava/lang/Long;Lcom/google/android/gms/internal/measurement/T1;Z)Z

    move-result v12

    if-eqz v12, :cond_3d

    .line 287
    invoke-virtual {v1, v7}, LRe/s4;->p(Ljava/lang/Integer;)LRe/u4;

    move-result-object v2

    .line 288
    invoke-virtual {v2, v0}, LRe/u4;->a(LRe/d;)V

    move-object/from16 v0, p2

    move-object/from16 v3, p3

    move-object/from16 v5, p6

    move-object/from16 v2, v16

    goto/16 :goto_2d

    .line 289
    :cond_3d
    iget-object v0, v1, LRe/s4;->e:Ljava/util/HashSet;

    invoke-virtual {v0, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_36

    .line 290
    :cond_3e
    :goto_34
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    move-result-object v0

    .line 291
    iget-object v2, v1, LRe/s4;->d:Ljava/lang/String;

    .line 292
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v2

    .line 293
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    move-result v3

    if-eqz v3, :cond_3f

    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_35

    :cond_3f
    const/4 v3, 0x0

    :goto_35
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    .line 294
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    const-string v9, "Invalid property filter ID. appId, id"

    invoke-virtual {v0, v9, v2, v3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    move v12, v14

    goto :goto_36

    :cond_40
    move-object/from16 p2, v0

    move-object/from16 v16, v2

    move-object/from16 p3, v3

    move-object/from16 p6, v5

    const/4 v5, 0x1

    const/4 v14, 0x0

    :goto_36
    if-nez v12, :cond_41

    .line 295
    iget-object v0, v1, LRe/s4;->e:Ljava/util/HashSet;

    invoke-virtual {v0, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_41
    move-object/from16 v0, p2

    move-object/from16 v3, p3

    move-object/from16 v5, p6

    move-object/from16 v2, v16

    goto/16 :goto_2c

    .line 296
    :cond_42
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 297
    iget-object v0, v1, LRe/s4;->f:LF/a;

    invoke-virtual {v0}, LF/a;->keySet()Ljava/util/Set;

    move-result-object v0

    .line 298
    iget-object v3, v1, LRe/s4;->e:Ljava/util/HashSet;

    check-cast v0, LF/a$c;

    invoke-virtual {v0, v3}, LF/a$c;->removeAll(Ljava/util/Collection;)Z

    .line 299
    invoke-virtual {v0}, LF/a$c;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_43
    :goto_37
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 300
    iget-object v5, v1, LRe/s4;->f:LF/a;

    invoke-virtual {v5, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRe/u4;

    .line 301
    invoke-static {v5}, Lne/m;->h(Ljava/lang/Object;)V

    .line 302
    invoke-static {}, Lcom/google/android/gms/internal/measurement/H1;->x()Lcom/google/android/gms/internal/measurement/H1$a;

    move-result-object v6

    .line 303
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 304
    iget-object v7, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v7, Lcom/google/android/gms/internal/measurement/H1;

    invoke-static {v7, v4}, Lcom/google/android/gms/internal/measurement/H1;->u(Lcom/google/android/gms/internal/measurement/H1;I)V

    .line 305
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 306
    iget-object v4, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v4, Lcom/google/android/gms/internal/measurement/H1;

    iget-boolean v7, v5, LRe/u4;->b:Z

    invoke-static {v4, v7}, Lcom/google/android/gms/internal/measurement/H1;->w(Lcom/google/android/gms/internal/measurement/H1;Z)V

    .line 307
    iget-object v4, v5, LRe/u4;->c:Lcom/google/android/gms/internal/measurement/Q1;

    if-eqz v4, :cond_44

    .line 308
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 309
    iget-object v7, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v7, Lcom/google/android/gms/internal/measurement/H1;

    invoke-static {v7, v4}, Lcom/google/android/gms/internal/measurement/H1;->y(Lcom/google/android/gms/internal/measurement/H1;Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 310
    :cond_44
    invoke-static {}, Lcom/google/android/gms/internal/measurement/Q1;->F()Lcom/google/android/gms/internal/measurement/Q1$a;

    move-result-object v4

    iget-object v7, v5, LRe/u4;->d:Ljava/util/BitSet;

    .line 311
    invoke-static {v7}, LRe/j4;->B(Ljava/util/BitSet;)Ljava/util/ArrayList;

    move-result-object v7

    .line 312
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 313
    iget-object v9, v4, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v9, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v9, v7}, Lcom/google/android/gms/internal/measurement/Q1;->y(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V

    .line 314
    iget-object v7, v5, LRe/u4;->e:Ljava/util/BitSet;

    .line 315
    invoke-static {v7}, LRe/j4;->B(Ljava/util/BitSet;)Ljava/util/ArrayList;

    move-result-object v7

    .line 316
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 317
    iget-object v9, v4, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v9, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v9, v7}, Lcom/google/android/gms/internal/measurement/Q1;->E(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V

    .line 318
    iget-object v7, v5, LRe/u4;->f:LF/a;

    if-nez v7, :cond_45

    const/4 v9, 0x0

    goto :goto_39

    .line 319
    :cond_45
    new-instance v9, Ljava/util/ArrayList;

    .line 320
    iget v10, v7, LF/b0;->c:I

    .line 321
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 322
    invoke-virtual {v7}, LF/a;->keySet()Ljava/util/Set;

    move-result-object v10

    check-cast v10, LF/a$c;

    invoke-virtual {v10}, LF/a$c;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_46
    :goto_38
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_47

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v12

    .line 323
    invoke-virtual {v7, v11}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Long;

    if-eqz v11, :cond_46

    .line 324
    invoke-static {}, Lcom/google/android/gms/internal/measurement/I1;->x()Lcom/google/android/gms/internal/measurement/I1$a;

    move-result-object v13

    .line 325
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 326
    iget-object v14, v13, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v14, Lcom/google/android/gms/internal/measurement/I1;

    invoke-static {v14, v12}, Lcom/google/android/gms/internal/measurement/I1;->u(Lcom/google/android/gms/internal/measurement/I1;I)V

    .line 327
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    move-result-wide v11

    .line 328
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 329
    iget-object v14, v13, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v14, Lcom/google/android/gms/internal/measurement/I1;

    invoke-static {v14, v11, v12}, Lcom/google/android/gms/internal/measurement/I1;->v(Lcom/google/android/gms/internal/measurement/I1;J)V

    .line 330
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v11

    check-cast v11, Lcom/google/android/gms/internal/measurement/I1;

    .line 331
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_38

    :cond_47
    :goto_39
    if-eqz v9, :cond_48

    .line 332
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 333
    iget-object v7, v4, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v7, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v7, v9}, Lcom/google/android/gms/internal/measurement/Q1;->v(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/ArrayList;)V

    .line 334
    :cond_48
    iget-object v5, v5, LRe/u4;->g:LF/a;

    if-nez v5, :cond_49

    .line 335
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    goto :goto_3b

    .line 336
    :cond_49
    new-instance v7, Ljava/util/ArrayList;

    .line 337
    iget v9, v5, LF/b0;->c:I

    .line 338
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 339
    invoke-virtual {v5}, LF/a;->keySet()Ljava/util/Set;

    move-result-object v9

    check-cast v9, LF/a$c;

    invoke-virtual {v9}, LF/a$c;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_3a
    move-object v10, v9

    check-cast v10, LF/e;

    invoke-virtual {v10}, LF/e;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_4b

    invoke-virtual {v10}, LF/e;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    .line 340
    invoke-static {}, Lcom/google/android/gms/internal/measurement/R1;->y()Lcom/google/android/gms/internal/measurement/R1$a;

    move-result-object v11

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v12

    .line 341
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 342
    iget-object v13, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v13, Lcom/google/android/gms/internal/measurement/R1;

    invoke-static {v13, v12}, Lcom/google/android/gms/internal/measurement/R1;->v(Lcom/google/android/gms/internal/measurement/R1;I)V

    .line 343
    invoke-virtual {v5, v10}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    if-eqz v10, :cond_4a

    .line 344
    invoke-static {v10}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 345
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 346
    iget-object v12, v11, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v12, Lcom/google/android/gms/internal/measurement/R1;

    check-cast v10, Ljava/util/List;

    invoke-static {v12, v10}, Lcom/google/android/gms/internal/measurement/R1;->w(Lcom/google/android/gms/internal/measurement/R1;Ljava/util/List;)V

    .line 347
    :cond_4a
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v10

    check-cast v10, Lcom/google/android/gms/internal/measurement/R1;

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3a

    :cond_4b
    move-object v5, v7

    .line 348
    :goto_3b
    check-cast v5, Ljava/util/List;

    .line 349
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 350
    iget-object v7, v4, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v7, Lcom/google/android/gms/internal/measurement/Q1;

    check-cast v5, Ljava/util/List;

    invoke-static {v7, v5}, Lcom/google/android/gms/internal/measurement/Q1;->B(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V

    .line 351
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 352
    iget-object v5, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    check-cast v5, Lcom/google/android/gms/internal/measurement/H1;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/measurement/Q1;

    invoke-static {v5, v4}, Lcom/google/android/gms/internal/measurement/H1;->v(Lcom/google/android/gms/internal/measurement/H1;Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 353
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    move-result-object v4

    check-cast v4, Lcom/google/android/gms/internal/measurement/H1;

    .line 354
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 355
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    move-result-object v5

    iget-object v6, v1, LRe/s4;->d:Ljava/lang/String;

    .line 356
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/H1;->A()Lcom/google/android/gms/internal/measurement/Q1;

    move-result-object v4

    .line 357
    invoke-virtual {v5}, LRe/Y3;->m()V

    .line 358
    invoke-virtual {v5}, LRe/u1;->g()V

    .line 359
    invoke-static {v6}, Lne/m;->e(Ljava/lang/String;)V

    .line 360
    invoke-static {v4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 361
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    move-result-object v4

    .line 362
    new-instance v7, Landroid/content/ContentValues;

    invoke-direct {v7}, Landroid/content/ContentValues;-><init>()V

    .line 363
    const-string v9, "app_id"

    invoke-virtual {v7, v9, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 364
    invoke-virtual {v7, v15, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 365
    invoke-virtual {v7, v8, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 366
    :try_start_14
    invoke-virtual {v5}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    .line 367
    const-string v4, "audience_filter_values"
    :try_end_14
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_14 .. :try_end_14} :catch_d

    const/4 v9, 0x5

    const/4 v12, 0x0

    .line 368
    :try_start_15
    invoke-virtual {v0, v4, v12, v7, v9}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    move-result-wide v9

    const-wide/16 v13, -0x1

    cmp-long v0, v9, v13

    if-nez v0, :cond_43

    .line 369
    invoke-virtual {v5}, LRe/u1;->j()LRe/m0;

    move-result-object v0

    .line 370
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 371
    const-string v4, "Failed to insert filter results (got -1). appId"

    .line 372
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v7

    invoke-virtual {v0, v7, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_15
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_15 .. :try_end_15} :catch_c

    goto/16 :goto_37

    :catch_c
    move-exception v0

    goto :goto_3c

    :catch_d
    move-exception v0

    const/4 v12, 0x0

    .line 373
    :goto_3c
    invoke-virtual {v5}, LRe/u1;->j()LRe/m0;

    move-result-object v4

    .line 374
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object v5

    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    const-string v6, "Error storing filter results. appId"

    invoke-virtual {v4, v6, v5, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_37

    :cond_4c
    return-object v2

    :goto_3d
    if-eqz v3, :cond_4d

    .line 375
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 376
    :cond_4d
    throw v0
.end method
