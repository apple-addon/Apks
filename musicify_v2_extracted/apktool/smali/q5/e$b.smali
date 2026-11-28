.class public final Lq5/e$b;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq5/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq5/e$b$a;,
        Lq5/e$b$b;,
        Lq5/e$b$c;,
        Lq5/e$b$d;
    }
.end annotation


# static fields
.field public static final synthetic h:I


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lq5/e$a;

.field public final c:Lp5/c$a;

.field public final d:Z

.field public e:Z

.field public final f:Lr5/a;

.field public g:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lq5/e$a;Lp5/c$a;Z)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callback"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v6, Lq5/f;

    .line 12
    .line 13
    invoke-direct {v6, p4, p3}, Lq5/f;-><init>(Lp5/c$a;Lq5/e$a;)V

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    iget v5, p4, Lp5/c$a;->a:I

    .line 18
    .line 19
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    invoke-direct/range {v1 .. v6}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;ILandroid/database/DatabaseErrorHandler;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v1, Lq5/e$b;->a:Landroid/content/Context;

    .line 26
    .line 27
    iput-object p3, v1, Lq5/e$b;->b:Lq5/e$a;

    .line 28
    .line 29
    iput-object p4, v1, Lq5/e$b;->c:Lp5/c$a;

    .line 30
    .line 31
    iput-boolean p5, v1, Lq5/e$b;->d:Z

    .line 32
    .line 33
    new-instance p0, Lr5/a;

    .line 34
    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string p1, "toString(...)"

    .line 46
    .line 47
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move-object p2, v3

    .line 52
    :goto_0
    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const/4 p3, 0x0

    .line 57
    invoke-direct {p0, p2, p1, p3}, Lr5/a;-><init>(Ljava/lang/String;Ljava/io/File;Z)V

    .line 58
    .line 59
    .line 60
    iput-object p0, v1, Lq5/e$b;->f:Lr5/a;

    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final a(Z)Lp5/b;
    .locals 3

    .line 1
    iget-object v0, p0, Lq5/e$b;->f:Lr5/a;

    .line 2
    .line 3
    :try_start_0
    iget-boolean v1, p0, Lq5/e$b;->g:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getDatabaseName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move v1, v2

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Lr5/a;->a(Z)V

    .line 20
    .line 21
    .line 22
    iput-boolean v2, p0, Lq5/e$b;->e:Z

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lq5/e$b;->b(Z)Landroid/database/sqlite/SQLiteDatabase;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-boolean v2, p0, Lq5/e$b;->e:Z

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lq5/e$b;->close()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lq5/e$b;->a(Z)Lp5/b;

    .line 36
    .line 37
    .line 38
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    invoke-virtual {v0}, Lr5/a;->b()V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    :try_start_1
    iget-object p0, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 44
    .line 45
    invoke-static {p0, v1}, Lq5/e$b$c;->a(Lq5/e$a;Landroid/database/sqlite/SQLiteDatabase;)Lq5/d;

    .line 46
    .line 47
    .line 48
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    invoke-virtual {v0}, Lr5/a;->b()V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :goto_1
    invoke-virtual {v0}, Lr5/a;->b()V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public final b(Z)Landroid/database/sqlite/SQLiteDatabase;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getDatabaseName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lq5/e$b;->g:Z

    .line 6
    .line 7
    iget-object v2, p0, Lq5/e$b;->a:Landroid/content/Context;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :cond_0
    if-eqz p1, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object v1

    .line 45
    :cond_1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    return-object v1

    .line 53
    :catchall_0
    const-wide/16 v3, 0x1f4

    .line 54
    .line 55
    :try_start_1
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 56
    .line 57
    .line 58
    :catch_0
    if-eqz p1, :cond_2

    .line 59
    .line 60
    :try_start_2
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_1
    move-exception v1

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 75
    .line 76
    .line 77
    :goto_0
    return-object v1

    .line 78
    :goto_1
    instance-of v3, v1, Lq5/e$b$a;

    .line 79
    .line 80
    if-eqz v3, :cond_6

    .line 81
    .line 82
    check-cast v1, Lq5/e$b$a;

    .line 83
    .line 84
    sget-object v3, Lq5/e$b$d;->a:[I

    .line 85
    .line 86
    iget-object v4, v1, Lq5/e$b$a;->a:Lq5/e$b$b;

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    aget v3, v3, v4

    .line 93
    .line 94
    const/4 v4, 0x1

    .line 95
    iget-object v1, v1, Lq5/e$b$a;->b:Ljava/lang/Throwable;

    .line 96
    .line 97
    if-eq v3, v4, :cond_5

    .line 98
    .line 99
    const/4 v4, 0x2

    .line 100
    if-eq v3, v4, :cond_5

    .line 101
    .line 102
    const/4 v4, 0x3

    .line 103
    if-eq v3, v4, :cond_5

    .line 104
    .line 105
    const/4 v4, 0x4

    .line 106
    if-eq v3, v4, :cond_5

    .line 107
    .line 108
    const/4 v4, 0x5

    .line 109
    if-ne v3, v4, :cond_4

    .line 110
    .line 111
    instance-of v3, v1, Landroid/database/sqlite/SQLiteException;

    .line 112
    .line 113
    if-eqz v3, :cond_3

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    throw v1

    .line 117
    :cond_4
    new-instance p0, Lai/n;

    .line 118
    .line 119
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :cond_5
    throw v1

    .line 124
    :cond_6
    :goto_2
    instance-of v3, v1, Landroid/database/sqlite/SQLiteException;

    .line 125
    .line 126
    if-eqz v3, :cond_8

    .line 127
    .line 128
    if-eqz v0, :cond_8

    .line 129
    .line 130
    iget-boolean v3, p0, Lq5/e$b;->d:Z

    .line 131
    .line 132
    if-eqz v3, :cond_8

    .line 133
    .line 134
    invoke-virtual {v2, v0}, Landroid/content/Context;->deleteDatabase(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    if-eqz p1, :cond_7

    .line 138
    .line 139
    :try_start_3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :catch_1
    move-exception p0

    .line 148
    goto :goto_4

    .line 149
    :cond_7
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_3
    .catch Lq5/e$b$a; {:try_start_3 .. :try_end_3} :catch_1

    .line 154
    .line 155
    .line 156
    :goto_3
    return-object p0

    .line 157
    :goto_4
    iget-object p0, p0, Lq5/e$b$a;->b:Ljava/lang/Throwable;

    .line 158
    .line 159
    throw p0

    .line 160
    :cond_8
    throw v1
.end method

.method public final close()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq5/e$b;->f:Lr5/a;

    .line 2
    .line 3
    :try_start_0
    iget-boolean v1, v0, Lr5/a;->a:Z

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lr5/a;->a(Z)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-object v2, v1, Lq5/e$a;->a:Lq5/d;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Lq5/e$b;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lr5/a;->b()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    invoke-virtual {v0}, Lr5/a;->b()V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public final onConfigure(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 3

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lq5/e$b;->e:Z

    .line 7
    .line 8
    iget-object v1, p0, Lq5/e$b;->c:Lp5/c$a;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget v0, v1, Lp5/c$a;->a:I

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eq v0, v2, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->setMaxSqlCacheSize(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    :try_start_0
    iget-object p0, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 25
    .line 26
    invoke-static {p0, p1}, Lq5/e$b$c;->a(Lq5/e$a;Landroid/database/sqlite/SQLiteDatabase;)Lq5/d;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    new-instance p1, Lq5/e$b$a;

    .line 35
    .line 36
    sget-object v0, Lq5/e$b$b;->ON_CONFIGURE:Lq5/e$b$b;

    .line 37
    .line 38
    invoke-direct {p1, v0, p0}, Lq5/e$b$a;-><init>(Lq5/e$b$b;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    throw p1
.end method

.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "sqLiteDatabase"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lq5/e$b;->c:Lp5/c$a;

    .line 7
    .line 8
    iget-object p0, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 9
    .line 10
    invoke-static {p0, p1}, Lq5/e$b$c;->a(Lq5/e$a;Landroid/database/sqlite/SQLiteDatabase;)Lq5/d;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, Lp5/c$a;->b(Lq5/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    new-instance p1, Lq5/e$b$a;

    .line 20
    .line 21
    sget-object v0, Lq5/e$b$b;->ON_CREATE:Lq5/e$b$b;

    .line 22
    .line 23
    invoke-direct {p1, v0, p0}, Lq5/e$b$a;-><init>(Lq5/e$b$b;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public final onDowngrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 1

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lq5/e$b;->e:Z

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lq5/e$b;->c:Lp5/c$a;

    .line 10
    .line 11
    iget-object p0, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 12
    .line 13
    invoke-static {p0, p1}, Lq5/e$b$c;->a(Lq5/e$a;Landroid/database/sqlite/SQLiteDatabase;)Lq5/d;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0, p2, p3}, Lp5/c$a;->c(Lq5/d;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    new-instance p1, Lq5/e$b$a;

    .line 23
    .line 24
    sget-object p2, Lq5/e$b$b;->ON_DOWNGRADE:Lq5/e$b$b;

    .line 25
    .line 26
    invoke-direct {p1, p2, p0}, Lq5/e$b$a;-><init>(Lq5/e$b$b;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public final onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lq5/e$b;->e:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget-object v0, p0, Lq5/e$b;->c:Lp5/c$a;

    .line 11
    .line 12
    iget-object v1, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 13
    .line 14
    invoke-static {v1, p1}, Lq5/e$b$c;->a(Lq5/e$a;Landroid/database/sqlite/SQLiteDatabase;)Lq5/d;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, Lp5/c$a;->d(Lq5/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    new-instance p1, Lq5/e$b$a;

    .line 24
    .line 25
    sget-object v0, Lq5/e$b$b;->ON_OPEN:Lq5/e$b$b;

    .line 26
    .line 27
    invoke-direct {p1, v0, p0}, Lq5/e$b$a;-><init>(Lq5/e$b$b;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_0
    :goto_0
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lq5/e$b;->g:Z

    .line 33
    .line 34
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 1

    .line 1
    const-string v0, "sqLiteDatabase"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lq5/e$b;->e:Z

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lq5/e$b;->c:Lp5/c$a;

    .line 10
    .line 11
    iget-object p0, p0, Lq5/e$b;->b:Lq5/e$a;

    .line 12
    .line 13
    invoke-static {p0, p1}, Lq5/e$b$c;->a(Lq5/e$a;Landroid/database/sqlite/SQLiteDatabase;)Lq5/d;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0, p2, p3}, Lp5/c$a;->e(Lq5/d;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    new-instance p1, Lq5/e$b$a;

    .line 23
    .line 24
    sget-object p2, Lq5/e$b$b;->ON_UPGRADE:Lq5/e$b$b;

    .line 25
    .line 26
    invoke-direct {p1, p2, p0}, Lq5/e$b$a;-><init>(Lq5/e$b$b;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method
