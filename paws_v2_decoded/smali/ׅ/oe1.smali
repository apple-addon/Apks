.class public abstract Lׅ/oe1;
.super Lׅ/he;
.source "_"

# interfaces
.implements Lׅ/ff1;
.implements Lׅ/ig1;
.implements Lׅ/gg1;
.implements Lׅ/yf1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/kg1;
.implements Lׅ/jg1;
.implements Lׅ/sf1;


# static fields
.field public static final K:[Ljava/lang/String;

.field public static final y:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "folders._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/oe1;->y:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "folders.name"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/oe1;->K:[Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lׅ/ae1;->E0()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final B0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders.parent_label"

    .line 2
    .line 3
    return-object v0
.end method

.method public C()I
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    return v0
.end method

.method public final C0()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "(folders.keep_track_pos<<1)+folders.keep_list_pos"

    .line 2
    .line 3
    return-object v0
.end method

.method public E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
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
    const p3, 0x7f13001f

    .line 9
    .line 10
    .line 11
    aput p3, p1, p2

    .line 12
    .line 13
    return-void
.end method

.method public E0()I
    .locals 1

    .line 1
    const v0, 0x7f08028b

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->o0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->n:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NULL"

    .line 2
    .line 3
    return-object v0
.end method

.method public K()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JJLׅ/ul0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public O(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/oe1;->Z0(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Q()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders.updated_at"

    .line 2
    .line 3
    return-object v0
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
    invoke-virtual/range {v0 .. v6}, Lׅ/oe1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/oe1;->y:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "folders.name COLLATE NOCASE"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "folders"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object p1, Lׅ/oe1;->K:[Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lׅ/a20;->P:Lׅ/mt1;

    .line 11
    .line 12
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string p1, "folders.num_all_files>0"

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string p1, "folders.num_files>0"

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {p0}, Lׅ/oe1;->b()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p0, p1}, Lׅ/oe1;->Z0(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 36
    .line 37
    sget-object p1, Lׅ/oe1;->y:[Ljava/lang/String;

    .line 38
    .line 39
    return-object p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "UPDATE folders SET played_at=IFNULL((SELECT MAX(played_at) FROM folder_files WHERE folder_files.folder_id=folders._id), 0)"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100df

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public Z0(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    const v2, -0x40000001    # -1.9999999f

    .line 11
    .line 12
    .line 13
    and-int/2addr p1, v2

    .line 14
    const-string v2, "folders.name COLLATE NOCASE DESC"

    .line 15
    .line 16
    const-string v3, "folders.name COLLATE NOCASE "

    .line 17
    .line 18
    if-eqz p1, :cond_e

    .line 19
    .line 20
    if-eq p1, v1, :cond_c

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq p1, v1, :cond_a

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq p1, v1, :cond_8

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    if-eq p1, v1, :cond_4

    .line 30
    .line 31
    const/4 v1, 0x5

    .line 32
    if-eq p1, v1, :cond_2

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    return-object v3

    .line 37
    :cond_1
    return-object v2

    .line 38
    :cond_2
    if-nez v0, :cond_3

    .line 39
    .line 40
    const-string p1, "path COLLATE NOCASE "

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_3
    const-string p1, "path COLLATE NOCASE DESC"

    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_4
    const-string p1, "folders.num_files"

    .line 47
    .line 48
    const-string v1, "folders.num_all_files"

    .line 49
    .line 50
    if-nez v0, :cond_6

    .line 51
    .line 52
    sget-object v0, Lׅ/a20;->P:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    move-object p1, v1

    .line 59
    :cond_5
    const-string v0, ", folders.name COLLATE NOCASE "

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_6
    sget-object v0, Lׅ/a20;->P:Lׅ/mt1;

    .line 67
    .line 68
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 69
    .line 70
    if-eqz v0, :cond_7

    .line 71
    .line 72
    move-object p1, v1

    .line 73
    :cond_7
    const-string v0, " DESC, folders.name COLLATE NOCASE DESC"

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_8
    if-nez v0, :cond_9

    .line 81
    .line 82
    const-string p1, "folders.dir_modified_at, folders.name COLLATE NOCASE "

    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_9
    const-string p1, "folders.dir_modified_at DESC, folders.name COLLATE NOCASE DESC"

    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_a
    if-nez v0, :cond_b

    .line 89
    .line 90
    const-string p1, "folders.created_at, folders.name COLLATE NOCASE "

    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_b
    const-string p1, "folders.created_at DESC, folders.name COLLATE NOCASE DESC"

    .line 94
    .line 95
    return-object p1

    .line 96
    :cond_c
    if-nez v0, :cond_d

    .line 97
    .line 98
    const-string p1, "path"

    .line 99
    .line 100
    return-object p1

    .line 101
    :cond_d
    const-string p1, "path DESC"

    .line 102
    .line 103
    return-object p1

    .line 104
    :cond_e
    if-nez v0, :cond_f

    .line 105
    .line 106
    return-object v3

    .line 107
    :cond_f
    return-object v2
.end method

.method public a1(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 7

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    const-string v1, "is_cue>=1 AND NOT EXISTS(SELECT 1 FROM folder_files WHERE cue_folder_id=folders._id) "

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p1, v0, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    :cond_0
    const-string v1, "NOT EXISTS(SELECT 1 FROM folder_files WHERE folder_id=folders._id)  AND NOT EXISTS(SELECT 1 FROM folders AS folders2 WHERE folders2.parent_id=folders._id) AND NOT EXISTS(SELECT 1 FROM cue_parse_states WHERE parent_folder_id=folders._id)"

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-gtz v1, :cond_0

    .line 16
    .line 17
    const-string v1, "UPDATE folders SET num_all_files=(SELECT COUNT(*) FROM folder_files WHERE folder_id=folders._id) WHERE num_all_files IS NOT (SELECT COUNT(*) FROM folder_files WHERE folder_id=folders._id)"

    .line 18
    .line 19
    const-string v3, "RestFolders"

    .line 20
    .line 21
    invoke-static {p1, v3, v1, v2}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    const-string v1, "is_cue>=1 AND num_all_files=0"

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    const-string v0, "UPDATE folder_files SET cue_folder_id=NULL WHERE cue_folder_id IS NOT NULL AND NOT EXISTS(SELECT 1 FROM folder_files AS ff2 WHERE ff2.folder_id=folder_files.cue_folder_id)"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "UPDATE folders SET num_subfolders=(SELECT COUNT(*) FROM folders AS folders2 WHERE folders2.parent_id=folders._id) WHERE num_subfolders IS NOT (SELECT COUNT(*) FROM folders AS folders2 WHERE folders2.parent_id=folders._id)"

    .line 35
    .line 36
    invoke-static {p1, v3, v0, v2}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    sget-object v0, Lׅ/a20;->P:Lׅ/mt1;

    .line 40
    .line 41
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const-string v0, ""

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string v0, "AND folder_files.cue_folder_id IS NULL"

    .line 49
    .line 50
    :goto_0
    const-string v1, "(SELECT COUNT(*) FROM folder_files WHERE folder_id=folders._id "

    .line 51
    .line 52
    const-string v4, ")"

    .line 53
    .line 54
    invoke-static {v1, v0, v4}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const-string v5, "UPDATE folders SET num_files="

    .line 59
    .line 60
    const-string v6, " WHERE num_files IS NOT "

    .line 61
    .line 62
    invoke-static {v5, v1, v6, v1}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {p1, v3, v1, v2}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    new-instance v1, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    const-string v5, "(SELECT IFNULL(SUM(duration), 0) FROM folder_files WHERE folder_id=folders._id "

    .line 72
    .line 73
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {v1, v0, v4}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const-string v1, "UPDATE folders SET duration="

    .line 81
    .line 82
    const-string v4, " WHERE duration IS NOT "

    .line 83
    .line 84
    invoke-static {v1, v0, v4, v0}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {p1, v3, v0, v2}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    const-string v0, "folders.duration"

    .line 92
    .line 93
    invoke-static {v0}, Lׅ/th;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-string v1, "UPDATE folders SET dur_meta="

    .line 98
    .line 99
    const-string v4, " WHERE dur_meta IS NOT "

    .line 100
    .line 101
    invoke-static {v1, v0, v4, v0}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {p1, v3, v0, v2}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->n:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders.name"

    .line 2
    .line 3
    return-object v0
.end method

.method public e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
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
    const-string p2, "  FROM folders LEFT JOIN folder_files ON folder_id=folders._id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id WHERE folders._id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC LIMIT 1"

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

.method public f()[I
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f080153
        0x0
        0x0
        0x7f080156
        0x1
        0x0
        0x7f080155
        0x5
        0x0
        0x7f08014f
        0x2
        0x0
        0x7f08014e
        0x3
        0x7f0802a2
        0x7f080154
        0x4
        0x0
    .end array-data
.end method

.method public f0(Lׅ/rg1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/pe1;

    .line 2
    .line 3
    return p1
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    return-object v0
.end method

.method public final g0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;)Lׅ/dg1;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long p2, v1, v3

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    filled-new-array {p2}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const-string v1, "SELECT keep_list_pos, keep_track_pos FROM folders WHERE _id=?"

    .line 23
    .line 24
    invoke-virtual {p1, v1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v5, 0x0

    .line 46
    :goto_0
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    :cond_2
    move v12, v5

    .line 54
    move v5, v2

    .line 55
    move v2, v12

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    const/4 v5, 0x0

    .line 58
    :goto_1
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 59
    .line 60
    .line 61
    move v10, v2

    .line 62
    move v11, v5

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    const/4 v10, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    :goto_2
    if-eqz v10, :cond_6

    .line 67
    .line 68
    const-string v1, "SELECT MAX(played_at), _id FROM folder_files WHERE folder_id=?"

    .line 69
    .line 70
    invoke-virtual {p1, v1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_6

    .line 75
    .line 76
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_5

    .line 81
    .line 82
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 83
    .line 84
    .line 85
    move-result-wide v3

    .line 86
    :cond_5
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 87
    .line 88
    .line 89
    :cond_6
    move-wide v7, v3

    .line 90
    new-instance v6, Lׅ/dg1;

    .line 91
    .line 92
    const/4 v9, -0x1

    .line 93
    invoke-direct/range {v6 .. v11}, Lׅ/dg1;-><init>(JIZZ)V

    .line 94
    .line 95
    .line 96
    return-object v6
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()I
    .locals 1

    .line 1
    const v0, 0x1000000a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders.num_files||\' | \'||folders.dur_meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "unknown folder"

    .line 2
    .line 3
    return-object v0
.end method

.method public p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->o0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public q0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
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

.method public r()I
    .locals 1

    .line 1
    const v0, 0x7f0100cf

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public w0(Landroid/net/Uri;)Landroid/net/Uri;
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

.method public final x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folders._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public z()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public Р()I
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p2
.end method

.method public о(Landroid/net/Uri;)Landroid/net/Uri;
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

.method public final р()I
    .locals 1

    .line 1
    const v0, 0x7f13000b

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x1000000a

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
