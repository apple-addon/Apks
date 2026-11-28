.class public final Lׅ/yg1;
.super Lׅ/je1;
.source "_"

# interfaces
.implements Lׅ/ph1;
.implements Lׅ/lg1;


# instance fields
.field public final C:I

.field public final O:Lׅ/au0;

.field public final c:I

.field public final o:Ljava/lang/String;

.field public final С:Lׅ/bf1;

.field public final о:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lׅ/bf1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/au0;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/yg1;->O:Lׅ/au0;

    .line 10
    .line 11
    const-string v0, "lyrics"

    .line 12
    .line 13
    iput-object v0, p0, Lׅ/yg1;->о:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lׅ/yg1;->o:Ljava/lang/String;

    .line 16
    .line 17
    const v0, 0x7f0803ad

    .line 18
    .line 19
    .line 20
    iput v0, p0, Lׅ/yg1;->C:I

    .line 21
    .line 22
    iput-object p1, p0, Lׅ/yg1;->С:Lׅ/bf1;

    .line 23
    .line 24
    const/4 p1, -0x1

    .line 25
    iput p1, p0, Lׅ/yg1;->c:I

    .line 26
    .line 27
    return-void
.end method

.method public static u1(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 6

    .line 1
    const-string v0, "cached_lyrics_id"

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0xf

    .line 8
    .line 9
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 10
    .line 11
    const-string v2, "DELETE"

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    aput-object v2, v1, v3

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    const-string v3, "FROM"

    .line 18
    .line 19
    aput-object v3, v1, v2

    .line 20
    .line 21
    const-string v2, "cached_lyrics"

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    aput-object v2, v1, v4

    .line 25
    .line 26
    const/4 v2, 0x3

    .line 27
    const-string v4, "WHERE"

    .line 28
    .line 29
    aput-object v4, v1, v2

    .line 30
    .line 31
    const-string v2, "NOT EXISTS"

    .line 32
    .line 33
    const/4 v5, 0x4

    .line 34
    aput-object v2, v1, v5

    .line 35
    .line 36
    const-string v2, "("

    .line 37
    .line 38
    const/4 v5, 0x5

    .line 39
    aput-object v2, v1, v5

    .line 40
    .line 41
    const-string v2, "SELECT"

    .line 42
    .line 43
    const/4 v5, 0x6

    .line 44
    aput-object v2, v1, v5

    .line 45
    .line 46
    const-string v2, "1"

    .line 47
    .line 48
    const/4 v5, 0x7

    .line 49
    aput-object v2, v1, v5

    .line 50
    .line 51
    const/16 v2, 0x8

    .line 52
    .line 53
    aput-object v3, v1, v2

    .line 54
    .line 55
    const-string v2, "folder_files"

    .line 56
    .line 57
    const/16 v3, 0x9

    .line 58
    .line 59
    aput-object v2, v1, v3

    .line 60
    .line 61
    const/16 v2, 0xa

    .line 62
    .line 63
    aput-object v4, v1, v2

    .line 64
    .line 65
    const/16 v2, 0xb

    .line 66
    .line 67
    aput-object v0, v1, v2

    .line 68
    .line 69
    const-string v0, "="

    .line 70
    .line 71
    const/16 v2, 0xc

    .line 72
    .line 73
    aput-object v0, v1, v2

    .line 74
    .line 75
    const-string v0, "cached_lyrics._id"

    .line 76
    .line 77
    const/16 v2, 0xd

    .line 78
    .line 79
    aput-object v0, v1, v2

    .line 80
    .line 81
    const-string v0, ")"

    .line 82
    .line 83
    const/16 v2, 0xe

    .line 84
    .line 85
    aput-object v0, v1, v2

    .line 86
    .line 87
    invoke-static {v1}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public static final v1(IZ)[Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lׅ/kx1;->y:[Ljava/lang/String;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public final A()[I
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
        0x7f0809cc
        -0x1
        0x0
        0x7f080004
        0x0
        0x0
        0x7f08036c
        0x1
        0x0
    .end array-data
.end method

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
    const/16 v0, 0xe

    .line 2
    .line 3
    return v0
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 0

    .line 1
    new-instance p1, Lׅ/ip;

    .line 2
    .line 3
    invoke-direct {p1}, Lׅ/ip;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final E0()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/yg1;->C:I

    .line 2
    .line 3
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->i1:Lׅ/pt1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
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
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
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
    iget-object v0, p0, Lׅ/yg1;->O:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yg1;->о:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yg1;->С:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/yg1;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final k0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    new-instance p1, Lׅ/ip;

    .line 2
    .line 3
    invoke-direct {p1}, Lׅ/ip;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yg1;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->i1:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final u([I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x1

    .line 3
    aput v1, p1, v0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    aput v0, p1, v0

    .line 7
    .line 8
    return-void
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

.method public final К(Z)Lׅ/rg1;
    .locals 0

    .line 1
    new-instance p1, Lׅ/ip;

    .line 2
    .line 3
    invoke-direct {p1}, Lׅ/ip;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p2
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
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method
