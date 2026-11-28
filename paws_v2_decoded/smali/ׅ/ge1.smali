.class public final Lׅ/ge1;
.super Lׅ/fe1;
.source "_"


# instance fields
.field public final Р:Lׅ/au0;


# direct methods
.method public constructor <init>(Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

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
    iput-object p1, p0, Lׅ/ge1;->Р:Lׅ/au0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final J0(Lׅ/ls0;Landroid/net/Uri;Ljava/util/ArrayList;[Ljava/lang/String;Lׅ/cf1;)Lׅ/ls0;
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lׅ/yy1;->X(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long p2, v0, v2

    .line 12
    .line 13
    if-eqz p2, :cond_4

    .line 14
    .line 15
    const-string p2, "eq_presets"

    .line 16
    .line 17
    iput-object p2, p1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 18
    .line 19
    const-string p2, "eq_presets._id"

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p2, "=?"

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    if-eqz p4, :cond_3

    .line 37
    .line 38
    array-length p2, p4

    .line 39
    const/4 p3, 0x0

    .line 40
    :goto_0
    if-ge p3, p2, :cond_3

    .line 41
    .line 42
    const-string p5, "_display_name"

    .line 43
    .line 44
    aget-object v0, p4, p3

    .line 45
    .line 46
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p5

    .line 50
    if-eqz p5, :cond_0

    .line 51
    .line 52
    const-string p5, "REPLACE(REPLACE(eq_presets.name,\'<\',\'_\'),\'>\',\'_\')||\'.json\' AS _display_name"

    .line 53
    .line 54
    aput-object p5, p4, p3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const-string p5, "_size"

    .line 58
    .line 59
    aget-object v0, p4, p3

    .line 60
    .line 61
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p5

    .line 65
    if-eqz p5, :cond_1

    .line 66
    .line 67
    const-string p5, "length(share_blob) AS _size"

    .line 68
    .line 69
    aput-object p5, p4, p3

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    const-string p5, "_data"

    .line 73
    .line 74
    aget-object v0, p4, p3

    .line 75
    .line 76
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p5

    .line 80
    if-eqz p5, :cond_2

    .line 81
    .line 82
    const-string p5, "NULL AS _data"

    .line 83
    .line 84
    aput-object p5, p4, p3

    .line 85
    .line 86
    :cond_2
    :goto_1
    add-int/lit8 p3, p3, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    return-object p1

    .line 90
    :cond_4
    const/4 p1, 0x0

    .line 91
    return-object p1
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge1;->Р:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "eq_presets_file"

    .line 2
    .line 3
    return-object v0
.end method

.method public final j0()[Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "_display_name"

    .line 2
    .line 3
    const-string v1, "_size"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
