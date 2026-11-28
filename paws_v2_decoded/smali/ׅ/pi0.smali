.class public final Lׅ/pi0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/database/sqlite/SQLiteDatabase$CursorFactory;


# instance fields
.field public В:Ljava/lang/reflect/Field;


# virtual methods
.method public final newCursor(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/Cursor;
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x5

    .line 11
    :goto_0
    const/high16 v2, 0x100000

    .line 12
    .line 13
    mul-int v1, v1, v2

    .line 14
    .line 15
    const/16 v2, 0x1c

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-lt v0, v2, :cond_2

    .line 19
    .line 20
    new-instance v0, Landroid/database/CursorWindow;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getPath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :cond_1
    int-to-long v0, v1

    .line 29
    invoke-static {v3, v0, v1}, Lׅ/oi0;->В(Ljava/lang/String;J)Landroid/database/CursorWindow;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    iget-object v0, p0, Lׅ/pi0;->В:Ljava/lang/reflect/Field;

    .line 35
    .line 36
    const/high16 v2, 0x200000

    .line 37
    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    :try_start_0
    const-class v4, Landroid/database/CursorWindow;

    .line 41
    .line 42
    const-string v5, "sCursorWindowSize"

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lׅ/pi0;->В:Ljava/lang/reflect/Field;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    const/4 v4, 0x1

    .line 53
    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 54
    .line 55
    .line 56
    :cond_3
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-virtual {v0, v3, v1}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    :catchall_0
    :cond_4
    :try_start_1
    new-instance v1, Landroid/database/CursorWindow;

    .line 66
    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getPath()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_1

    .line 74
    :catchall_1
    move-exception p1

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    move-object p1, v3

    .line 77
    :goto_1
    invoke-direct {v1, p1}, Landroid/database/CursorWindow;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    .line 79
    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    :try_start_2
    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 83
    .line 84
    .line 85
    :catchall_2
    :cond_6
    move-object p1, v1

    .line 86
    :goto_2
    new-instance v0, Landroid/database/sqlite/SQLiteCursor;

    .line 87
    .line 88
    invoke-direct {v0, p2, p3, p4}, Landroid/database/sqlite/SQLiteCursor;-><init>(Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, p1}, Landroid/database/sqlite/SQLiteCursor;->setWindow(Landroid/database/CursorWindow;)V

    .line 92
    .line 93
    .line 94
    return-object v0

    .line 95
    :goto_3
    if-eqz v0, :cond_7

    .line 96
    .line 97
    :try_start_3
    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 98
    .line 99
    .line 100
    :catchall_3
    :cond_7
    throw p1
.end method
