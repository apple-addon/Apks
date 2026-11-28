.class public final Lׅ/u41;
.super Lׅ/s41;
.source "_"


# instance fields
.field public final C:Lׅ/ka1;

.field public final o:Lׅ/ka1;

.field public final С:Lׅ/ka1;

.field public final о:Lׅ/ka1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/gk1;J)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lׅ/s41;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/gk1;J)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    new-instance p3, Lׅ/t41;

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    invoke-direct {p3, p2, p4}, Lׅ/t41;-><init>(Landroid/database/sqlite/SQLiteDatabase;I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p3}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    iput-object p3, p1, Lׅ/u41;->о:Lׅ/ka1;

    .line 16
    .line 17
    new-instance p3, Lׅ/t41;

    .line 18
    .line 19
    const/4 p4, 0x1

    .line 20
    invoke-direct {p3, p2, p4}, Lׅ/t41;-><init>(Landroid/database/sqlite/SQLiteDatabase;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p3}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    iput-object p3, p1, Lׅ/u41;->o:Lׅ/ka1;

    .line 28
    .line 29
    new-instance p3, Lׅ/t41;

    .line 30
    .line 31
    const/4 p4, 0x2

    .line 32
    invoke-direct {p3, p2, p4}, Lׅ/t41;-><init>(Landroid/database/sqlite/SQLiteDatabase;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p3}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    iput-object p3, p1, Lׅ/u41;->C:Lׅ/ka1;

    .line 40
    .line 41
    new-instance p3, Lׅ/t41;

    .line 42
    .line 43
    const/4 p4, 0x3

    .line 44
    invoke-direct {p3, p2, p4}, Lׅ/t41;-><init>(Landroid/database/sqlite/SQLiteDatabase;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {p3}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iput-object p2, p1, Lׅ/u41;->С:Lׅ/ka1;

    .line 52
    .line 53
    return-void
.end method

.method public static p(Landroid/database/sqlite/SQLiteStatement;IJ)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final O(JJJJJJI)Z
    .locals 3

    .line 1
    const/4 v1, 0x0

    .line 2
    :try_start_0
    iget-object v0, p0, Lׅ/u41;->C:Lׅ/ka1;

    .line 3
    .line 4
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {v0, v2, p3, p4}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 12
    .line 13
    .line 14
    const/4 p3, 0x2

    .line 15
    invoke-static {v0, p3, p5, p6}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 16
    .line 17
    .line 18
    const/4 p3, 0x3

    .line 19
    invoke-static {v0, p3, p7, p8}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 20
    .line 21
    .line 22
    const/4 p3, 0x4

    .line 23
    invoke-static {v0, p3, p9, p10}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 24
    .line 25
    .line 26
    const/4 p3, 0x5

    .line 27
    invoke-static {v0, p3, p11, p12}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 28
    .line 29
    .line 30
    move/from16 p3, p13

    .line 31
    .line 32
    int-to-long p3, p3

    .line 33
    const/4 p5, 0x6

    .line 34
    invoke-static {v0, p5, p3, p4}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 35
    .line 36
    .line 37
    const/4 p3, 0x7

    .line 38
    invoke-static {v0, p3, p1, p2}, Lׅ/u41;->p(Landroid/database/sqlite/SQLiteStatement;IJ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 42
    .line 43
    .line 44
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    if-lez p1, :cond_0

    .line 46
    .line 47
    return v2

    .line 48
    :cond_0
    return v1

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    move-object p1, v0

    .line 51
    const-string p2, "PlaylistProcessorEx"

    .line 52
    .line 53
    const-string p3, ""

    .line 54
    .line 55
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    return v1
.end method

.method public final О(JJ)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/u41;->С:Lׅ/ka1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-virtual {v0, p1, p3, p4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    const-string p2, "PlaylistProcessorEx"

    .line 23
    .line 24
    const-string p3, ""

    .line 25
    .line 26
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    return-void
.end method
