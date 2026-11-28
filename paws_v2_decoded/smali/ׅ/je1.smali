.class public abstract Lׅ/je1;
.super Lׅ/ie;
.source "_"


# static fields
.field public static final H:[Ljava/lang/String;

.field public static final K:[Ljava/lang/String;

.field public static final P:[Ljava/lang/String;

.field public static final p:[Ljava/lang/String;

.field public static final О:[Ljava/lang/String;

.field public static final Р:[Ljava/lang/String;

.field public static final р:[Ljava/lang/String;


# instance fields
.field public final y:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/je1;->K:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "title_tag"

    .line 10
    .line 11
    const-string v1, "album"

    .line 12
    .line 13
    const-string v2, "artist"

    .line 14
    .line 15
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sput-object v3, Lׅ/je1;->H:[Ljava/lang/String;

    .line 20
    .line 21
    const-string v3, "folder_files.name"

    .line 22
    .line 23
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    sput-object v2, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array {v3}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sput-object v2, Lׅ/je1;->P:[Ljava/lang/String;

    .line 34
    .line 35
    filled-new-array {v0}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sput-object v2, Lׅ/je1;->р:[Ljava/lang/String;

    .line 40
    .line 41
    const-string v2, "COALESCE(CASE folder_files.album_artist_id WHEN 1000 THEN artist ELSE album_artist END,\'\')"

    .line 42
    .line 43
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lׅ/je1;->p:[Ljava/lang/String;

    .line 48
    .line 49
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lׅ/je1;->О:[Ljava/lang/String;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 7

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    const-string v5, "folder_files._id"

    .line 5
    .line 6
    const-string v6, "file_type"

    .line 7
    .line 8
    const-string v0, "folder_files._id"

    .line 9
    .line 10
    const-string v1, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 11
    .line 12
    const-string v2, "folders.is_cue"

    .line 13
    .line 14
    const-string v3, "cue_folder_id"

    .line 15
    .line 16
    const-string v4, "folders._id"

    .line 17
    .line 18
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lׅ/je1;->y:[Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method public static final Z0(Ljava/lang/StringBuilder;Ljava/util/ArrayList;Ljava/lang/String;Z)Z
    .locals 6

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-eqz p2, :cond_6

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_6

    .line 10
    .line 11
    invoke-static {p2}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_4

    .line 18
    .line 19
    :cond_0
    if-eqz p3, :cond_1

    .line 20
    .line 21
    invoke-static {p2}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lׅ/vp0;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    invoke-static {p2}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-static {p2}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    new-instance v1, Ljava/io/File;

    .line 50
    .line 51
    invoke-direct {v1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/io/File;->canRead()Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_6

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 61
    .line 62
    .line 63
    move-result-wide v2

    .line 64
    const-wide/16 v4, 0x0

    .line 65
    .line 66
    cmp-long p2, v2, v4

    .line 67
    .line 68
    if-nez p2, :cond_3

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_3
    :try_start_0
    invoke-virtual {v1}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 72
    .line 73
    .line 74
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    goto :goto_0

    .line 76
    :catch_0
    move-exception p2

    .line 77
    const-string v2, "RestFilesBase"

    .line 78
    .line 79
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 80
    .line 81
    .line 82
    :goto_0
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-nez p2, :cond_4

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    move-object v0, p2

    .line 90
    :goto_1
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    :goto_2
    invoke-static {v0}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-string v1, "folder_files.name=? COLLATE NOCASE AND "

    .line 99
    .line 100
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    if-eqz p3, :cond_5

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 106
    .line 107
    .line 108
    move-result p3

    .line 109
    const-string v1, " SUBSTR(folders.path, -"

    .line 110
    .line 111
    const-string v2, ")=? COLLATE NOCASE"

    .line 112
    .line 113
    invoke-static {p3, v1, v2}, Lׅ/hw1;->y(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    const-string p3, " folders.path=? COLLATE NOCASE"

    .line 119
    .line 120
    :goto_3
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    const/4 p0, 0x1

    .line 130
    return p0

    .line 131
    :cond_6
    :goto_4
    const/4 p0, 0x0

    .line 132
    return p0
.end method

.method public static a1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p3, v0}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 3
    .line 4
    .line 5
    const-string p3, " | "

    .line 6
    .line 7
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 v0, 0x6

    .line 17
    invoke-static {p1, p3, p2, v0}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    const/4 p3, -0x1

    .line 22
    if-eq p2, p3, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public static b1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;)V
    .locals 2

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    const-string v1, " | "

    .line 4
    .line 5
    if-ne p4, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p3, 0x1

    .line 12
    invoke-static {p0, p6, p3}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 13
    .line 14
    .line 15
    if-eqz p5, :cond_1

    .line 16
    .line 17
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-lez p3, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object p3, Lׅ/z30;->Р:Lׅ/es2;

    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {p4}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    if-eqz p3, :cond_3

    .line 40
    .line 41
    iget-object p3, p3, Lׅ/z30;->B:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz p3, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    move-object p3, p0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 p3, 0x0

    .line 54
    :cond_3
    :goto_0
    invoke-static {p7}, Ljava/lang/Math;->abs(I)I

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    const p4, 0x17700

    .line 59
    .line 60
    .line 61
    if-lt p3, p4, :cond_4

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const/16 p3, 0x38

    .line 67
    .line 68
    invoke-static {p2, p7, p3}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    :cond_4
    const/16 p2, 0x18

    .line 76
    .line 77
    if-lt p8, p2, :cond_5

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const/16 p2, 0x20

    .line 86
    .line 87
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    :cond_5
    if-eqz p9, :cond_7

    .line 94
    .line 95
    invoke-virtual {p9}, Ljava/lang/String;->length()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_6

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_6
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, p9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    :cond_7
    :goto_1
    return-void
.end method


# virtual methods
.method public B0()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->f1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public C()I
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 10

    .line 1
    move-object v9, p0

    .line 2
    check-cast v9, Lׅ/cg1;

    .line 3
    .line 4
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 12
    .line 13
    const-string v1, "num_cats"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-object v1, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 21
    .line 22
    iget-object v3, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    array-length v5, v3

    .line 26
    const/4 v8, 0x0

    .line 27
    move-object v0, p1

    .line 28
    move-object v2, p3

    .line 29
    move v7, p4

    .line 30
    invoke-static/range {v0 .. v9}, Lׅ/mr;->w(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZLׅ/cg1;)Landroid/database/Cursor;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    const p3, 0x7f130009

    .line 3
    .line 4
    .line 5
    aput p3, p1, p2

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    const p3, 0x7f130020

    .line 9
    .line 10
    .line 11
    aput p3, p1, p2

    .line 12
    .line 13
    return-void
.end method

.method public F0(Ljava/lang/String;)Lׅ/ph1;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final I0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "CASE file_type WHEN 23 THEN artist_tag ELSE (CASE artists._id WHEN 1000 THEN NULL ELSE artist END) END"

    .line 2
    .line 3
    return-object v0
.end method

.method public final K()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    invoke-static/range {p1 .. p6}, Lׅ/th;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public O(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, -0x40000001    # -1.9999999f

    .line 10
    .line 11
    .line 12
    and-int/2addr p1, v1

    .line 13
    const-string v1, " COLLATE NOCASE, track_number, title_tag COLLATE NOCASE"

    .line 14
    .line 15
    const-string v2, "album"

    .line 16
    .line 17
    const-string v3, "album_sort"

    .line 18
    .line 19
    packed-switch p1, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    if-nez v0, :cond_1a

    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :pswitch_0
    if-nez v0, :cond_2

    .line 27
    .line 28
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 29
    .line 30
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    move-object v2, v3

    .line 35
    :cond_1
    const-string p1, "folder_files.year, "

    .line 36
    .line 37
    invoke-static {p1, v2, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_2
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 43
    .line 44
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 45
    .line 46
    if-nez p1, :cond_3

    .line 47
    .line 48
    move-object v2, v3

    .line 49
    :cond_3
    const-string p1, "folder_files.year DESC, "

    .line 50
    .line 51
    const-string v0, " COLLATE NOCASE DESC, track_number, title_tag COLLATE NOCASE"

    .line 52
    .line 53
    invoke-static {p1, v2, v0}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :pswitch_1
    if-nez v0, :cond_4

    .line 59
    .line 60
    const-string p1, "rtrim(path, \'/\') COLLATE NOCASE, folder_files.name COLLATE NOCASE"

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_4
    const-string p1, "rtrim(path, \'/\') COLLATE NOCASE DESC, folder_files.name COLLATE NOCASE DESC"

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_2
    if-nez v0, :cond_5

    .line 67
    .line 68
    const-string p1, "disc, track_number, title_tag COLLATE NOCASE"

    .line 69
    .line 70
    return-object p1

    .line 71
    :cond_5
    const-string p1, "disc DESC, track_number DESC, title_tag COLLATE NOCASE DESC"

    .line 72
    .line 73
    return-object p1

    .line 74
    :pswitch_3
    if-nez v0, :cond_6

    .line 75
    .line 76
    const-string p1, "folder_files.created_at DESC, title_tag"

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_6
    const-string p1, "folder_files.created_at, title_tag"

    .line 80
    .line 81
    return-object p1

    .line 82
    :pswitch_4
    if-nez v0, :cond_7

    .line 83
    .line 84
    const-string p1, "folder_files.shuffle_order"

    .line 85
    .line 86
    return-object p1

    .line 87
    :cond_7
    const-string p1, "folder_files.shuffle_order DESC"

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_5
    if-nez v0, :cond_8

    .line 91
    .line 92
    const-string p1, "folder_files.duration DESC, title_tag COLLATE NOCASE"

    .line 93
    .line 94
    return-object p1

    .line 95
    :cond_8
    const-string p1, "folder_files.duration, title_tag COLLATE NOCASE DESC"

    .line 96
    .line 97
    return-object p1

    .line 98
    :pswitch_6
    if-nez v0, :cond_a

    .line 99
    .line 100
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 101
    .line 102
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 103
    .line 104
    if-nez p1, :cond_9

    .line 105
    .line 106
    move-object v2, v3

    .line 107
    :cond_9
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    return-object p1

    .line 112
    :cond_a
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 113
    .line 114
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 115
    .line 116
    if-nez p1, :cond_b

    .line 117
    .line 118
    move-object v2, v3

    .line 119
    :cond_b
    const-string p1, " COLLATE NOCASE DESC, track_number DESC, title_tag COLLATE NOCASE DESC"

    .line 120
    .line 121
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    return-object p1

    .line 126
    :pswitch_7
    const-string p1, "IFNULL(album_artist, artist)"

    .line 127
    .line 128
    const-string v1, "IFNULL(album_artist_sort, artist)"

    .line 129
    .line 130
    if-nez v0, :cond_f

    .line 131
    .line 132
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 133
    .line 134
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 135
    .line 136
    if-eqz v0, :cond_c

    .line 137
    .line 138
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 139
    .line 140
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 141
    .line 142
    if-nez v0, :cond_d

    .line 143
    .line 144
    move-object p1, v1

    .line 145
    goto :goto_1

    .line 146
    :cond_c
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    :cond_d
    :goto_1
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 151
    .line 152
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 153
    .line 154
    if-nez v0, :cond_e

    .line 155
    .line 156
    move-object v2, v3

    .line 157
    :cond_e
    const-string v0, " COLLATE NOCASE, "

    .line 158
    .line 159
    const-string v1, " COLLATE NOCASE, title_tag COLLATE NOCASE"

    .line 160
    .line 161
    invoke-static {p1, v0, v2, v1}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    return-object p1

    .line 166
    :cond_f
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 167
    .line 168
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 169
    .line 170
    if-eqz v0, :cond_10

    .line 171
    .line 172
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 173
    .line 174
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 175
    .line 176
    if-nez v0, :cond_11

    .line 177
    .line 178
    move-object p1, v1

    .line 179
    goto :goto_2

    .line 180
    :cond_10
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    :cond_11
    :goto_2
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 185
    .line 186
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 187
    .line 188
    if-nez v0, :cond_12

    .line 189
    .line 190
    move-object v2, v3

    .line 191
    :cond_12
    const-string v0, " COLLATE NOCASE DESC, "

    .line 192
    .line 193
    const-string v1, " COLLATE NOCASE DESC, title_tag COLLATE NOCASE DESC"

    .line 194
    .line 195
    invoke-static {p1, v0, v2, v1}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    return-object p1

    .line 200
    :pswitch_8
    if-nez v0, :cond_13

    .line 201
    .line 202
    const-string p1, "folder_files.played_fully_at DESC, title_tag"

    .line 203
    .line 204
    return-object p1

    .line 205
    :cond_13
    const-string p1, "folder_files.played_fully_at, title_tag"

    .line 206
    .line 207
    return-object p1

    .line 208
    :pswitch_9
    if-nez v0, :cond_14

    .line 209
    .line 210
    const-string p1, "folder_files.played_times DESC, title_tag"

    .line 211
    .line 212
    return-object p1

    .line 213
    :cond_14
    const-string p1, "folder_files.played_times, title_tag"

    .line 214
    .line 215
    return-object p1

    .line 216
    :pswitch_a
    if-nez v0, :cond_15

    .line 217
    .line 218
    const-string p1, "rating DESC, title_tag"

    .line 219
    .line 220
    return-object p1

    .line 221
    :cond_15
    const-string p1, "rating, title_tag"

    .line 222
    .line 223
    return-object p1

    .line 224
    :pswitch_b
    if-nez v0, :cond_16

    .line 225
    .line 226
    const-string p1, "file_created_at DESC, title_tag"

    .line 227
    .line 228
    return-object p1

    .line 229
    :cond_16
    const-string p1, "file_created_at, title_tag"

    .line 230
    .line 231
    return-object p1

    .line 232
    :pswitch_c
    if-nez v0, :cond_17

    .line 233
    .line 234
    const-string p1, "folder_files.year, title_tag"

    .line 235
    .line 236
    return-object p1

    .line 237
    :cond_17
    const-string p1, "folder_files.year DESC, title_tag"

    .line 238
    .line 239
    return-object p1

    .line 240
    :pswitch_d
    if-nez v0, :cond_18

    .line 241
    .line 242
    const-string p1, "folder_files.name COLLATE NOCASE"

    .line 243
    .line 244
    return-object p1

    .line 245
    :cond_18
    const-string p1, "folder_files.name COLLATE NOCASE DESC"

    .line 246
    .line 247
    return-object p1

    .line 248
    :pswitch_e
    if-nez v0, :cond_19

    .line 249
    .line 250
    const-string p1, "title_tag COLLATE NOCASE"

    .line 251
    .line 252
    return-object p1

    .line 253
    :cond_19
    const-string p1, "title_tag COLLATE NOCASE DESC"

    .line 254
    .line 255
    return-object p1

    .line 256
    :pswitch_f
    if-nez v0, :cond_1a

    .line 257
    .line 258
    :goto_3
    const-string p1, "track_number, title_tag COLLATE NOCASE"

    .line 259
    .line 260
    return-object p1

    .line 261
    :cond_1a
    const-string p1, "track_number DESC, title_tag COLLATE NOCASE DESC"

    .line 262
    .line 263
    return-object p1

    .line 264
    nop

    .line 265
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Q()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files.updated_at"

    .line 2
    .line 3
    return-object v0
.end method

.method public R(I)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->e()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, " COLLATE NOCASE"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract b()I
.end method

.method public abstract c1()Lׅ/rg1;
.end method

.method public d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    const-string v9, " OR "

    .line 24
    .line 25
    const/4 v10, 0x1

    .line 26
    const/4 v11, 0x0

    .line 27
    if-lez v4, :cond_4

    .line 28
    .line 29
    if-eq v3, v4, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-ne v4, v10, :cond_1

    .line 33
    .line 34
    array-length v12, v1

    .line 35
    if-ne v12, v10, :cond_1

    .line 36
    .line 37
    aget-wide v12, v1, v11

    .line 38
    .line 39
    const-wide/16 v14, 0x0

    .line 40
    .line 41
    cmp-long v16, v12, v14

    .line 42
    .line 43
    if-eqz v16, :cond_2

    .line 44
    .line 45
    :cond_1
    invoke-interface {v7}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v12

    .line 49
    invoke-static {v5, v12, v1, v2, v4}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 50
    .line 51
    .line 52
    :cond_2
    instance-of v12, v0, Lׅ/pe1;

    .line 53
    .line 54
    if-eqz v12, :cond_3

    .line 55
    .line 56
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v12, "cue_folder_id"

    .line 60
    .line 61
    invoke-static {v5, v12, v1, v2, v4}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 62
    .line 63
    .line 64
    :cond_3
    sub-int/2addr v3, v4

    .line 65
    add-int/2addr v2, v4

    .line 66
    :cond_4
    if-lez v3, :cond_6

    .line 67
    .line 68
    array-length v12, v1

    .line 69
    if-ge v2, v12, :cond_6

    .line 70
    .line 71
    if-lez v4, :cond_5

    .line 72
    .line 73
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    :cond_5
    invoke-virtual {v0}, Lׅ/je1;->U()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    invoke-static {v5, v9, v1, v2, v3}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    if-nez p8, :cond_8

    .line 84
    .line 85
    if-lez v4, :cond_7

    .line 86
    .line 87
    instance-of v1, v7, Lׅ/gg1;

    .line 88
    .line 89
    if-eqz v1, :cond_7

    .line 90
    .line 91
    check-cast v7, Lׅ/gg1;

    .line 92
    .line 93
    invoke-interface {v7}, Lׅ/gg1;->b()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-interface {v7, v1}, Lׅ/gg1;->O(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v1, ","

    .line 105
    .line 106
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    :cond_7
    invoke-virtual {v0}, Lׅ/je1;->b()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {v0, v1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_8
    invoke-virtual {v0, v11}, Lׅ/je1;->R(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    :goto_0
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-le v1, v8, :cond_9

    .line 133
    .line 134
    return v10

    .line 135
    :cond_9
    :goto_1
    return v11
.end method

.method public d1(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->e1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lׅ/je1;->i1()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v3, "SELECT COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name), folder_files.title_tag, COALESCE(albums.album, album_tag), COALESCE(artists.artist, artist_tag), folder_files.duration, folder_files.tag_status, folder_files.file_type, folder_files.folder_id, folder_files._id, folders.is_cue, folder_files.offset_ms, folder_files.track_number, folder_files.album_id, folder_files.artist_id, eq_preset_songs.preset_id, folder_files.updated_at, NULL, NULL, folder_files.rating, album_artists.album_artist, folder_files.album_artist_id, folder_files.wave, folder_files.last_pos, folder_files.url, folder_files.bit_rate, folder_files.replay_gain, (has_lyrics_tag OR lrc_files_id IS NOT NULL OR cached_lyrics_id IS NOT NULL AND cached_lyrics_loading_started_at IS NULL AND file_type!=23) AS _has_lyrics, in_playlist, "

    .line 12
    .line 13
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, " FROM "

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, " LEFT JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id LEFT JOIN eq_preset_songs ON eq_preset_songs.file_id=folder_files._id WHERE folder_files._id=?"

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string v7, ""

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    move-object v3, p1

    .line 41
    move-object v6, p2

    .line 42
    invoke-virtual/range {v3 .. v8}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public e()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const-string v0, "folder_files.name"

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    if-nez v0, :cond_1

    .line 12
    .line 13
    const-string v0, "title_tag"

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    new-instance v0, Lׅ/zm;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    move/from16 v1, p4

    .line 3
    .line 4
    if-ne v1, v0, :cond_0

    .line 5
    .line 6
    const/4 v11, 0x0

    .line 7
    const/4 v12, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const-string v4, "folder_files LEFT  JOIN folders ON folders._id=folder_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN albums ON albums._id=folder_files.album_id"

    .line 11
    .line 12
    const-string v6, "folder_files._id=?"

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    move-object v1, p1

    .line 18
    move-object v5, p2

    .line 19
    move-object/from16 v7, p3

    .line 20
    .line 21
    invoke-virtual/range {v1 .. v12}, Landroid/database/sqlite/SQLiteDatabase;->queryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method public e1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "substr((SELECT group_concat(g, \', \') FROM (SELECT genres.genre AS g FROM genre_entries INNER JOIN genres ON genres._id=genre_entries.genre_id WHERE genre_entries.folder_file_id=folder_files._id AND genre_entries.genre_id!=1000 ORDER BY genre_entries._id LIMIT 8)), 1, 128)"

    .line 2
    .line 3
    return-object v0
.end method

.method public f()[I
    .locals 1

    .line 1
    const/16 v0, 0x30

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
        0x7f08015d
        0x0
        0x0
        0x7f080150
        0xd
        0x0
        0x7f08015c
        0x1
        0x0
        0x7f080152
        0x2
        0x0
        0x7f080155
        0xe
        0x0
        0x7f08014a
        0x8
        0x0
        0x7f080147
        0x9
        0x0
        0x7f080160
        0x3
        0x0
        0x7f080161
        0xf
        0x0
        0x7f08014f
        0xc
        0x0
        0x7f08014e
        0x4
        0x7f0802a2
        0x7f080159
        0x5
        0x0
        0x7f080151
        0xa
        0x0
        0x7f080158
        0x7
        0x7f08051b
        0x7f080157
        0x6
        0x7f080513
        0x7f08015a
        0xb
        0x7f0803d9
    .end array-data
.end method

.method public final f0(Lׅ/rg1;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public f1()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    sget-object v0, Lׅ/a20;->b:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lׅ/a20;->j1:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v0, "CASE folder_files.album_id WHEN 1000 THEN (CASE folder_files.artist_id WHEN 1000 THEN NULL ELSE artist END) ELSE CASE folder_files.artist_id WHEN 1000 THEN album ELSE artist||\' - \'||album END END"

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const-string v0, "CASE folder_files.album_id WHEN 1000 THEN artist ELSE artist||\' - \'||album END"

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    const-string v0, "artist||\' - \'||album"

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_2
    sget-object v0, Lׅ/a20;->b:Lׅ/mt1;

    .line 29
    .line 30
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 31
    .line 32
    if-eqz v0, :cond_4

    .line 33
    .line 34
    sget-object v0, Lׅ/a20;->j1:Lׅ/mt1;

    .line 35
    .line 36
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    const-string v0, "COALESCE(CASE folder_files.album_artist_id WHEN 1000 THEN (CASE folder_files.artist_id WHEN 1000 THEN NULL ELSE artist END) ELSE album_artist END || CASE folder_files.album_id WHEN 1000 THEN \'\' ELSE \' - \' END, \'\') || CASE folder_files.album_id WHEN 1000 THEN \'\' ELSE album END"

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_3
    const-string v0, "CASE folder_files.album_artist_id WHEN 1000 THEN artist ELSE album_artist END || CASE folder_files.album_id WHEN 1000 THEN \'\' ELSE \' - \'||album END"

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_4
    const-string v0, "CASE folder_files.album_artist_id WHEN 1000 THEN artist ELSE album_artist END ||\' - \'||album"

    .line 47
    .line 48
    return-object v0
.end method

.method public final g1()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->f1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "CASE file_type WHEN 23 THEN COALESCE(artist_tag||\' - \'||album_tag, artist_tag, album_tag) ELSE "

    .line 6
    .line 7
    const-string v2, " END"

    .line 8
    .line 9
    invoke-static {v1, v0, v2}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public h()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/je1;->y:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "rating"

    .line 2
    .line 3
    return-object v0
.end method

.method public i1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public j1()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public k0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    const-wide/16 p1, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lׅ/je1;->O0(J)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public k1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "disc"

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files.meta||IFNULL(\' | \'||(SELECT eq_presets.name FROM eq_presets INNER JOIN eq_preset_songs ON eq_preset_songs.preset_id=eq_presets._id WHERE eq_preset_songs.file_id=folder_files._id),\'\')"

    .line 2
    .line 3
    return-object v0
.end method

.method public l1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "track_tag"

    .line 2
    .line 3
    return-object v0
.end method

.method public m1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Unknown album"

    .line 2
    .line 3
    return-object v0
.end method

.method public n1(Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Z
    .locals 7

    .line 1
    iget-object v0, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-ne v1, v3, :cond_0

    .line 7
    .line 8
    aget-wide v4, v0, v2

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    cmp-long v6, v4, v0

    .line 13
    .line 14
    if-lez v6, :cond_0

    .line 15
    .line 16
    iget-object p1, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 17
    .line 18
    const-string v0, "num_cats"

    .line 19
    .line 20
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    return v3

    .line 27
    :cond_0
    return v2
.end method

.method public final o(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    move-object/from16 v4, p7

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 13
    .line 14
    .line 15
    const/16 v6, 0x17

    .line 16
    .line 17
    const-wide/high16 v7, 0x3fe0000000000000L    # 0.5

    .line 18
    .line 19
    move/from16 v9, p5

    .line 20
    .line 21
    if-ne v9, v6, :cond_4

    .line 22
    .line 23
    sget-object v6, Lׅ/a20;->g:Lׅ/mt1;

    .line 24
    .line 25
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 26
    .line 27
    if-eqz v6, :cond_2

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-nez v6, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-nez v6, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    sget-object v6, Lׅ/a20;->k1:Lׅ/mt1;

    .line 48
    .line 49
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 50
    .line 51
    if-eqz v6, :cond_4

    .line 52
    .line 53
    const-string v6, " - "

    .line 54
    .line 55
    const/4 v10, 0x6

    .line 56
    invoke-static {v0, v6, v5, v10}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-lez v6, :cond_4

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    sub-int/2addr v10, v6

    .line 67
    const/4 v11, 0x5

    .line 68
    if-lt v10, v11, :cond_4

    .line 69
    .line 70
    add-int/lit8 v6, v6, 0x3

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    invoke-interface {v0, v6, v10}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    :goto_0
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 86
    .line 87
    .line 88
    move-result-wide v1

    .line 89
    cmpl-double v5, v1, v7

    .line 90
    .line 91
    if-lez v5, :cond_3

    .line 92
    .line 93
    const-string v1, "radio logo"

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const-string v1, "Radio logo"

    .line 97
    .line 98
    :goto_1
    invoke-static {v0, v1, v3, v4}, Lׅ/th;->Х(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :cond_4
    :goto_2
    const/4 v6, 0x1

    .line 104
    if-eqz v2, :cond_6

    .line 105
    .line 106
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    if-nez v10, :cond_5

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    if-le v10, v6, :cond_6

    .line 118
    .line 119
    const/4 v10, 0x1

    .line 120
    goto :goto_4

    .line 121
    :cond_6
    :goto_3
    const/4 v10, 0x0

    .line 122
    :goto_4
    const/4 v11, 0x2

    .line 123
    if-eqz v1, :cond_8

    .line 124
    .line 125
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    if-nez v12, :cond_7

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_7
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-lt v12, v11, :cond_8

    .line 137
    .line 138
    const/4 v12, 0x1

    .line 139
    goto :goto_6

    .line 140
    :cond_8
    :goto_5
    const/4 v12, 0x0

    .line 141
    :goto_6
    if-eqz v0, :cond_a

    .line 142
    .line 143
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 144
    .line 145
    .line 146
    move-result v13

    .line 147
    if-nez v13, :cond_9

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_9
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    if-lt v13, v11, :cond_a

    .line 155
    .line 156
    const/4 v13, 0x1

    .line 157
    goto :goto_8

    .line 158
    :cond_a
    :goto_7
    const/4 v13, 0x0

    .line 159
    :goto_8
    const/16 v14, 0x20

    .line 160
    .line 161
    const-string v15, " "

    .line 162
    .line 163
    if-eqz v2, :cond_11

    .line 164
    .line 165
    invoke-virtual {v3, v2}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2, v15}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 174
    .line 175
    .line 176
    move-result v16

    .line 177
    add-int/lit8 v16, v16, -0x1

    .line 178
    .line 179
    move/from16 v5, v16

    .line 180
    .line 181
    move-wide/from16 v16, v7

    .line 182
    .line 183
    const/4 v7, 0x0

    .line 184
    const/4 v8, 0x0

    .line 185
    :goto_9
    if-gt v7, v5, :cond_10

    .line 186
    .line 187
    if-nez v8, :cond_b

    .line 188
    .line 189
    move v11, v7

    .line 190
    goto :goto_a

    .line 191
    :cond_b
    move v11, v5

    .line 192
    :goto_a
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    invoke-static {v11, v14}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 197
    .line 198
    .line 199
    move-result v11

    .line 200
    if-gtz v11, :cond_c

    .line 201
    .line 202
    const/4 v11, 0x1

    .line 203
    goto :goto_b

    .line 204
    :cond_c
    const/4 v11, 0x0

    .line 205
    :goto_b
    if-nez v8, :cond_e

    .line 206
    .line 207
    if-nez v11, :cond_d

    .line 208
    .line 209
    const/4 v8, 0x1

    .line 210
    :goto_c
    const/4 v11, 0x2

    .line 211
    goto :goto_9

    .line 212
    :cond_d
    add-int/lit8 v7, v7, 0x1

    .line 213
    .line 214
    goto :goto_c

    .line 215
    :cond_e
    if-nez v11, :cond_f

    .line 216
    .line 217
    goto :goto_d

    .line 218
    :cond_f
    add-int/lit8 v5, v5, -0x1

    .line 219
    .line 220
    goto :goto_c

    .line 221
    :cond_10
    :goto_d
    add-int/2addr v5, v6

    .line 222
    invoke-virtual {v2, v7, v5}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    goto :goto_e

    .line 231
    :cond_11
    move-wide/from16 v16, v7

    .line 232
    .line 233
    :goto_e
    if-eqz v1, :cond_18

    .line 234
    .line 235
    invoke-virtual {v3, v1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v1, v15}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    sub-int/2addr v5, v6

    .line 248
    const/4 v7, 0x0

    .line 249
    const/4 v8, 0x0

    .line 250
    :goto_f
    if-gt v7, v5, :cond_17

    .line 251
    .line 252
    if-nez v8, :cond_12

    .line 253
    .line 254
    move v11, v7

    .line 255
    goto :goto_10

    .line 256
    :cond_12
    move v11, v5

    .line 257
    :goto_10
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 258
    .line 259
    .line 260
    move-result v11

    .line 261
    invoke-static {v11, v14}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 262
    .line 263
    .line 264
    move-result v11

    .line 265
    if-gtz v11, :cond_13

    .line 266
    .line 267
    const/4 v11, 0x1

    .line 268
    goto :goto_11

    .line 269
    :cond_13
    const/4 v11, 0x0

    .line 270
    :goto_11
    if-nez v8, :cond_15

    .line 271
    .line 272
    if-nez v11, :cond_14

    .line 273
    .line 274
    const/4 v8, 0x1

    .line 275
    goto :goto_f

    .line 276
    :cond_14
    add-int/lit8 v7, v7, 0x1

    .line 277
    .line 278
    goto :goto_f

    .line 279
    :cond_15
    if-nez v11, :cond_16

    .line 280
    .line 281
    goto :goto_12

    .line 282
    :cond_16
    add-int/lit8 v5, v5, -0x1

    .line 283
    .line 284
    goto :goto_f

    .line 285
    :cond_17
    :goto_12
    add-int/2addr v5, v6

    .line 286
    invoke-virtual {v1, v7, v5}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    :cond_18
    if-eqz v0, :cond_1f

    .line 295
    .line 296
    invoke-virtual {v3, v0}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-virtual {v0, v15}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    sub-int/2addr v3, v6

    .line 309
    const/4 v5, 0x0

    .line 310
    const/4 v7, 0x0

    .line 311
    :goto_13
    if-gt v5, v3, :cond_1e

    .line 312
    .line 313
    if-nez v7, :cond_19

    .line 314
    .line 315
    move v8, v5

    .line 316
    goto :goto_14

    .line 317
    :cond_19
    move v8, v3

    .line 318
    :goto_14
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 319
    .line 320
    .line 321
    move-result v8

    .line 322
    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 323
    .line 324
    .line 325
    move-result v8

    .line 326
    if-gtz v8, :cond_1a

    .line 327
    .line 328
    const/4 v8, 0x1

    .line 329
    goto :goto_15

    .line 330
    :cond_1a
    const/4 v8, 0x0

    .line 331
    :goto_15
    if-nez v7, :cond_1c

    .line 332
    .line 333
    if-nez v8, :cond_1b

    .line 334
    .line 335
    const/4 v7, 0x1

    .line 336
    goto :goto_13

    .line 337
    :cond_1b
    add-int/lit8 v5, v5, 0x1

    .line 338
    .line 339
    goto :goto_13

    .line 340
    :cond_1c
    if-nez v8, :cond_1d

    .line 341
    .line 342
    goto :goto_16

    .line 343
    :cond_1d
    add-int/lit8 v3, v3, -0x1

    .line 344
    .line 345
    goto :goto_13

    .line 346
    :cond_1e
    :goto_16
    add-int/2addr v3, v6

    .line 347
    invoke-virtual {v0, v5, v3}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    :cond_1f
    if-eqz v2, :cond_21

    .line 356
    .line 357
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    if-nez v3, :cond_20

    .line 362
    .line 363
    goto :goto_17

    .line 364
    :cond_20
    move-object v3, v2

    .line 365
    check-cast v3, Ljava/lang/String;

    .line 366
    .line 367
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-le v3, v6, :cond_21

    .line 372
    .line 373
    const/4 v3, 0x1

    .line 374
    goto :goto_18

    .line 375
    :cond_21
    :goto_17
    const/4 v3, 0x0

    .line 376
    :goto_18
    if-eqz v1, :cond_23

    .line 377
    .line 378
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    if-nez v5, :cond_22

    .line 383
    .line 384
    goto :goto_19

    .line 385
    :cond_22
    move-object v5, v1

    .line 386
    check-cast v5, Ljava/lang/String;

    .line 387
    .line 388
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 389
    .line 390
    .line 391
    move-result v5

    .line 392
    const/4 v7, 0x2

    .line 393
    if-lt v5, v7, :cond_23

    .line 394
    .line 395
    const/4 v5, 0x1

    .line 396
    goto :goto_1a

    .line 397
    :cond_23
    :goto_19
    const/4 v5, 0x0

    .line 398
    :goto_1a
    if-eqz v0, :cond_25

    .line 399
    .line 400
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 401
    .line 402
    .line 403
    move-result v7

    .line 404
    if-nez v7, :cond_24

    .line 405
    .line 406
    goto :goto_1b

    .line 407
    :cond_24
    move-object v7, v0

    .line 408
    check-cast v7, Ljava/lang/String;

    .line 409
    .line 410
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 411
    .line 412
    .line 413
    move-result v7

    .line 414
    const/4 v8, 0x2

    .line 415
    if-lt v7, v8, :cond_25

    .line 416
    .line 417
    const/4 v7, 0x1

    .line 418
    goto :goto_1c

    .line 419
    :cond_25
    :goto_1b
    const/4 v7, 0x0

    .line 420
    :goto_1c
    sget-object v8, Lׅ/a20;->f:Lׅ/mt1;

    .line 421
    .line 422
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 423
    .line 424
    if-eqz v8, :cond_28

    .line 425
    .line 426
    const/16 v8, 0xa

    .line 427
    .line 428
    if-eqz v7, :cond_26

    .line 429
    .line 430
    if-eqz v0, :cond_26

    .line 431
    .line 432
    move-object v11, v0

    .line 433
    check-cast v11, Ljava/lang/String;

    .line 434
    .line 435
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 436
    .line 437
    .line 438
    move-result v11

    .line 439
    if-gt v11, v8, :cond_27

    .line 440
    .line 441
    :cond_26
    if-eqz v5, :cond_28

    .line 442
    .line 443
    if-eqz v1, :cond_28

    .line 444
    .line 445
    move-object v11, v1

    .line 446
    check-cast v11, Ljava/lang/String;

    .line 447
    .line 448
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 449
    .line 450
    .line 451
    move-result v11

    .line 452
    if-le v11, v8, :cond_28

    .line 453
    .line 454
    :cond_27
    const/4 v8, 0x1

    .line 455
    goto :goto_1d

    .line 456
    :cond_28
    const/4 v8, 0x0

    .line 457
    :goto_1d
    const-string v11, " \""

    .line 458
    .line 459
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 463
    .line 464
    .line 465
    move-result-wide v18

    .line 466
    cmpl-double v11, v18, v16

    .line 467
    .line 468
    if-ltz v11, :cond_29

    .line 469
    .line 470
    const-string v11, "cover"

    .line 471
    .line 472
    goto :goto_1e

    .line 473
    :cond_29
    const-string v11, "album art"

    .line 474
    .line 475
    :goto_1e
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    const-string v11, "\""

    .line 479
    .line 480
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 484
    .line 485
    .line 486
    move-result v16

    .line 487
    const/4 v6, 0x4

    .line 488
    add-int/lit8 v14, v16, 0x4

    .line 489
    .line 490
    if-eqz v3, :cond_2a

    .line 491
    .line 492
    const-string v6, " +\""

    .line 493
    .line 494
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    check-cast v2, Ljava/lang/String;

    .line 498
    .line 499
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    :cond_2a
    if-eqz v5, :cond_2b

    .line 506
    .line 507
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    check-cast v1, Ljava/lang/String;

    .line 511
    .line 512
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    goto :goto_1f

    .line 516
    :cond_2b
    if-eqz v7, :cond_2c

    .line 517
    .line 518
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    check-cast v0, Ljava/lang/String;

    .line 522
    .line 523
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    :cond_2c
    :goto_1f
    sget-object v0, Lׅ/z30;->Р:Lׅ/es2;

    .line 527
    .line 528
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    invoke-static {v9}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    if-eqz v0, :cond_2d

    .line 536
    .line 537
    iget-object v0, v0, Lׅ/z30;->K:Ljava/lang/String;

    .line 538
    .line 539
    if-eqz v0, :cond_2d

    .line 540
    .line 541
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 542
    .line 543
    .line 544
    move-result v1

    .line 545
    const/4 v2, 0x4

    .line 546
    if-le v1, v2, :cond_2d

    .line 547
    .line 548
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    const/4 v6, 0x1

    .line 555
    goto :goto_20

    .line 556
    :cond_2d
    const/4 v6, 0x0

    .line 557
    :goto_20
    if-nez v3, :cond_2e

    .line 558
    .line 559
    if-nez v10, :cond_2e

    .line 560
    .line 561
    if-eqz v6, :cond_2f

    .line 562
    .line 563
    :cond_2e
    if-nez v5, :cond_30

    .line 564
    .line 565
    if-nez v7, :cond_30

    .line 566
    .line 567
    if-nez v12, :cond_30

    .line 568
    .line 569
    if-eqz v13, :cond_2f

    .line 570
    .line 571
    goto :goto_21

    .line 572
    :cond_2f
    if-eqz v8, :cond_33

    .line 573
    .line 574
    goto :goto_24

    .line 575
    :cond_30
    :goto_21
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 576
    .line 577
    .line 578
    move-result v0

    .line 579
    const/4 v5, 0x0

    .line 580
    :goto_22
    if-ge v5, v0, :cond_32

    .line 581
    .line 582
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 583
    .line 584
    .line 585
    move-result v1

    .line 586
    const/16 v2, 0x2d

    .line 587
    .line 588
    if-eq v1, v2, :cond_31

    .line 589
    .line 590
    const/16 v2, 0x5f

    .line 591
    .line 592
    if-eq v1, v2, :cond_31

    .line 593
    .line 594
    const/16 v1, 0x20

    .line 595
    .line 596
    goto :goto_23

    .line 597
    :cond_31
    const/16 v1, 0x20

    .line 598
    .line 599
    invoke-virtual {v4, v5, v1}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    .line 600
    .line 601
    .line 602
    :goto_23
    add-int/lit8 v5, v5, 0x1

    .line 603
    .line 604
    goto :goto_22

    .line 605
    :cond_32
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 606
    .line 607
    .line 608
    move-result v0

    .line 609
    if-lt v0, v14, :cond_33

    .line 610
    .line 611
    :goto_24
    return-object v4

    .line 612
    :cond_33
    const/4 v0, 0x0

    .line 613
    return-object v0
.end method

.method public o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;
    .locals 9

    .line 1
    iget-object v3, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length v0, v3

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 9
    .line 10
    const-string v1, "num_cats"

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 18
    .line 19
    array-length v5, v3

    .line 20
    sget-object v0, Lׅ/a20;->О:Lׅ/mt1;

    .line 21
    .line 22
    iget-boolean v8, v0, Lׅ/hh;->А:Z

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    move-object v0, p0

    .line 26
    move-object v1, p1

    .line 27
    move-object v7, p2

    .line 28
    invoke-virtual/range {v0 .. v8}, Lׅ/je1;->Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public o1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const v1, -0x40000001    # -1.9999999f

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    const/4 v1, 0x5

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public p1()Z
    .locals 1

    .line 1
    instance-of v0, p0, Lׅ/td1;

    .line 2
    .line 3
    return v0
.end method

.method public q1(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    const-string v0, "/files"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, "/files/"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "selected_aa"

    .line 2
    .line 3
    return-object v0
.end method

.method public r1(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;II)I
    .locals 18

    .line 1
    move/from16 v5, p3

    .line 2
    .line 3
    move/from16 v0, p4

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v5, v1, :cond_0

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object/from16 v10, p0

    .line 15
    .line 16
    move-object/from16 v0, p2

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    return v5

    .line 20
    :goto_1
    invoke-interface {v10, v0}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    const-wide/16 v6, 0x0

    .line 25
    .line 26
    cmp-long v2, v3, v6

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    invoke-static {v0}, Lׅ/yy1;->K(Landroid/net/Uri;)Landroid/net/Uri;

    .line 32
    .line 33
    .line 34
    move-result-object v12

    .line 35
    invoke-virtual {v10}, Lׅ/je1;->U()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    filled-new-array {v0}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v13

    .line 43
    const/16 v16, 0x0

    .line 44
    .line 45
    const/16 v17, 0x0

    .line 46
    .line 47
    const/4 v14, 0x0

    .line 48
    const/4 v15, 0x0

    .line 49
    move-object/from16 v11, p1

    .line 50
    .line 51
    invoke-virtual/range {v11 .. v17}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    const/4 v9, 0x0

    .line 59
    const/4 v1, 0x0

    .line 60
    const/4 v2, 0x0

    .line 61
    const/4 v6, -0x1

    .line 62
    const/4 v7, -0x1

    .line 63
    invoke-static/range {v0 .. v9}, Lׅ/i2;->f(Landroid/database/Cursor;ILcom/maxmpz/utils/IdsAndPosesMap;JIIIZZ)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 68
    .line 69
    .line 70
    :cond_3
    :goto_2
    return v1
.end method

.method public s1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const v1, -0x40000001    # -1.9999999f

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    const/4 v1, 0x6

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final t0()Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->e:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    return v0
.end method

.method public t1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const v1, -0x40000001    # -1.9999999f

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    const/4 v1, 0x7

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final u0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Ljava/util/ArrayList;Lׅ/gk1;Landroid/content/Intent;)V
    .locals 13

    .line 1
    move-object/from16 v1, p3

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/16 v0, 0x258

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, v2, v0}, Lׅ/je1;->D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const-class v6, Lcom/maxmpz/audioplayer/data/GenericFileProvider;

    .line 36
    .line 37
    const-string v7, ""

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v4, :cond_9

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-nez v4, :cond_3

    .line 48
    .line 49
    move-object v4, v7

    .line 50
    :cond_3
    invoke-interface {v3, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 51
    .line 52
    .line 53
    move-result v9

    .line 54
    if-nez v9, :cond_5

    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    if-nez v9, :cond_4

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    const/4 v9, 0x6

    .line 64
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    invoke-static {v9}, Lׅ/ww0;->k(I)Z

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    if-eqz v9, :cond_6

    .line 73
    .line 74
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    :cond_5
    :goto_1
    move-object/from16 v11, p4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_6
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    invoke-virtual {v4, v8}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v11

    .line 92
    const/16 v12, 0x2f

    .line 93
    .line 94
    if-eq v11, v12, :cond_8

    .line 95
    .line 96
    invoke-static {v4}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    if-eqz v11, :cond_7

    .line 101
    .line 102
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    move-object/from16 v11, p4

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_7
    invoke-static {v4}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    if-eqz v11, :cond_8

    .line 114
    .line 115
    move-object/from16 v11, p4

    .line 116
    .line 117
    invoke-virtual {v11, v9, v4}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    goto :goto_2

    .line 122
    :cond_8
    move-object/from16 v11, p4

    .line 123
    .line 124
    new-instance v9, Ljava/io/File;

    .line 125
    .line 126
    invoke-direct {v9, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    sget-object v4, Lcom/maxmpz/audioplayer/data/GenericFileProvider;->X:Ljava/util/HashMap;

    .line 130
    .line 131
    invoke-static {v9, v10}, Lׅ/ww0;->a(Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    :goto_2
    if-eqz v4, :cond_2

    .line 136
    .line 137
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-lt v4, v0, :cond_2

    .line 145
    .line 146
    :cond_9
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-lez v0, :cond_f

    .line 154
    .line 155
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    new-instance v0, Ljava/io/File;

    .line 163
    .line 164
    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    const-string v3, "shared-poweramp-streams.m3u8"

    .line 169
    .line 170
    invoke-direct {v0, p1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sget-object p1, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 174
    .line 175
    :try_start_0
    new-instance v3, Ljava/io/FileOutputStream;

    .line 176
    .line 177
    invoke-direct {v3, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 178
    .line 179
    .line 180
    :try_start_1
    new-instance v4, Ljava/io/OutputStreamWriter;

    .line 181
    .line 182
    invoke-direct {v4, v3, p1}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 183
    .line 184
    .line 185
    :try_start_2
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    :goto_3
    if-ge v8, p1, :cond_a

    .line 190
    .line 191
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    check-cast v9, Ljava/lang/String;

    .line 196
    .line 197
    invoke-virtual {v4, v9}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    const-string v9, "\r\n"

    .line 201
    .line 202
    invoke-virtual {v4, v9}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    add-int/lit8 v8, v8, 0x1

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :catchall_0
    move-exception v0

    .line 209
    move-object p1, v0

    .line 210
    goto :goto_5

    .line 211
    :cond_a
    sget-object p1, Lcom/maxmpz/audioplayer/data/GenericFileProvider;->X:Ljava/util/HashMap;

    .line 212
    .line 213
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-static {v0, p1}, Lׅ/ww0;->a(Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;

    .line 218
    .line 219
    .line 220
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 221
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 222
    .line 223
    .line 224
    :goto_4
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 225
    .line 226
    .line 227
    goto :goto_6

    .line 228
    :catchall_1
    move-exception v0

    .line 229
    move-object p1, v0

    .line 230
    move-object v4, v2

    .line 231
    goto :goto_5

    .line 232
    :catchall_2
    move-exception v0

    .line 233
    move-object p1, v0

    .line 234
    move-object v3, v2

    .line 235
    move-object v4, v3

    .line 236
    :goto_5
    :try_start_3
    const-string v0, "RestFilesBase"

    .line 237
    .line 238
    invoke-static {v0, v7, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 239
    .line 240
    .line 241
    if-eqz v4, :cond_b

    .line 242
    .line 243
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 244
    .line 245
    .line 246
    :cond_b
    if-eqz v3, :cond_c

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_c
    :goto_6
    if-eqz v2, :cond_f

    .line 250
    .line 251
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    goto :goto_7

    .line 255
    :catchall_3
    move-exception v0

    .line 256
    move-object p1, v0

    .line 257
    if-eqz v4, :cond_d

    .line 258
    .line 259
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 260
    .line 261
    .line 262
    :cond_d
    if-eqz v3, :cond_e

    .line 263
    .line 264
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 265
    .line 266
    .line 267
    :cond_e
    throw p1

    .line 268
    :cond_f
    :goto_7
    const-string p1, "audio/*"

    .line 269
    .line 270
    move-object/from16 v1, p5

    .line 271
    .line 272
    invoke-virtual {v1, p1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 273
    .line 274
    .line 275
    return-void
.end method

.method public w0(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 2

    .line 1
    invoke-interface {p0}, Lׅ/ae1;->g()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, v0, v1}, Lׅ/yy1;->В(Landroid/net/Uri;Ljava/lang/String;Z)Landroid/net/Uri$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final В(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZ)Landroid/database/Cursor;
    .locals 10

    .line 1
    move-object v9, p0

    .line 2
    check-cast v9, Lׅ/cg1;

    .line 3
    .line 4
    move-object v0, p1

    .line 5
    move-object v1, p2

    .line 6
    move-object v2, p3

    .line 7
    move-object v3, p4

    .line 8
    move v4, p5

    .line 9
    move/from16 v5, p6

    .line 10
    .line 11
    move/from16 v6, p7

    .line 12
    .line 13
    move/from16 v7, p8

    .line 14
    .line 15
    move/from16 v8, p9

    .line 16
    .line 17
    invoke-static/range {v0 .. v9}, Lׅ/mr;->w(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZLׅ/cg1;)Landroid/database/Cursor;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public К(Z)Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;
    .locals 14

    .line 1
    iget-object v1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    new-instance v8, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    array-length v0, v4

    .line 8
    mul-int/lit8 v0, v0, 0x5

    .line 9
    .line 10
    add-int/lit8 v0, v0, 0x40

    .line 11
    .line 12
    invoke-direct {v8, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v9, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 v10, 0x0

    .line 21
    move-object v2, p0

    .line 22
    move-object/from16 v3, p2

    .line 23
    .line 24
    move/from16 v5, p4

    .line 25
    .line 26
    move/from16 v6, p5

    .line 27
    .line 28
    move/from16 v7, p6

    .line 29
    .line 30
    invoke-virtual/range {v2 .. v10}, Lׅ/je1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    move-object v2, v9

    .line 35
    move-object v9, v8

    .line 36
    const/4 v10, 0x0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    goto/16 :goto_2

    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0}, Lׅ/je1;->h()[Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    move-object v2, p1

    .line 56
    move-object/from16 v3, p2

    .line 57
    .line 58
    invoke-virtual/range {v2 .. v8}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-nez v4, :cond_1

    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :cond_1
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 73
    .line 74
    .line 75
    return-object v10

    .line 76
    :cond_2
    :try_start_0
    iget-object v0, v1, Lׅ/bf1;->u:Lkotlin/Lazy;

    .line 77
    .line 78
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lׅ/zg1;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {v4, p1}, Lׅ/zg1;->В(Landroid/database/Cursor;Lcom/maxmpz/audioplayer/rest/RestProvider;)Lׅ/dx;

    .line 88
    .line 89
    .line 90
    move-result-object v0
    :try_end_0
    .catch Lׅ/ad; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    move-object v3, v10

    .line 92
    goto :goto_0

    .line 93
    :catch_0
    move-exception v0

    .line 94
    iget-object v3, v0, Lׅ/ad;->A:Lׅ/dx;

    .line 95
    .line 96
    move-object v13, v3

    .line 97
    move-object v3, v0

    .line 98
    move-object v0, v13

    .line 99
    :goto_0
    const/4 v5, 0x0

    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    iget v6, v0, Lׅ/dx;->A:I

    .line 103
    .line 104
    if-lez v6, :cond_7

    .line 105
    .line 106
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Lׅ/je1;->U()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    iget-object v7, v0, Lׅ/dx;->B:[J

    .line 114
    .line 115
    iget v8, v0, Lׅ/dx;->A:I

    .line 116
    .line 117
    invoke-static {v9, v6, v7, v5, v8}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-eqz v6, :cond_7

    .line 122
    .line 123
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->length()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    if-lez v6, :cond_7

    .line 128
    .line 129
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    move-object/from16 v7, p2

    .line 134
    .line 135
    invoke-virtual {p1, v7, v6, v10}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-lez v6, :cond_6

    .line 140
    .line 141
    if-eqz p8, :cond_4

    .line 142
    .line 143
    invoke-virtual {v1}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-virtual {v7}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    iget-object v8, v0, Lׅ/dx;->B:[J

    .line 152
    .line 153
    iget v9, v0, Lׅ/dx;->A:I

    .line 154
    .line 155
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    if-lez v9, :cond_4

    .line 159
    .line 160
    if-gtz v9, :cond_3

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_3
    new-instance v11, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    array-length v12, v8

    .line 166
    mul-int/lit8 v12, v12, 0x5

    .line 167
    .line 168
    add-int/lit8 v12, v12, 0x40

    .line 169
    .line 170
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 171
    .line 172
    .line 173
    const-string v12, "folder_file_id"

    .line 174
    .line 175
    invoke-static {v11, v12, v8, v5, v9}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 176
    .line 177
    .line 178
    move-result v5

    .line 179
    if-eqz v5, :cond_4

    .line 180
    .line 181
    invoke-virtual {v7}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    invoke-virtual {p1, v5, v7, v10}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    :cond_4
    :goto_1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    if-nez p1, :cond_5

    .line 197
    .line 198
    :goto_2
    return-object v10

    .line 199
    :cond_5
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 200
    .line 201
    .line 202
    :try_start_1
    invoke-virtual {v1, p1}, Lׅ/bf1;->H(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 209
    .line 210
    .line 211
    goto :goto_3

    .line 212
    :catchall_0
    move-exception v0

    .line 213
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 214
    .line 215
    .line 216
    throw v0

    .line 217
    :cond_6
    :goto_3
    move v5, v6

    .line 218
    :cond_7
    if-gtz v5, :cond_8

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_8
    move-object v10, v0

    .line 222
    :goto_4
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 223
    .line 224
    .line 225
    if-nez v3, :cond_9

    .line 226
    .line 227
    return-object v10

    .line 228
    :cond_9
    throw v3
.end method

.method public Р()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public р()I
    .locals 1

    .line 1
    const v0, 0x7f13000a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final у()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "album_art"

    .line 2
    .line 3
    return-object v0
.end method

.method public х(Landroid/net/Uri;)J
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
