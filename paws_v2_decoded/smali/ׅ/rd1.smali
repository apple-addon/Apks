.class public abstract Lׅ/rd1;
.super Lׅ/he;
.source "_"

# interfaces
.implements Lׅ/gf1;
.implements Lׅ/mf1;
.implements Lׅ/ig1;
.implements Lׅ/pf1;
.implements Lׅ/vf1;
.implements Lׅ/if1;
.implements Lׅ/gg1;
.implements Lׅ/lg1;


# static fields
.field public static final K:[Ljava/lang/String;

.field public static final y:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "artists._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/rd1;->y:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "artist"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/rd1;->K:[Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public B0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NULL"

    .line 2
    .line 3
    return-object v0
.end method

.method public final C0()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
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
    const p3, 0x7f13001d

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
    const v0, 0x7f0800de

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public I0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "CASE artists._id WHEN 1000 THEN NULL ELSE artist END"

    .line 2
    .line 3
    return-object v0
.end method

.method public K()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    const/4 p4, 0x0

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-static/range {p1 .. p6}, Lׅ/th;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public O(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/tt0;->c(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Q()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists.created_at"

    .line 2
    .line 3
    return-object v0
.end method

.method public U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e2

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public Z0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SUBSTR(artist_sort,1,1) AS _artist_sort_az"

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artist"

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
    const-string p2, "  FROM folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id INNER JOIN artists ON artists._id=multi_artists.artist_id WHERE multi_artists.artist_id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC LIMIT 1"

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
    const/16 v0, 0x9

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
        0x7f08014f
        0x1
        0x0
        0x7f080154
        0x2
        0x0
    .end array-data
.end method

.method public f0(Lׅ/rg1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/pd1;

    .line 2
    .line 3
    return p1
.end method

.method public i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Unknown artist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final o(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    :cond_0
    const-string p3, "Unknown artist"

    .line 10
    .line 11
    :cond_1
    const-string p1, "music artist"

    .line 12
    .line 13
    invoke-static {p3, p1, p6, p7}, Lׅ/th;->Х(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public q0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    const-wide/16 p4, 0x0

    .line 2
    .line 3
    const/4 p6, -0x1

    .line 4
    move-object p1, p0

    .line 5
    move-wide p2, p8

    .line 6
    invoke-virtual/range {p1 .. p6}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "selected_artist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final t0()Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->d:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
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

.method public x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public Р()I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    return v0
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

.method public final у()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artist_art"

    .line 2
    .line 3
    return-object v0
.end method
