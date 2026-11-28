.class public final Lׅ/vt0;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "_"


# virtual methods
.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x5

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lׅ/vt0;->onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 6

    .line 1
    if-gtz p2, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/pl2;->J(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    const/4 p3, 0x1

    .line 7
    const-string v0, "CREATE INDEX IF NOT EXISTS "

    .line 8
    .line 9
    const-string v1, ""

    .line 10
    .line 11
    if-gt p2, p3, :cond_1

    .line 12
    .line 13
    :try_start_0
    const-string p3, "milk_presets_parent_id_fragment_index on "

    .line 14
    .line 15
    const-string v2, "milk_presets(parent_id, fragment)"

    .line 16
    .line 17
    filled-new-array {v0, p3, v2}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-static {p3}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p1, p3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p3

    .line 30
    const-string v2, "M02_Indexes"

    .line 31
    .line 32
    invoke-static {v2, v1, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    const/4 p3, 0x3

    .line 36
    if-ge p2, p3, :cond_2

    .line 37
    .line 38
    const-string p3, "milk_presets"

    .line 39
    .line 40
    :try_start_1
    const-string v2, "ALTER TABLE "

    .line 41
    .line 42
    const-string v3, " ADD COLUMN "

    .line 43
    .line 44
    const-string v4, "shuffle_order"

    .line 45
    .line 46
    const-string v5, " INTEGER DEFAULT 0"

    .line 47
    .line 48
    filled-new-array {v2, p3, v3, v4, v5}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {p1, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "_shuffle_order ON "

    .line 60
    .line 61
    const-string v3, "(shuffle_order)"

    .line 62
    .line 63
    filled-new-array {v0, p3, v2, p3, v3}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-static {p3}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    invoke-virtual {p1, p3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catch_1
    const-string p3, "M03_Beta3"

    .line 76
    .line 77
    invoke-static {p3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    :cond_2
    :goto_1
    const/4 p3, 0x4

    .line 81
    if-ge p2, p3, :cond_3

    .line 82
    .line 83
    :try_start_2
    const-string p2, "DELETE FROM "

    .line 84
    .line 85
    const-string p3, "milk_preset_containers"

    .line 86
    .line 87
    const-string v0, " WHERE uri=\'compiled:\'"

    .line 88
    .line 89
    filled-new-array {p2, p3, v0}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-static {p2}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :catch_2
    const-string p1, "M04"

    .line 102
    .line 103
    invoke-static {p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    :cond_3
    :goto_2
    return-void
.end method
