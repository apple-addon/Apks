.class public final Lׅ/cg1;
.super Lׅ/zf1;
.source "_"

# interfaces
.implements Lׅ/di1;


# static fields
.field public static final K:[Ljava/lang/String;


# instance fields
.field public final X:Lׅ/bg1;

.field public final x:Lׅ/ke1;

.field public final y:Lkotlin/Lazy;

.field public final К:I

.field public final у:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "folders.name"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/cg1;->K:[Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lׅ/mg1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/mg1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/bg1;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/bg1;-><init>(Lׅ/cg1;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/cg1;->X:Lׅ/bg1;

    .line 10
    .line 11
    new-instance p1, Lׅ/ke1;

    .line 12
    .line 13
    const/16 v0, 0x9

    .line 14
    .line 15
    invoke-direct {p1, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/cg1;->x:Lׅ/ke1;

    .line 19
    .line 20
    new-instance p1, Lׅ/О;

    .line 21
    .line 22
    const/16 v0, 0x1c

    .line 23
    .line 24
    invoke-direct {p1, v0, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lׅ/cg1;->y:Lkotlin/Lazy;

    .line 32
    .line 33
    const-string p1, "folders_hier"

    .line 34
    .line 35
    iput-object p1, p0, Lׅ/cg1;->у:Ljava/lang/String;

    .line 36
    .line 37
    const p1, 0x7f01012d

    .line 38
    .line 39
    .line 40
    iput p1, p0, Lׅ/cg1;->К:I

    .line 41
    .line 42
    return-void
.end method

.method public static b1(Lׅ/ft0;Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "("

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v0, "folders.num_all_files>0"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const-string v0, "folders.num_files>0"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    if-eqz p1, :cond_2

    .line 26
    .line 27
    const-string p1, " OR folders.num_subfolders!=0)"

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method


# virtual methods
.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    return v0
.end method

.method public final E([ILcom/auris/audioplayer/rest/library/UriAndIds;Z)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    const p3, 0x7f130008

    .line 3
    .line 4
    .line 5
    aput p3, p1, p2

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    const p3, 0x7f13001e

    .line 9
    .line 10
    .line 11
    aput p3, p1, p2

    .line 12
    .line 13
    return-void
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->p0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0()I
    .locals 1

    .line 1
    const v0, 0x7f08021f

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final G()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/cg1;->К:I

    .line 2
    .line 3
    return v0
.end method

.method public final G0(Ljava/lang/String;)Lׅ/aj1;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/cg1;->d1()Lׅ/dg1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p1, p1, Lׅ/dg1;->P:Lׅ/oe1;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public final H()I
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    return v0
.end method

.method public final I(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final L0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders_hier"

    .line 2
    .line 3
    return-object v0
.end method

.method public final M(Landroid/database/sqlite/SQLiteDatabase;JZ)J
    .locals 7

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    new-instance p4, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v0, "SELECT "

    .line 10
    .line 11
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 15
    .line 16
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const-string v1, "num_all_files"

    .line 21
    .line 22
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const-string v1, "num_files"

    .line 27
    .line 28
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    :goto_0
    const-string v1, " FROM folders WHERE _id=?"

    .line 32
    .line 33
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "RestFoldersHier"

    .line 41
    .line 42
    invoke-static {v2, p1, v1, p2, p3}, Lׅ/l2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 43
    .line 44
    .line 45
    move-result-wide v3

    .line 46
    const-wide/16 v5, 0x0

    .line 47
    .line 48
    cmp-long v1, v3, v5

    .line 49
    .line 50
    if-lez v1, :cond_2

    .line 51
    .line 52
    :goto_1
    return-wide p2

    .line 53
    :cond_2
    const/4 v1, 0x0

    .line 54
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 55
    .line 56
    .line 57
    const-string v1, "SELECT _id FROM folders WHERE sort_path>(SELECT sort_path FROM folders WHERE _id=?) COLLATE NOCASE AND "

    .line 58
    .line 59
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    const-string v0, "num_all_files>0"

    .line 67
    .line 68
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    const-string v0, "num_files>0"

    .line 73
    .line 74
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    :goto_2
    const-string v0, " ORDER BY sort_path COLLATE NOCASE LIMIT 1"

    .line 78
    .line 79
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p4

    .line 86
    invoke-static {v2, p1, p4, p2, p3}, Lׅ/l2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 87
    .line 88
    .line 89
    move-result-wide p1

    .line 90
    return-wide p1
.end method

.method public final O(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V
    .locals 1

    .line 1
    const/4 p3, 0x1

    .line 2
    invoke-static {p3, p2}, Lׅ/n12;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide p2

    .line 6
    const-wide/16 p4, 0x0

    .line 7
    .line 8
    cmp-long v0, p2, p4

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    const-string p4, "UPDATE folders SET shuffle_order=-ABS(MAX(-9223372036854775807, RANDOM())) WHERE _id!=? AND sort_path GLOB\n    (SELECT REPLACE(REPLACE(REPLACE(sort_path, \'[\',\'[[]\'),\'*\',\'[*]\'),\'?\',\'[?]\') \n        FROM folders WHERE _id=?)||\'*\'"

    .line 17
    .line 18
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p5

    .line 22
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    filled-new-array {p5, v0}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    invoke-virtual {p1, p4, p5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const-string p4, "UPDATE folders SET shuffle_order=ABS(MAX(-9223372036854775807, RANDOM())) WHERE _id!=? AND NOT sort_path GLOB\n    (SELECT REPLACE(REPLACE(REPLACE(sort_path, \'[\',\'[[]\'),\'*\',\'[*]\'),\'?\',\'[?]\') \n        FROM folders WHERE _id=?)||\'*\'"

    .line 34
    .line 35
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p5

    .line 39
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    filled-new-array {p5, v0}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p5

    .line 47
    invoke-virtual {p1, p4, p5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-string p4, "UPDATE folders SET shuffle_order=-9223372036854775808 WHERE _id=?"

    .line 51
    .line 52
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    filled-new-array {p2}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p1, p4, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :catchall_0
    move-exception p2

    .line 71
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 72
    .line 73
    .line 74
    throw p2
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v0, Lׅ/cg1;->K:[Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p3, v0, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 8
    .line 9
    .line 10
    const-string p3, "no_empty"

    .line 11
    .line 12
    const/4 p4, 0x0

    .line 13
    invoke-virtual {p1, p3, p4}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {p2, p4}, Lׅ/cg1;->b1(Lׅ/ft0;Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const-string p1, "sort_order, rtrim(sort_path, \'/\') COLLATE NOCASE"

    .line 23
    .line 24
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 25
    .line 26
    sget-object p1, Lׅ/zf1;->х:[Ljava/lang/String;

    .line 27
    .line 28
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e0

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Z0(I)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    const-string v1, "sort_order, rtrim(sort_path, \'/\') COLLATE NOCASE"

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    const-string p1, "folders.parent_label COLLATE NOCASE, rtrim(sort_path, \'/\') COLLATE NOCASE"

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_1
    return-object v1
.end method

.method public final a1(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 11

    .line 1
    const-string v0, "update folders set hier_duration=-1, hier_num_files=-1"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "update folders set hier_duration=duration, hier_num_files=num_files where num_subfolders=0"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    const/16 v4, 0x64

    .line 16
    .line 17
    if-ge v1, v4, :cond_1

    .line 18
    .line 19
    const-string v4, "update folders set hier_duration=duration+(select sum(hier_duration) from folders as sf where sf.parent_id=folders._id),hier_num_files=num_files+(select sum(hier_num_files) from folders as sf where sf.parent_id=folders._id) where hier_duration=-1 and _id IN(select parent_id from folders where hier_duration!=-1) and (select count(*) from folders sf where sf.parent_id=folders._id)==(select count(*) from folders sf where sf.parent_id=folders._id and hier_duration!=-1)"

    .line 20
    .line 21
    invoke-virtual {p1, v4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v4, "RestFoldersHier"

    .line 25
    .line 26
    const-string v5, "SELECT CHANGES()"

    .line 27
    .line 28
    invoke-static {v4, p1, v5, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    cmp-long v6, v4, v2

    .line 33
    .line 34
    if-nez v6, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    const-string v1, "folders.hier_duration"

    .line 41
    .line 42
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v4, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string v5, "UPDATE folders SET hier_dur_meta="

    .line 49
    .line 50
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object v1, Lׅ/m30;->h:Lׅ/xu1;

    .line 64
    .line 65
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 66
    .line 67
    if-eqz v1, :cond_8

    .line 68
    .line 69
    move-wide v4, v2

    .line 70
    const/4 v1, 0x0

    .line 71
    :goto_2
    const/16 v6, 0x8

    .line 72
    .line 73
    if-ge v1, v6, :cond_7

    .line 74
    .line 75
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    filled-new-array {v6}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    const-string v7, "SELECT _id, num_all_files, (SELECT COUNT(*) FROM folders WHERE parent_id=f1._id) AS num_subfolders FROM folders AS f1 WHERE parent_id=?"

    .line 84
    .line 85
    invoke-virtual {p1, v7, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    if-eqz v6, :cond_6

    .line 90
    .line 91
    :try_start_0
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    invoke-interface {v6}, Landroid/database/Cursor;->moveToFirst()Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_5

    .line 100
    .line 101
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 102
    .line 103
    .line 104
    move-result-wide v2

    .line 105
    const/4 v8, 0x1

    .line 106
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    const/4 v10, 0x2

    .line 111
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 112
    .line 113
    .line 114
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    if-le v7, v8, :cond_2

    .line 116
    .line 117
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 118
    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_2
    if-gtz v9, :cond_4

    .line 122
    .line 123
    if-le v10, v8, :cond_3

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_3
    move-wide v4, v2

    .line 127
    goto :goto_4

    .line 128
    :cond_4
    :goto_3
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 129
    .line 130
    .line 131
    goto :goto_8

    .line 132
    :catchall_0
    move-exception p1

    .line 133
    goto :goto_5

    .line 134
    :cond_5
    :goto_4
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 135
    .line 136
    .line 137
    goto :goto_6

    .line 138
    :goto_5
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 139
    .line 140
    .line 141
    throw p1

    .line 142
    :cond_6
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_7
    :goto_7
    move-wide v2, v4

    .line 146
    :cond_8
    :goto_8
    sget-object p1, Lׅ/m30;->g:Lׅ/ui0;

    .line 147
    .line 148
    iget-wide v4, p1, Lׅ/zn0;->B:J

    .line 149
    .line 150
    cmp-long v1, v4, v2

    .line 151
    .line 152
    if-eqz v1, :cond_9

    .line 153
    .line 154
    invoke-virtual {p1, v2, v3}, Lׅ/zn0;->у(J)V

    .line 155
    .line 156
    .line 157
    sget-object p1, Lׅ/m30;->K:Lׅ/m30;

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Lׅ/y40;->С(Z)V

    .line 160
    .line 161
    .line 162
    :cond_9
    return-void
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final c0()Lׅ/ej1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cg1;->x:Lׅ/ke1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;Z)V
    .locals 5

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string v0, "folders.parent_id=? AND "

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {v0, p1}, Lׅ/n12;->К(ILandroid/net/Uri;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    cmp-long p1, v1, v3

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    if-eqz p7, :cond_0

    .line 22
    .line 23
    move-wide v1, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p1, Lׅ/m30;->g:Lׅ/ui0;

    .line 26
    .line 27
    iget-wide v1, p1, Lׅ/zn0;->B:J

    .line 28
    .line 29
    :cond_1
    :goto_0
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    invoke-static {p2, v0}, Lׅ/cg1;->b1(Lׅ/ft0;Z)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lׅ/cg1;->K:[Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 42
    .line 43
    .line 44
    cmp-long p1, v1, v3

    .line 45
    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v0, -0x1

    .line 50
    :goto_1
    invoke-virtual {p0, v0}, Lׅ/cg1;->Z0(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 55
    .line 56
    return-void
.end method

.method public final d1()Lׅ/dg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cg1;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/dg1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final e0(Lׅ/yf0;Lׅ/tj1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p2
.end method

.method public final f()[I
    .locals 1

    .line 1
    sget-object v0, Lׅ/cm2;->X:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public final f0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 6

    .line 1
    new-instance p4, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "WITH RECURSIVE under(_id) AS (SELECT _id FROM folders WHERE _id=? UNION SELECT folders._id FROM folders INNER JOIN under ON folders.parent_id=under._id LIMIT 50) SELECT "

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
    const-string p2, " FROM under INNER JOIN folders ON folders._id=under._id LEFT JOIN folder_files ON folder_id=folders._id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN multi_artists ON multi_artists.file_id=folder_files._id LEFT JOIN artists ON (artists._id=folder_files.artist_id OR artists._id=multi_artists.artist_id) WHERE (thumb IS NOT NULL OR folder_files.aa_status!=2 OR folder_files.aa_status IS NULL AND folder_files.cue_folder_id IS NULL AND folder_files.artist_id!=1000) ORDER BY thumb IS NULL, path, folder_files.aa_status DESC LIMIT 1"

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

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders_hier"

    .line 2
    .line 3
    return-object v0
.end method

.method public final g0(Lׅ/ci1;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/cg1;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of p1, p1, Lׅ/dg1;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000014

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final m0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders.hier_num_files||\' | \'||folders.hier_dur_meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cg1;->у:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/cg1;->d1()Lׅ/dg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->p0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d0

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->A0()Landroid/net/Uri;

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
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, "files"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final t0()[Lׅ/lj1;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/cg1;->d1()Lׅ/dg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Lׅ/lj1;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p0, v1, v2

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    return-object v1
.end method

.method public final w0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ft0;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;ILׅ/uo1;)[Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v7, 0x1

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p2

    .line 4
    move-object v2, p3

    .line 5
    move-object v3, p5

    .line 6
    move-object v4, p6

    .line 7
    move-object v5, p7

    .line 8
    move-object/from16 v6, p8

    .line 9
    .line 10
    invoke-virtual/range {v0 .. v7}, Lׅ/cg1;->c1(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;Z)V

    .line 11
    .line 12
    .line 13
    return-object p4
.end method

.method public final x0(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public final К()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public final О(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/cg1;->Z0(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x10000014

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
