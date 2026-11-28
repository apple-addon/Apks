.class public final Lׅ/zt0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Landroid/database/sqlite/SQLiteStatement;

.field public B:Landroid/database/sqlite/SQLiteStatement;

.field public H:I

.field public K:I

.field public final P:Lcom/maxmpz/milk/scanner/MilkScanService;

.field public X:Landroid/database/sqlite/SQLiteStatement;

.field public x:Landroid/database/sqlite/SQLiteStatement;

.field public final y:Lׅ/cb0;

.field public А:Landroid/database/sqlite/SQLiteStatement;

.field public В:Landroid/database/sqlite/SQLiteStatement;

.field public К:J

.field public Н:I

.field public final Р:[Ljava/lang/String;

.field public Х:Landroid/database/sqlite/SQLiteStatement;

.field public final у:Landroid/database/sqlite/SQLiteDatabase;

.field public х:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(Lcom/maxmpz/milk/scanner/MilkScanService;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/zt0;->Р:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "SELECT _id FROM milk_preset_containers WHERE uri=? LIMIT 1"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lׅ/zt0;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 16
    .line 17
    const-string v0, "INSERT INTO milk_preset_containers (uri, type) VALUES (?, ?)"

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 24
    .line 25
    const-string v0, "UPDATE milk_preset_containers SET name=?, uri_extra=?, updated_at=? WHERE _id=?"

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 32
    .line 33
    const-string v0, "SELECT _id FROM milk_presets WHERE parent_id=? AND fragment=? LIMIT 1"

    .line 34
    .line 35
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 40
    .line 41
    const-string v0, "INSERT INTO milk_presets (parent_id, fragment, author, name, updated_at) VALUES (?, ?, ?, ?, ?)"

    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 48
    .line 49
    const-string v0, "UPDATE milk_presets SET updated_at=? WHERE _id=?"

    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 56
    .line 57
    const-string v0, "SELECT changes()"

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lׅ/zt0;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 64
    .line 65
    const-string v0, "SELECT total_changes()"

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 72
    .line 73
    iput-object p2, p0, Lׅ/zt0;->у:Landroid/database/sqlite/SQLiteDatabase;

    .line 74
    .line 75
    new-instance p2, Lׅ/cb0;

    .line 76
    .line 77
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p2, p0, Lׅ/zt0;->y:Lׅ/cb0;

    .line 81
    .line 82
    iput-object p1, p0, Lׅ/zt0;->P:Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zt0;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lׅ/zt0;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 28
    .line 29
    :cond_2
    iget-object v0, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 37
    .line 38
    :cond_3
    iget-object v0, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 46
    .line 47
    :cond_4
    iget-object v0, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 48
    .line 49
    if-eqz v0, :cond_5

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 55
    .line 56
    :cond_5
    iget-object v0, p0, Lׅ/zt0;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 57
    .line 58
    if-eqz v0, :cond_6

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lׅ/zt0;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 64
    .line 65
    :cond_6
    iget-object v0, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 73
    .line 74
    :cond_7
    return-void
.end method

.method public final B(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashSet;Z)V
    .locals 6

    .line 1
    const-string v0, "milk_preset_containers"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/zt0;->у:Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    iget-object p4, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 8
    .line 9
    invoke-virtual {p4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 10
    .line 11
    .line 12
    const-string p4, ""

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v0, p4, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    iget-object p4, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 19
    .line 20
    invoke-virtual {p4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    const-wide/16 v4, 0x3e8

    .line 28
    .line 29
    div-long/2addr v2, v4

    .line 30
    iput-wide v2, p0, Lׅ/zt0;->К:J

    .line 31
    .line 32
    invoke-virtual {p0}, Lׅ/zt0;->х()V

    .line 33
    .line 34
    .line 35
    const-string p4, "builtin:"

    .line 36
    .line 37
    invoke-virtual {p3, p4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    const/4 v2, 0x0

    .line 42
    if-nez p4, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Lׅ/zt0;->y(Z)V

    .line 45
    .line 46
    .line 47
    :cond_1
    const-string p4, "compiled:"

    .line 48
    .line 49
    invoke-virtual {p3, p4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p4

    .line 53
    if-nez p4, :cond_2

    .line 54
    .line 55
    const/4 p4, 0x1

    .line 56
    invoke-virtual {p0, p4}, Lׅ/zt0;->y(Z)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object p4, p0, Lׅ/zt0;->P:Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 60
    .line 61
    invoke-virtual {p4}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p4

    .line 71
    const/16 v4, 0x8

    .line 72
    .line 73
    invoke-virtual {p0, v3, p4, v4, p3}, Lׅ/zt0;->Х(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;)V

    .line 74
    .line 75
    .line 76
    const-string p4, "dir:"

    .line 77
    .line 78
    invoke-virtual {p3, p4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    if-nez p4, :cond_3

    .line 83
    .line 84
    if-eqz p1, :cond_3

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 87
    .line 88
    .line 89
    move-result p4

    .line 90
    if-lez p4, :cond_3

    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lׅ/zt0;->x(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    const/4 p4, 0x0

    .line 100
    :goto_0
    if-ge p4, p1, :cond_4

    .line 101
    .line 102
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    add-int/lit8 p4, p4, 0x1

    .line 107
    .line 108
    check-cast v3, Lׅ/yt0;

    .line 109
    .line 110
    iget-object v4, v3, Lׅ/yt0;->А:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v3, v3, Lׅ/yt0;->B:Ljava/lang/String;

    .line 113
    .line 114
    const/16 v5, 0xa

    .line 115
    .line 116
    invoke-virtual {p0, v4, v3, v5, p3}, Lׅ/zt0;->Х(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_5

    .line 125
    .line 126
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 130
    .line 131
    .line 132
    :cond_5
    iput v2, p0, Lׅ/zt0;->K:I

    .line 133
    .line 134
    iget-wide p1, p0, Lׅ/zt0;->К:J

    .line 135
    .line 136
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    filled-new-array {p1}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    iget-object p2, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 145
    .line 146
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 147
    .line 148
    .line 149
    const-string p2, "updated_at < ? OR updated_at IS NULL"

    .line 150
    .line 151
    invoke-virtual {v1, v0, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    iget-object p3, p0, Lׅ/zt0;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 155
    .line 156
    invoke-virtual {p3}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 157
    .line 158
    .line 159
    const-string p3, "milk_presets"

    .line 160
    .line 161
    invoke-virtual {v1, p3, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final K(Ljava/lang/String;J)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-virtual {v0, v2, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    iget-object v0, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    iget-object v0, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 27
    .line 28
    iget-wide v5, p0, Lׅ/zt0;->К:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 34
    .line 35
    invoke-virtual {v0, v2, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lׅ/zt0;->Х:Landroid/database/sqlite/SQLiteStatement;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 46
    .line 47
    .line 48
    iget v0, p0, Lׅ/zt0;->Н:I

    .line 49
    .line 50
    add-int/2addr v0, v1

    .line 51
    iput v0, p0, Lׅ/zt0;->Н:I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    iget-object v0, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 55
    .line 56
    invoke-virtual {v0, v1, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 57
    .line 58
    .line 59
    iget-object p2, p0, Lׅ/zt0;->Р:[Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {p1, p2}, Lׅ/ul0;->Н(Ljava/lang/String;[Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const/4 p3, 0x0

    .line 65
    aget-object p3, p2, p3

    .line 66
    .line 67
    aget-object p2, p2, v1

    .line 68
    .line 69
    iget-object v0, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 70
    .line 71
    invoke-virtual {v0, v2, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 75
    .line 76
    const/4 v0, 0x3

    .line 77
    invoke-virtual {p1, v0, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 81
    .line 82
    const/4 p2, 0x4

    .line 83
    invoke-virtual {p1, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 87
    .line 88
    const/4 p2, 0x5

    .line 89
    iget-wide v2, p0, Lׅ/zt0;->К:J

    .line 90
    .line 91
    invoke-virtual {p1, p2, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lׅ/zt0;->х:Landroid/database/sqlite/SQLiteStatement;

    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 102
    .line 103
    .line 104
    iget p1, p0, Lׅ/zt0;->H:I

    .line 105
    .line 106
    add-int/2addr p1, v1

    .line 107
    iput p1, p0, Lׅ/zt0;->H:I

    .line 108
    .line 109
    :goto_0
    iget-object p1, p0, Lׅ/zt0;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Lׅ/zt0;->х()V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x3e8

    .line 6
    .line 7
    div-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lׅ/zt0;->К:J

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/zt0;->х()V

    .line 11
    .line 12
    .line 13
    const-string v0, "builtin:"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    const-string v2, "MilkPresetScanner"

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lׅ/zt0;->y(Z)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_0
    const-string v0, "compiled:"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-virtual {p0, v0}, Lׅ/zt0;->y(Z)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_1
    const-string v0, "dir:"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget-object v3, p0, Lׅ/zt0;->P:Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 50
    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    invoke-static {v3}, Lׅ/ul0;->Р(Landroid/content/Context;)Ljava/io/File;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-lez v3, :cond_3

    .line 68
    .line 69
    new-instance v3, Ljava/io/File;

    .line 70
    .line 71
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_2

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_2

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Lׅ/zt0;->x(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :cond_2
    const-string v3, "scanContainer unreadable dir="

    .line 92
    .line 93
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :cond_3
    const-string v3, "scanContainer bad dir="

    .line 103
    .line 104
    invoke-static {v3, v0, v2}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    const-string v0, "apk://"

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_8

    .line 115
    .line 116
    const/4 v0, 0x6

    .line 117
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {v0}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_9

    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-lez v4, :cond_9

    .line 132
    .line 133
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    const/4 v5, 0x0

    .line 142
    if-eqz v4, :cond_5

    .line 143
    .line 144
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 149
    .line 150
    const/16 v4, 0x8

    .line 151
    .line 152
    invoke-virtual {p0, v3, v0, v4, v5}, Lׅ/zt0;->Х(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;)V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    new-instance v4, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    const/16 v4, 0x80

    .line 166
    .line 167
    :try_start_0
    invoke-virtual {v3, v0, v4}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    if-eqz v4, :cond_6

    .line 172
    .line 173
    invoke-static {v3, v4}, Lׅ/tt0;->C(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Lׅ/yt0;

    .line 174
    .line 175
    .line 176
    move-result-object v3
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 177
    goto :goto_0

    .line 178
    :catch_0
    nop

    .line 179
    :cond_6
    move-object v3, v5

    .line 180
    :goto_0
    if-eqz v3, :cond_7

    .line 181
    .line 182
    iget-object v0, v3, Lׅ/yt0;->А:Ljava/lang/String;

    .line 183
    .line 184
    iget-object v3, v3, Lׅ/yt0;->B:Ljava/lang/String;

    .line 185
    .line 186
    const/16 v4, 0xa

    .line 187
    .line 188
    invoke-virtual {p0, v0, v3, v4, v5}, Lׅ/zt0;->Х(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;)V

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_7
    const-string v3, "scanContainer invalid presets pak="

    .line 193
    .line 194
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_8
    const-string v0, "scanContainer bad container="

    .line 203
    .line 204
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-static {v2, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    :cond_9
    :goto_1
    iget-object v0, p0, Lׅ/zt0;->у:Landroid/database/sqlite/SQLiteDatabase;

    .line 212
    .line 213
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-eqz v3, :cond_a

    .line 218
    .line 219
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 223
    .line 224
    .line 225
    :cond_a
    iput v1, p0, Lׅ/zt0;->K:I

    .line 226
    .line 227
    iget-wide v0, p0, Lׅ/zt0;->К:J

    .line 228
    .line 229
    invoke-virtual {p0, p1, v0, v1}, Lׅ/zt0;->В(Ljava/lang/String;J)I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    new-instance v0, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    const-string v1, "deleted presets="

    .line 236
    .line 237
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 248
    .line 249
    .line 250
    new-instance p1, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    const-string v0, "added presets="

    .line 253
    .line 254
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    iget v0, p0, Lׅ/zt0;->H:I

    .line 258
    .line 259
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 267
    .line 268
    .line 269
    new-instance p1, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    const-string v0, "updated presets="

    .line 272
    .line 273
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    iget v0, p0, Lׅ/zt0;->Н:I

    .line 277
    .line 278
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 286
    .line 287
    .line 288
    return-void
.end method

.method public final x(Ljava/lang/String;)V
    .locals 11

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-gt v0, v1, :cond_1

    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_1
    new-instance v0, Landroid/net/Uri$Builder;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "dir"

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 30
    .line 31
    .line 32
    const-string v2, ""

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v3, p0, Lׅ/zt0;->y:Lׅ/cb0;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_get_dir_names_iterator(Ljava/lang/String;Z)Lcom/maxmpz/milk/NativePresetNamesIterator;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    :try_start_0
    invoke-virtual {v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const/4 v4, 0x0

    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    const/16 v3, 0x14

    .line 67
    .line 68
    invoke-virtual {p0, v3, v0}, Lׅ/zt0;->А(ILjava/lang/String;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v5

    .line 72
    const/4 v0, 0x0

    .line 73
    :goto_0
    invoke-virtual {v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->B()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {p0, v3, v5, v6}, Lׅ/zt0;->K(Ljava/lang/String;J)V

    .line 84
    .line 85
    .line 86
    add-int/lit8 v0, v0, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    move-object p1, v0

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    if-lez v0, :cond_3

    .line 93
    .line 94
    const-string v0, "<default dir>"

    .line 95
    .line 96
    invoke-virtual {p0, v5, v6, v0, v2}, Lׅ/zt0;->К(JLjava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    invoke-virtual {v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->В()[Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    array-length v3, v0

    .line 106
    :goto_1
    if-ge v4, v3, :cond_4

    .line 107
    .line 108
    aget-object v9, v0, v4

    .line 109
    .line 110
    new-instance v5, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    new-instance v5, Landroid/net/Uri$Builder;

    .line 126
    .line 127
    invoke-direct {v5}, Landroid/net/Uri$Builder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v6, "zip"

    .line 131
    .line 132
    invoke-virtual {v5, v6}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5, v2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5, v8}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    const/4 v10, 0x0

    .line 150
    const/16 v6, 0xf

    .line 151
    .line 152
    move-object v5, p0

    .line 153
    invoke-virtual/range {v5 .. v10}, Lׅ/zt0;->у(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    .line 155
    .line 156
    add-int/lit8 v4, v4, 0x1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :goto_2
    :try_start_1
    invoke-virtual {v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :catchall_1
    move-exception v0

    .line 164
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 165
    .line 166
    .line 167
    :goto_3
    throw p1

    .line 168
    :cond_4
    if-eqz v1, :cond_5

    .line 169
    .line 170
    invoke-virtual {v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V

    .line 171
    .line 172
    .line 173
    :cond_5
    :goto_4
    return-void
.end method

.method public final y(Z)V
    .locals 7

    .line 1
    xor-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/zt0;->y:Lׅ/cb0;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_get_compiled_names_iterator(Z)Lcom/maxmpz/milk/NativePresetNamesIterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {v0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_5

    .line 19
    .line 20
    new-instance v1, Landroid/net/Uri$Builder;

    .line 21
    .line 22
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 23
    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const-string v2, "compiled"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_4

    .line 32
    :cond_0
    const-string v2, "builtin"

    .line 33
    .line 34
    :goto_0
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    const/4 v2, 0x5

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/4 v2, 0x1

    .line 50
    :goto_1
    invoke-virtual {p0, v2, v1}, Lׅ/zt0;->А(ILjava/lang/String;)J

    .line 51
    .line 52
    .line 53
    move-result-wide v1

    .line 54
    const/4 v3, 0x0

    .line 55
    :goto_2
    invoke-virtual {v0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    const-string v5, ""

    .line 60
    .line 61
    if-eqz v4, :cond_3

    .line 62
    .line 63
    :try_start_1
    invoke-virtual {v0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->B()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_2

    .line 72
    .line 73
    const-string v4, "MilkPresetScanner"

    .line 74
    .line 75
    new-instance v6, Ljava/lang/Exception;

    .line 76
    .line 77
    invoke-direct {v6}, Ljava/lang/Exception;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {v4, v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_2
    invoke-virtual {p0, v4, v1, v2}, Lׅ/zt0;->K(Ljava/lang/String;J)V

    .line 85
    .line 86
    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    if-lez v3, :cond_5

    .line 91
    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    const-string p1, "<compiled>"

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    const-string p1, "<builtin>"

    .line 98
    .line 99
    :goto_3
    invoke-virtual {p0, v1, v2, p1, v5}, Lׅ/zt0;->К(JLjava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    .line 101
    .line 102
    goto :goto_6

    .line 103
    :goto_4
    :try_start_2
    invoke-virtual {v0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 104
    .line 105
    .line 106
    goto :goto_5

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    :goto_5
    throw p1

    .line 112
    :cond_5
    :goto_6
    if-eqz v0, :cond_6

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V

    .line 115
    .line 116
    .line 117
    :cond_6
    return-void
.end method

.method public final А(ILjava/lang/String;)J
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/zt0;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Lׅ/zt0;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 10
    .line 11
    .line 12
    move-result-wide p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    iget-object v0, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 15
    .line 16
    invoke-virtual {v0, v1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    int-to-long v1, p1

    .line 23
    invoke-virtual {p2, v0, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    iget-object v0, p0, Lׅ/zt0;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/zt0;->х()V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-object v0, p0, Lׅ/zt0;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 43
    .line 44
    .line 45
    return-wide p1
.end method

.method public final В(Ljava/lang/String;J)I
    .locals 6

    .line 1
    const-string v0, "builtin:"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "compiled:"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const-string v0, "dir:"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const-string p1, "20,15"

    .line 30
    .line 31
    move-object v5, v2

    .line 32
    move-object v2, p1

    .line 33
    move-object p1, v5

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const-string v0, "apk://"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_8

    .line 42
    .line 43
    :goto_0
    if-nez p1, :cond_4

    .line 44
    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    return v1

    .line 49
    :cond_4
    :goto_1
    new-instance v0, Ljava/util/ArrayList;

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    const-wide/16 v3, 0x0

    .line 56
    .line 57
    cmp-long v1, p2, v3

    .line 58
    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    iget-wide p2, p0, Lׅ/zt0;->К:J

    .line 62
    .line 63
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_5
    const-string p2, ")"

    .line 71
    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    const-string p1, "uri=?"

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_6
    const-string p1, "type IN("

    .line 81
    .line 82
    invoke-static {p1, v2, p2}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    :goto_2
    if-lez v1, :cond_7

    .line 87
    .line 88
    const-string p3, "(updated_at < ? OR updated_at IS NULL) AND parent_id IN (SELECT _id FROM milk_preset_containers WHERE "

    .line 89
    .line 90
    invoke-static {p3, p1, p2}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_3

    .line 95
    :cond_7
    const-string p3, "parent_id IN (SELECT _id FROM milk_preset_containers WHERE "

    .line 96
    .line 97
    invoke-static {p3, p1, p2}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    :goto_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    new-array p2, p2, [Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    check-cast p2, [Ljava/lang/String;

    .line 112
    .line 113
    iget-object p3, p0, Lׅ/zt0;->у:Landroid/database/sqlite/SQLiteDatabase;

    .line 114
    .line 115
    const-string v0, "milk_presets"

    .line 116
    .line 117
    invoke-virtual {p3, v0, p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    return p1

    .line 122
    :cond_8
    const-string p2, "scanContainer bad container="

    .line 123
    .line 124
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const-string p2, "MilkPresetScanner"

    .line 129
    .line 130
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return v1
.end method

.method public final К(JLjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p3, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-virtual {p3, v0, p4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p3, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 14
    .line 15
    const/4 p4, 0x3

    .line 16
    iget-wide v0, p0, Lׅ/zt0;->К:J

    .line 17
    .line 18
    invoke-virtual {p3, p4, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 19
    .line 20
    .line 21
    iget-object p3, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    const/4 p4, 0x4

    .line 24
    invoke-virtual {p3, p4, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lׅ/zt0;->А:Landroid/database/sqlite/SQLiteStatement;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/zt0;->х()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final Х(Ljava/lang/String;Ljava/lang/String;ILjava/util/HashSet;)V
    .locals 8

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "apk://"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    if-eqz p4, :cond_0

    .line 32
    .line 33
    invoke-virtual {p4, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p4

    .line 37
    if-nez p4, :cond_1

    .line 38
    .line 39
    :cond_0
    const/4 v7, 0x1

    .line 40
    move-object v2, p0

    .line 41
    move-object v5, p1

    .line 42
    move-object v6, p2

    .line 43
    move v3, p3

    .line 44
    invoke-virtual/range {v2 .. v7}, Lׅ/zt0;->у(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public final у(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 4

    .line 1
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-gt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/zt0;->А(ILjava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lׅ/zt0;->y:Lׅ/cb0;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz p5, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const-string v1, "assets/milk_presets/"

    .line 27
    .line 28
    invoke-static {p3, v1, v3}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_get_zip_names_iterator(Ljava/lang/String;Ljava/lang/String;Z)Lcom/maxmpz/milk/NativePresetNamesIterator;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const-string v2, ""

    .line 37
    .line 38
    invoke-static {p3, v2, v1}, Lcom/maxmpz/milk/NativePresetNamesIterator;->native_get_zip_names_iterator(Ljava/lang/String;Ljava/lang/String;Z)Lcom/maxmpz/milk/NativePresetNamesIterator;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    :cond_2
    :goto_0
    :try_start_0
    invoke-virtual {p3}, Lcom/maxmpz/milk/NativePresetNamesIterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    const/16 v1, 0x2710

    .line 49
    .line 50
    if-ge v3, v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {p3}, Lcom/maxmpz/milk/NativePresetNamesIterator;->B()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "/"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    if-nez p5, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_2

    .line 71
    .line 72
    const-string v2, "?tex="

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-static {v1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    invoke-virtual {p0, v1, p1, p2}, Lׅ/zt0;->K(Ljava/lang/String;J)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v3, v3, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    if-lez v3, :cond_5

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p5

    .line 99
    invoke-virtual {p0, p1, p2, p4, p5}, Lׅ/zt0;->К(JLjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    :cond_5
    invoke-virtual {p3}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :goto_1
    invoke-virtual {p3}, Lcom/maxmpz/milk/NativePresetNamesIterator;->close()V

    .line 107
    .line 108
    .line 109
    throw p1
.end method

.method public final х()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/zt0;->у:Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget v1, p0, Lׅ/zt0;->K:I

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    iput v1, p0, Lׅ/zt0;->K:I

    .line 14
    .line 15
    const/16 v2, 0x3e8

    .line 16
    .line 17
    if-lt v1, v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 31
    .line 32
    .line 33
    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput v0, p0, Lׅ/zt0;->K:I

    .line 38
    .line 39
    return-void
.end method
