.class public final Lׅ/gu0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final О:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public A:I

.field public final B:Lcom/maxmpz/milk/data/MilkRestProvider;

.field public H:Ljava/lang/String;

.field public final K:Landroid/content/pm/PackageManager;

.field public P:Landroid/database/sqlite/SQLiteStatement;

.field public X:Landroid/database/Cursor;

.field public p:Landroid/database/sqlite/SQLiteStatement;

.field public x:Landroid/database/Cursor;

.field public final y:[Ljava/lang/String;

.field public final А:I

.field public final В:Landroid/content/Context;

.field public К:I

.field public final Н:Ljava/util/HashMap;

.field public Р:Landroid/database/sqlite/SQLiteStatement;

.field public Х:Lׅ/xt0;

.field public р:Landroid/database/sqlite/SQLiteStatement;

.field public у:Landroid/net/Uri;

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/gu0;->О:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/gu0;->y:[Ljava/lang/String;

    .line 8
    .line 9
    sget-object v0, Lׅ/gu0;->О:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lׅ/gu0;->К:I

    .line 16
    .line 17
    new-instance v0, Ljava/util/HashMap;

    .line 18
    .line 19
    const/16 v1, 0x8

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/gu0;->Н:Ljava/util/HashMap;

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    iput v0, p0, Lׅ/gu0;->А:I

    .line 28
    .line 29
    iput v0, p0, Lׅ/gu0;->A:I

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lׅ/gu0;->В:Landroid/content/Context;

    .line 36
    .line 37
    const-string v1, "MilkRestProvider"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 44
    .line 45
    iput-object v0, p0, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 46
    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {}, Lׅ/es2;->A()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 66
    .line 67
    iput-object v1, p0, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->release()Z

    .line 70
    .line 71
    .line 72
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lׅ/gu0;->K:Landroid/content/pm/PackageManager;

    .line 77
    .line 78
    return-void
.end method

.method public static А(Landroid/database/Cursor;IJI)Z
    .locals 8

    .line 1
    invoke-interface {p0}, Landroid/database/Cursor;->getColumnCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-gt v0, p1, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p0}, Landroid/database/Cursor;->getPosition()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v2, ""

    .line 14
    .line 15
    const-string v3, "MilkRestNowPlaying"

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    if-ltz v0, :cond_1

    .line 19
    .line 20
    :try_start_0
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 21
    .line 22
    .line 23
    move-result-wide v5
    :try_end_0
    .catch Landroid/database/CursorIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    cmp-long v7, v5, p2

    .line 25
    .line 26
    if-nez v7, :cond_1

    .line 27
    .line 28
    return v4

    .line 29
    :catch_0
    move-exception v5

    .line 30
    invoke-static {v3, v2, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 31
    .line 32
    .line 33
    :cond_1
    const/4 v5, -0x1

    .line 34
    if-eq p4, v5, :cond_3

    .line 35
    .line 36
    :try_start_1
    invoke-interface {p0, p4}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 37
    .line 38
    .line 39
    move-result p4

    .line 40
    if-eqz p4, :cond_2

    .line 41
    .line 42
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 43
    .line 44
    .line 45
    move-result-wide v6

    .line 46
    cmp-long p4, v6, p2

    .line 47
    .line 48
    if-nez p4, :cond_2

    .line 49
    .line 50
    return v4

    .line 51
    :catch_1
    move-exception p4

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-interface {p0, v0}, Landroid/database/Cursor;->moveToPosition(I)Z
    :try_end_1
    .catch Landroid/database/CursorIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_1

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :goto_0
    invoke-static {v3, v2, p4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_1
    :try_start_2
    invoke-interface {p0, v5}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 61
    .line 62
    .line 63
    :cond_4
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 64
    .line 65
    .line 66
    move-result p4

    .line 67
    if-eqz p4, :cond_5

    .line 68
    .line 69
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 70
    .line 71
    .line 72
    move-result-wide v5
    :try_end_2
    .catch Landroid/database/CursorIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_2

    .line 73
    cmp-long p4, v5, p2

    .line 74
    .line 75
    if-nez p4, :cond_4

    .line 76
    .line 77
    return v4

    .line 78
    :catch_2
    move-exception p1

    .line 79
    invoke-static {v3, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 80
    .line 81
    .line 82
    :cond_5
    invoke-interface {p0, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 83
    .line 84
    .line 85
    return v1
.end method


# virtual methods
.method public final A(Z)I
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lׅ/gu0;->A:I

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, -0x7

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p1, p0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    if-eqz p1, :cond_8

    .line 13
    .line 14
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    goto :goto_3

    .line 21
    :cond_1
    invoke-interface {p1}, Landroid/database/Cursor;->getPosition()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x1

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-interface {p1, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 35
    .line 36
    .line 37
    const/4 v1, -0x1

    .line 38
    :goto_0
    if-gez v1, :cond_6

    .line 39
    .line 40
    iget v2, p0, Lׅ/gu0;->A:I

    .line 41
    .line 42
    const/4 v4, 0x3

    .line 43
    if-ne v2, v4, :cond_5

    .line 44
    .line 45
    if-ne v1, v0, :cond_5

    .line 46
    .line 47
    iget-object v1, p0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 48
    .line 49
    iget-object v2, p0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 50
    .line 51
    const-wide/16 v4, 0x0

    .line 52
    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    iget-wide v6, v2, Lׅ/xt0;->В:J

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move-wide v6, v4

    .line 59
    :goto_1
    cmp-long v2, v6, v4

    .line 60
    .line 61
    if-eqz v2, :cond_4

    .line 62
    .line 63
    const-string v2, "mflt"

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v1, v6, v7, v2}, Lׅ/bh1;->В(Landroid/net/Uri;JLjava/lang/String;)Landroid/net/Uri;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    :cond_4
    const/4 v2, 0x0

    .line 74
    invoke-virtual {p0, v2, v1}, Lׅ/gu0;->x(ZLandroid/net/Uri;)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    :cond_5
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_6

    .line 83
    .line 84
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_7

    .line 89
    .line 90
    const/4 v0, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    move v0, v1

    .line 93
    :cond_7
    :goto_2
    invoke-virtual {p0, v0}, Lׅ/gu0;->y(I)V

    .line 94
    .line 95
    .line 96
    :cond_8
    :goto_3
    return v0
.end method

.method public final B(Ljava/lang/String;)J
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v3, 0x6

    .line 15
    if-ge v0, v3, :cond_1

    .line 16
    .line 17
    return-wide v1

    .line 18
    :cond_1
    iget-object v0, p0, Lׅ/gu0;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v3, "SELECT _id FROM milk_presets WHERE milk_presets.fragment=?"

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lׅ/gu0;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 37
    .line 38
    :cond_2
    const/4 v3, 0x1

    .line 39
    invoke-virtual {v0, v3, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    return-wide v0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    const-string v0, "MilkRestNowPlaying"

    .line 49
    .line 50
    const-string v3, ""

    .line 51
    .line 52
    invoke-static {v0, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    :catch_0
    return-wide v1
.end method

.method public final X(IJ)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    cmp-long v3, p2, v1

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    sub-int/2addr v0, v2

    .line 20
    invoke-static {v1, v0, p2, p3, p1}, Lׅ/gu0;->А(Landroid/database/Cursor;IJI)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    const/4 p1, -0x5

    .line 27
    return p1

    .line 28
    :cond_1
    invoke-virtual {p0, v2}, Lׅ/gu0;->y(I)V

    .line 29
    .line 30
    .line 31
    return v2

    .line 32
    :cond_2
    :goto_0
    const/4 p1, -0x6

    .line 33
    return p1
.end method

.method public final x(ZLandroid/net/Uri;)I
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "adv"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lׅ/yy1;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, -0x1

    .line 13
    if-ltz v3, :cond_0

    .line 14
    .line 15
    if-gt v3, v4, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v3, -0x1

    .line 19
    :goto_0
    if-ne v3, v5, :cond_1

    .line 20
    .line 21
    iget v3, v0, Lׅ/gu0;->A:I

    .line 22
    .line 23
    :cond_1
    iget v6, v0, Lׅ/gu0;->A:I

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x1

    .line 27
    if-eq v6, v3, :cond_2

    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 v6, 0x0

    .line 32
    :goto_1
    const-string v9, "mflt"

    .line 33
    .line 34
    invoke-virtual {v1, v9}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v11

    .line 42
    const/4 v12, 0x0

    .line 43
    invoke-virtual {v11, v12}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    invoke-virtual {v1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    if-eqz v13, :cond_3

    .line 52
    .line 53
    invoke-static {v13, v11}, Lׅ/yy1;->Н(Ljava/lang/String;Landroid/net/Uri$Builder;)Z

    .line 54
    .line 55
    .line 56
    :cond_3
    invoke-virtual {v11, v12}, Landroid/net/Uri$Builder;->query(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 57
    .line 58
    .line 59
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v13

    .line 63
    if-nez v13, :cond_4

    .line 64
    .line 65
    invoke-virtual {v11, v9, v10}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 66
    .line 67
    .line 68
    :cond_4
    if-eq v3, v5, :cond_5

    .line 69
    .line 70
    invoke-static {v3}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    invoke-virtual {v11, v2, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 75
    .line 76
    .line 77
    :cond_5
    invoke-virtual {v11}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 78
    .line 79
    .line 80
    move-result-object v14

    .line 81
    iget v2, v0, Lׅ/gu0;->х:I

    .line 82
    .line 83
    sget-object v9, Lׅ/pl2;->х:Lׅ/wt0;

    .line 84
    .line 85
    invoke-interface {v9}, Lׅ/wt0;->B()I

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eq v2, v9, :cond_6

    .line 90
    .line 91
    const/4 v7, 0x1

    .line 92
    :cond_6
    iget-object v2, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 93
    .line 94
    sget-object v9, Lׅ/gu0;->О:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 95
    .line 96
    if-eqz v2, :cond_a

    .line 97
    .line 98
    iget-object v2, v0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 99
    .line 100
    if-eqz v2, :cond_a

    .line 101
    .line 102
    if-nez p1, :cond_a

    .line 103
    .line 104
    if-nez v6, :cond_a

    .line 105
    .line 106
    if-eqz v7, :cond_7

    .line 107
    .line 108
    iget v2, v0, Lׅ/gu0;->A:I

    .line 109
    .line 110
    if-ne v2, v4, :cond_a

    .line 111
    .line 112
    :cond_7
    invoke-virtual {v14}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    iget-object v6, v0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 117
    .line 118
    invoke-virtual {v6}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_a

    .line 127
    .line 128
    invoke-virtual {v14}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iget-object v6, v0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 133
    .line 134
    invoke-virtual {v6}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-static {v2, v6}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-nez v2, :cond_8

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_8
    if-eqz v7, :cond_9

    .line 146
    .line 147
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    iput v2, v0, Lׅ/gu0;->К:I

    .line 152
    .line 153
    :cond_9
    :goto_2
    const/4 v6, 0x1

    .line 154
    goto :goto_4

    .line 155
    :cond_a
    :goto_3
    if-eqz v14, :cond_13

    .line 156
    .line 157
    const/16 v17, 0x0

    .line 158
    .line 159
    const/16 v18, 0x0

    .line 160
    .line 161
    iget-object v13, v0, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 162
    .line 163
    const/4 v15, 0x0

    .line 164
    const/16 v16, 0x0

    .line 165
    .line 166
    invoke-virtual/range {v13 .. v18}, Lcom/maxmpz/milk/data/MilkRestProvider;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    const/4 v6, -0x6

    .line 171
    if-nez v2, :cond_b

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_b
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-nez v7, :cond_c

    .line 179
    .line 180
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 181
    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_c
    invoke-interface {v2}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-eqz v6, :cond_d

    .line 189
    .line 190
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 191
    .line 192
    .line 193
    :cond_d
    iget-object v6, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 194
    .line 195
    if-eqz v6, :cond_e

    .line 196
    .line 197
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 198
    .line 199
    .line 200
    iput-object v12, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 201
    .line 202
    iput-object v12, v0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 203
    .line 204
    :cond_e
    iput-object v2, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 205
    .line 206
    iput-object v14, v0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 207
    .line 208
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    iput v2, v0, Lׅ/gu0;->К:I

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :goto_4
    invoke-static {v1}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 216
    .line 217
    .line 218
    move-result-wide v9

    .line 219
    if-lez v6, :cond_10

    .line 220
    .line 221
    const-wide/16 v11, 0x0

    .line 222
    .line 223
    cmp-long v2, v9, v11

    .line 224
    .line 225
    if-eqz v2, :cond_10

    .line 226
    .line 227
    iget-object v2, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 228
    .line 229
    if-eqz v2, :cond_10

    .line 230
    .line 231
    invoke-interface {v2}, Landroid/database/Cursor;->getColumnCount()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    iget v7, v0, Lׅ/gu0;->A:I

    .line 236
    .line 237
    if-eq v7, v4, :cond_f

    .line 238
    .line 239
    const-string v4, "pos"

    .line 240
    .line 241
    invoke-virtual {v1, v4}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    if-eqz v1, :cond_f

    .line 246
    .line 247
    :try_start_0
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 248
    .line 249
    .line 250
    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 251
    goto :goto_5

    .line 252
    :catch_0
    nop

    .line 253
    :cond_f
    :goto_5
    iget-object v1, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 254
    .line 255
    sub-int/2addr v2, v8

    .line 256
    invoke-static {v1, v2, v9, v10, v5}, Lׅ/gu0;->А(Landroid/database/Cursor;IJI)Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_10

    .line 261
    .line 262
    const/4 v6, -0x5

    .line 263
    :cond_10
    if-gez v6, :cond_11

    .line 264
    .line 265
    iget-object v1, v0, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 266
    .line 267
    if-eqz v1, :cond_11

    .line 268
    .line 269
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_11

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_11
    move v8, v6

    .line 277
    :goto_6
    if-lez v8, :cond_12

    .line 278
    .line 279
    iput v3, v0, Lׅ/gu0;->A:I

    .line 280
    .line 281
    sget-object v1, Lׅ/pl2;->х:Lׅ/wt0;

    .line 282
    .line 283
    invoke-interface {v1}, Lׅ/wt0;->B()I

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    iput v1, v0, Lׅ/gu0;->х:I

    .line 288
    .line 289
    :cond_12
    return v8

    .line 290
    :cond_13
    new-instance v1, Ljava/lang/AssertionError;

    .line 291
    .line 292
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 293
    .line 294
    .line 295
    throw v1
.end method

.method public final y(I)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    if-lez p1, :cond_9

    .line 4
    .line 5
    iget-object v5, v1, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v5, :cond_8

    .line 9
    .line 10
    iget-object v0, v1, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 11
    .line 12
    if-eqz v0, :cond_8

    .line 13
    .line 14
    invoke-interface {v0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_8

    .line 19
    .line 20
    iget-object v0, v1, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 21
    .line 22
    invoke-interface {v0}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :cond_0
    iget-object v0, v1, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 34
    .line 35
    .line 36
    move-result-wide v6

    .line 37
    iget-object v4, v1, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 38
    .line 39
    invoke-static {v6, v7}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v8, v1, Lׅ/gu0;->y:[Ljava/lang/String;

    .line 44
    .line 45
    aput-object v0, v8, v3

    .line 46
    .line 47
    iget-object v0, v1, Lׅ/gu0;->x:Landroid/database/Cursor;

    .line 48
    .line 49
    instance-of v9, v0, Landroid/database/sqlite/SQLiteCursor;

    .line 50
    .line 51
    if-eqz v9, :cond_1

    .line 52
    .line 53
    check-cast v0, Landroid/database/sqlite/SQLiteCursor;

    .line 54
    .line 55
    invoke-virtual {v0, v8}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    if-eqz v9, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/database/AbstractCursor;->isClosed()Z

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-nez v9, :cond_1

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteCursor;->getCount()I

    .line 71
    .line 72
    .line 73
    iget-object v0, v1, Lׅ/gu0;->x:Landroid/database/Cursor;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catch_0
    move-exception v0

    .line 77
    const-string v9, "MilkRestNowPlaying"

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    :cond_1
    move-object v0, v2

    .line 87
    :goto_0
    if-nez v0, :cond_2

    .line 88
    .line 89
    iget-object v0, v1, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 90
    .line 91
    iget-object v0, v0, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-string v9, "SELECT milk_preset_containers.uri||milk_preset_containers.uri_extra, milk_preset_containers.name, milk_preset_containers.type, milk_presets.fragment, milk_presets.author, milk_presets.name, milk_presets.rating  FROM milk_presets INNER JOIN milk_preset_containers ON milk_preset_containers._id = milk_presets.parent_id WHERE milk_presets._id=?"

    .line 98
    .line 99
    invoke-virtual {v0, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iput-object v0, v1, Lׅ/gu0;->x:Landroid/database/Cursor;

    .line 104
    .line 105
    :cond_2
    if-eqz v0, :cond_8

    .line 106
    .line 107
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_8

    .line 112
    .line 113
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const-string v8, ""

    .line 118
    .line 119
    if-nez v2, :cond_3

    .line 120
    .line 121
    move-object v2, v8

    .line 122
    :cond_3
    const/4 v9, 0x5

    .line 123
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    if-nez v9, :cond_4

    .line 128
    .line 129
    move-object v11, v8

    .line 130
    :goto_1
    move-wide v9, v6

    .line 131
    move-object v6, v2

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    move-object v11, v9

    .line 134
    goto :goto_1

    .line 135
    :goto_2
    new-instance v2, Lׅ/xt0;

    .line 136
    .line 137
    const/4 v7, 0x1

    .line 138
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    iget-object v12, v1, Lׅ/gu0;->K:Landroid/content/pm/PackageManager;

    .line 143
    .line 144
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    if-nez v13, :cond_7

    .line 149
    .line 150
    iget-object v8, v1, Lׅ/gu0;->Н:Ljava/util/HashMap;

    .line 151
    .line 152
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    check-cast v13, Ljava/lang/String;

    .line 157
    .line 158
    if-nez v13, :cond_6

    .line 159
    .line 160
    :try_start_1
    invoke-virtual {v12, v7, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v12, v3}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v13
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 172
    goto :goto_3

    .line 173
    :catch_1
    nop

    .line 174
    :goto_3
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-eqz v3, :cond_5

    .line 179
    .line 180
    move-object v13, v7

    .line 181
    :cond_5
    invoke-virtual {v8, v7, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    :cond_6
    move-object v7, v13

    .line 185
    goto :goto_4

    .line 186
    :cond_7
    move-object v7, v8

    .line 187
    :goto_4
    const/4 v3, 0x2

    .line 188
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    const/4 v3, 0x3

    .line 193
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    const/4 v12, 0x4

    .line 198
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v12

    .line 202
    const/4 v13, 0x6

    .line 203
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    iget v13, v1, Lׅ/gu0;->К:I

    .line 208
    .line 209
    iget-object v14, v1, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 210
    .line 211
    invoke-interface {v14}, Landroid/database/Cursor;->getPosition()I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    iget-object v15, v1, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 216
    .line 217
    invoke-interface {v15}, Landroid/database/Cursor;->getCount()I

    .line 218
    .line 219
    .line 220
    move-result v15

    .line 221
    move/from16 p1, v0

    .line 222
    .line 223
    iget v0, v1, Lׅ/gu0;->х:I

    .line 224
    .line 225
    move/from16 v16, v0

    .line 226
    .line 227
    iget v0, v1, Lׅ/gu0;->A:I

    .line 228
    .line 229
    move/from16 v17, v0

    .line 230
    .line 231
    move-object v1, v4

    .line 232
    move-object/from16 v18, v12

    .line 233
    .line 234
    move/from16 v12, p1

    .line 235
    .line 236
    move-wide/from16 v19, v9

    .line 237
    .line 238
    move-object v9, v3

    .line 239
    move-wide/from16 v3, v19

    .line 240
    .line 241
    move-object/from16 v10, v18

    .line 242
    .line 243
    invoke-direct/range {v2 .. v17}, Lׅ/xt0;-><init>(JLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIII)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v2, v1}, Lׅ/xt0;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_8

    .line 251
    .line 252
    move-object v2, v1

    .line 253
    :cond_8
    :goto_5
    move-object/from16 v1, p0

    .line 254
    .line 255
    iput-object v2, v1, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 256
    .line 257
    :cond_9
    return-void
.end method

.method public final В(Ljava/lang/String;)J
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/gu0;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v1, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "SELECT _id FROM milk_preset_containers WHERE uri=? LIMIT 1"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lׅ/gu0;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 20
    .line 21
    :cond_0
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, v2, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    return-wide v0

    .line 30
    :catch_0
    iget-object v0, p0, Lׅ/gu0;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    iget-object v0, v1, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "INSERT INTO milk_preset_containers (uri, type, name) VALUES (?, ?, ?)"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lׅ/gu0;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 47
    .line 48
    :cond_1
    invoke-virtual {v0, v2, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x2

    .line 52
    const/16 v1, 0x14

    .line 53
    .line 54
    int-to-long v1, v1

    .line 55
    invoke-virtual {v0, p1, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x3

    .line 59
    const-string v1, "<default dir>"

    .line 60
    .line 61
    invoke-virtual {v0, p1, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 65
    .line 66
    .line 67
    move-result-wide v1

    .line 68
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 69
    .line 70
    .line 71
    return-wide v1
.end method

.method public final Х(I)Z
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    if-le p1, v0, :cond_1

    .line 5
    .line 6
    :cond_0
    iget p1, p0, Lׅ/gu0;->А:I

    .line 7
    .line 8
    :cond_1
    iget v1, p0, Lׅ/gu0;->A:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq p1, v1, :cond_3

    .line 12
    .line 13
    iput p1, p0, Lׅ/gu0;->A:I

    .line 14
    .line 15
    if-ne p1, v0, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-wide v0, p1, Lׅ/xt0;->В:J

    .line 22
    .line 23
    sget-object p1, Lׅ/cu0;->x:Lׅ/cu0;

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/gu0;->B:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1, v0, v1}, Lׅ/bh1;->A(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 34
    .line 35
    .line 36
    :cond_2
    invoke-virtual {p0, v2}, Lׅ/gu0;->х(Z)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :cond_3
    return v2
.end method

.method public final х(Z)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-wide v1, v1, Lׅ/xt0;->В:J

    .line 14
    .line 15
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lׅ/gu0;->у:Landroid/net/Uri;

    .line 26
    .line 27
    const-string v2, "mflt"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 40
    .line 41
    .line 42
    :cond_1
    iget v1, p0, Lׅ/gu0;->A:I

    .line 43
    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "adv"

    .line 49
    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0, p1, v0}, Lׅ/gu0;->x(ZLandroid/net/Uri;)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p0, p1}, Lׅ/gu0;->y(I)V

    .line 62
    .line 63
    .line 64
    if-lez p1, :cond_2

    .line 65
    .line 66
    const/4 p1, 0x1

    .line 67
    return p1

    .line 68
    :cond_2
    const/4 p1, 0x0

    .line 69
    return p1
.end method
