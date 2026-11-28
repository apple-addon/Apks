.class public final Lׅ/mh1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/ig1;
.implements Lׅ/og1;
.implements Lׅ/cg1;


# static fields
.field public static final o:[Ljava/lang/String;


# instance fields
.field public final O:Lׅ/au0;

.field public final о:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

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
    sput-object v0, Lׅ/mh1;->o:[Ljava/lang/String;

    .line 8
    .line 9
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
    iput-object p1, p0, Lׅ/mh1;->O:Lׅ/au0;

    .line 10
    .line 11
    const-string p1, "raw_files AS folder_files"

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/mh1;->о:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f08085a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final H()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final I(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "raw_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final O(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "folder_files._id"

    .line 2
    .line 3
    return-object p1
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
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
    invoke-virtual/range {v0 .. v6}, Lׅ/mh1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/mh1;->o:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final V0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "raw_files AS folder_files,(SELECT album_tag AS album, artist_tag AS artist, NULL as path, NULL as thumb FROM raw_files WHERE _id=-2)"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string p1, "_id"

    .line 6
    .line 7
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 8
    .line 9
    sget-object p1, Lׅ/mh1;->o:[Ljava/lang/String;

    .line 10
    .line 11
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100ee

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
    iget-object v0, p0, Lׅ/mh1;->O:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "folder_files.name"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "title_tag"

    .line 11
    .line 12
    return-object v0
.end method

.method public final e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 13

    .line 1
    const/4 v0, 0x2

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
    const-string v4, "raw_files AS folder_files, (select -2 AS _id) AS albums, (select -2 AS _id) AS artists,(SELECT album_tag AS album, artist_tag AS artist, NULL as path, NULL as thumb FROM raw_files WHERE _id=-2)"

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

.method public final e1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NULL"

    .line 2
    .line 3
    return-object v0
.end method

.method public final f1()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->j1:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lׅ/a20;->b:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v0, "COALESCE(CASE artist_tag WHEN \'\' THEN NULL ELSE artist_tag END || CASE album_tag WHEN \'\' THEN \'\' ELSE \' - \' END, \'\') || album_tag"

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v0, "COALESCE(CASE artist_tag WHEN \'\' THEN NULL ELSE artist_tag END || \' - \', \'\') || album_tag"

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    const-string v0, "artist_tag||\' - \'||album_tag"

    .line 20
    .line 21
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "raw_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()[Ljava/lang/String;
    .locals 7

    .line 1
    const-string v5, "folder_id"

    .line 2
    .line 3
    const-string v6, "file_type"

    .line 4
    .line 5
    const-string v0, "folder_files._id"

    .line 6
    .line 7
    const-string v1, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 8
    .line 9
    const-string v2, "0"

    .line 10
    .line 11
    const-string v3, "cue_folder_id"

    .line 12
    .line 13
    const-string v4, "folder_id"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final h1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "-1 AS rating"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mh1;->о:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x1000003d

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "raw_files AS folder_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files.meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final p0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final q1(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "/raw_files"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, "/raw_files/"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f010829

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final synthetic v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final w0(Landroid/net/Uri;)Landroid/net/Uri;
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
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final К(Z)Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final Р()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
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

.method public final р()I
    .locals 1

    .line 1
    const v0, 0x7f130015

    .line 2
    .line 3
    .line 4
    return v0
.end method
