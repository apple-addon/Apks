.class public final Lׅ/jh1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/qg1;
.implements Lׅ/og1;
.implements Lׅ/ig1;
.implements Lׅ/nf1;
.implements Lׅ/qf1;
.implements Lׅ/cg1;
.implements Lׅ/wf1;
.implements Lׅ/ng1;


# static fields
.field public static final o:[Ljava/lang/String;


# instance fields
.field public final O:Lׅ/au0;

.field public final о:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "folder_files.played_at >= queue.created_at"

    .line 2
    .line 3
    const-string v1, "queue._id"

    .line 4
    .line 5
    const-string v2, "folder_files._id"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lׅ/jh1;->o:[Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/au0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/jh1;->O:Lׅ/au0;

    .line 10
    .line 11
    const-string p1, "queue"

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/jh1;->о:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public static v1(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "DELETE FROM queue WHERE _id!=?"

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/4 v0, 0x1

    .line 15
    :try_start_0
    invoke-virtual {p0, v0, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 19
    .line 20
    .line 21
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    if-lez p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    :catchall_1
    move-exception p2

    .line 33
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw p2
.end method

.method public static w1(Landroid/database/sqlite/SQLiteDatabase;Z)J
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p1, "queue.shuffle_order,"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, ""

    .line 7
    .line 8
    :goto_0
    const-string v0, "SELECT sort FROM queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id  WHERE folder_files.played_at >= queue.created_at OR queue.created_at=0 ORDER BY "

    .line 9
    .line 10
    const-string v1, " sort  LIMIT 1"

    .line 11
    .line 12
    invoke-static {v0, p1, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-wide/high16 v0, -0x8000000000000000L

    .line 17
    .line 18
    const-string v2, "RestQueue"

    .line 19
    .line 20
    invoke-static {v2, p0, p1, v0, v1}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 21
    .line 22
    .line 23
    move-result-wide p0

    .line 24
    return-wide p0
.end method

.method public static x1(Lcom/maxmpz/audioplayer/rest/RestProvider;[I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    aput v0, p1, v0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    aput v0, p1, v1

    .line 13
    .line 14
    const-string v2, "SELECT COUNT(*) FROM queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id WHERE folder_files.played_at >= queue.created_at"

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    :try_start_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    long-to-int v4, v3

    .line 25
    aput v4, p1, v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    :catch_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 28
    .line 29
    .line 30
    const-string v0, "SELECT COUNT(*) FROM queue"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :try_start_1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    long-to-int v0, v2

    .line 41
    aput v0, p1, v1
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_1 .. :try_end_1} :catch_1

    .line 42
    .line 43
    :catch_1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final B0()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->g1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 1

    .line 1
    const/4 p2, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const p3, 0x7f130009

    .line 6
    .line 7
    .line 8
    aput p3, p1, v0

    .line 9
    .line 10
    const p3, 0x7f130020

    .line 11
    .line 12
    .line 13
    aput p3, p1, p2

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const p3, 0x7f130007

    .line 17
    .line 18
    .line 19
    aput p3, p1, v0

    .line 20
    .line 21
    const p3, 0x7f13001b

    .line 22
    .line 23
    .line 24
    aput p3, p1, p2

    .line 25
    .line 26
    return-void
.end method

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f080853

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->N0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final I(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final M(Landroid/database/sqlite/SQLiteDatabase;JZ)J
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    return-wide p1
.end method

.method public final M0(Landroid/database/sqlite/SQLiteDatabase;J)J
    .locals 2

    .line 1
    const-string v0, "RestLibraryUtils"

    .line 2
    .line 3
    const-string v1, "SELECT queue.folder_file_id FROM queue WHERE _id=?"

    .line 4
    .line 5
    invoke-static {v0, p1, v1, p2, p3}, Lׅ/i2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final N(JJI)Landroid/net/Uri$Builder;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 p2, -0x1

    .line 10
    if-eq p5, p2, :cond_0

    .line 11
    .line 12
    const-string p2, "pos"

    .line 13
    .line 14
    invoke-static {p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p1, p2, p3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object p1
.end method

.method public final O(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "queue.sort"

    .line 2
    .line 3
    return-object p1
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v5, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/jh1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/jh1;->o:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "SELECT played_at FROM queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id ORDER BY played_at LIMIT 1 OFFSET ?"

    .line 2
    .line 3
    return-object p1
.end method

.method public final S(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;I)Z
    .locals 9

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    const-string v4, "queue"

    .line 12
    .line 13
    const-string v5, "queue._id"

    .line 14
    .line 15
    const-string v6, "queue.sort"

    .line 16
    .line 17
    const-string v7, "queue.created_at"

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    move-object v3, p2

    .line 21
    move v8, p3

    .line 22
    invoke-static/range {v2 .. v8}, Lׅ/mr;->E(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-lez p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    return p1

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    move-object p1, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :goto_0
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public final S0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "SELECT MIN(played_at)||\'|\'||MAX(played_at) FROM queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id"

    .line 2
    .line 3
    return-object p1
.end method

.method public final T0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "UPDATE queue SET shuffle_order=-ABS(MAX(-9223372036854775807, RANDOM()))  WHERE folder_file_id IN(SELECT _id FROM folder_files WHERE played_at<=?)"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "queue._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final U0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "UPDATE queue SET shuffle_order=ABS(MAX(-9223372036854775807, RANDOM())) WHERE folder_file_id IN(SELECT _id FROM folder_files WHERE played_at>?)"

    .line 2
    .line 3
    return-object p1
.end method

.method public final V0()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->С:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "queue.sort"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "queue.shuffle_order,queue.sort"

    .line 11
    .line 12
    return-object v0
.end method

.method public final W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->С:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    if-eqz p5, :cond_0

    .line 8
    .line 9
    invoke-super/range {p0 .. p5}, Lׅ/ie;->W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object p1, Lׅ/a20;->о:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    :goto_0
    const-string v0, "queue INNER JOIN folder_files ON queue.folder_file_id = folder_files._id LEFT JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p1, Lׅ/a20;->g1:Lׅ/mt1;

    .line 21
    .line 22
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 27
    .line 28
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget-object p1, Lׅ/je1;->P:[Ljava/lang/String;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    sget-object p1, Lׅ/je1;->р:[Ljava/lang/String;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 39
    .line 40
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    sget-object p1, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    sget-object p1, Lׅ/je1;->H:[Ljava/lang/String;

    .line 48
    .line 49
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 50
    .line 51
    .line 52
    const-string p1, "queue.sort"

    .line 53
    .line 54
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 55
    .line 56
    sget-object p1, Lׅ/jh1;->o:[Ljava/lang/String;

    .line 57
    .line 58
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e8

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jh1;->O:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 6

    .line 1
    new-instance p4, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "SELECT "

    .line 4
    .line 5
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    array-length v0, p2

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_2

    .line 11
    .line 12
    aget-object v2, p2, v1

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    const-string v3, ", "

    .line 19
    .line 20
    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const-string p2, "  FROM queue INNER JOIN folder_files ON queue.folder_file_id = folder_files._id LEFT JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id WHERE queue._id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC LIMIT 1"

    .line 30
    .line 31
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v4, ""

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v1, 0x0

    .line 42
    move-object v0, p1

    .line 43
    move-object v3, p3

    .line 44
    invoke-virtual/range {v0 .. v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public final bridge synthetic f()[I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "queue"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-string p1, "queue.created_at"

    .line 6
    .line 7
    invoke-static {p1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p4, p1, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 16
    .line 17
    .line 18
    const-string p1, "queue"

    .line 19
    .line 20
    const/4 p3, 0x0

    .line 21
    invoke-virtual {p2, p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    return-wide p1
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000320

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "queue"

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "queue.sort"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jh1;->о:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;
    .locals 10

    .line 1
    iget-object v2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 4
    .line 5
    array-length v1, v2

    .line 6
    const/4 v9, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v1, "force_files_deletion"

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v0, v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-string v4, "num_cats"

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 22
    .line 23
    invoke-virtual {v1}, Lׅ/bf1;->getQueueFilesForced()Lׅ/kh1;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-virtual {v1}, Lׅ/bf1;->getQueueFilesForced()Lׅ/kh1;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    move-object v3, v2

    .line 40
    move-object v2, v5

    .line 41
    array-length v5, v3

    .line 42
    sget-object v1, Lׅ/a20;->О:Lׅ/mt1;

    .line 43
    .line 44
    iget-boolean v8, v1, Lׅ/hh;->А:Z

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    move-object v1, p1

    .line 48
    move-object v7, p2

    .line 49
    invoke-virtual/range {v0 .. v8}, Lׅ/je1;->Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_1
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    new-instance v6, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    array-length v0, v2

    .line 61
    mul-int/lit8 v0, v0, 0x5

    .line 62
    .line 63
    add-int/lit8 v0, v0, 0x40

    .line 64
    .line 65
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 66
    .line 67
    .line 68
    new-instance v7, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v1, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 74
    .line 75
    array-length v4, v2

    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v3, 0x0

    .line 78
    move-object v0, p0

    .line 79
    invoke-virtual/range {v0 .. v8}, Lׅ/je1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_2

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    if-nez v5, :cond_3

    .line 87
    .line 88
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 89
    .line 90
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p1, p2, v0, v9}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    new-instance p1, Lׅ/dx;

    .line 98
    .line 99
    invoke-direct {p1, v2}, Lׅ/dx;-><init>([J)V

    .line 100
    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_3
    :goto_0
    return-object v9
.end method

.method public final o1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final p(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[I)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    array-length p2, p3

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v8, 0x1

    .line 8
    if-gt p2, v8, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const-string v0, "queue._id"

    .line 19
    .line 20
    const-string v2, "queue.sort"

    .line 21
    .line 22
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move-object v0, p1

    .line 31
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 38
    .line 39
    .line 40
    invoke-static {p2, p1, p3, p0}, Lׅ/vp0;->M(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/Cursor;[ILׅ/ie1;)Z

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    if-eqz p3, :cond_2

    .line 45
    .line 46
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 53
    .line 54
    .line 55
    return v8

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p3, v0

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 63
    .line 64
    .line 65
    return v7

    .line 66
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 70
    .line 71
    .line 72
    throw p3

    .line 73
    :cond_3
    :goto_1
    return v7
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->N0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final q0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d8

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final s1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final x(Landroid/database/sqlite/SQLiteDatabase;JJ)J
    .locals 0

    .line 1
    const-string p2, "RestQueue"

    .line 2
    .line 3
    const-string p3, "SELECT queue._id FROM queue WHERE queue.folder_file_id=?"

    .line 4
    .line 5
    invoke-static {p2, p1, p3, p4, p5}, Lׅ/i2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "queue.folder_file_id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    return v0
.end method

.method public final О()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/ul0;->a(Lׅ/ie1;Ljava/lang/Object;)Lׅ/ii1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final о(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x10000320

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
