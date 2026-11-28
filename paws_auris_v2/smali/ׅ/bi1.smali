.class public final Lׅ/bi1;
.super Lׅ/ge;
.source "_"

# interfaces
.implements Lׅ/ph1;
.implements Lׅ/ai1;
.implements Lׅ/df1;
.implements Lׅ/pg1;


# instance fields
.field public final x:Lׅ/zh1;


# direct methods
.method public constructor <init>(Lׅ/bf1;)V
    .locals 8

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/zh1;

    .line 5
    .line 6
    const/4 v6, 0x0

    .line 7
    const-string v7, "uri"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const-string v4, "settings_search_history"

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v7}, Lׅ/zh1;-><init>(Lׅ/bf1;ZZLjava/lang/String;ZZLjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/bi1;->x:Lׅ/zh1;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final A0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;)Landroid/database/Cursor;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    iget-object v0, p0, Lׅ/bi1;->x:Lׅ/zh1;

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, Lׅ/zh1;->B(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;ZLׅ/xh1;)Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final E0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final G()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final N0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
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

.method public final R(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "type"

    .line 2
    .line 3
    return-object p1
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "settings"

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

.method public final v0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ls0;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;ILׅ/in1;)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string p1, "pref_search JOIN pref_search_fts ON docid=pref_search._id"

    .line 2
    .line 3
    iput-object p1, p3, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string p1, "pref_search_fts"

    .line 6
    .line 7
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p1, " MATCH ?"

    .line 11
    .line 12
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    if-eqz p5, :cond_7

    .line 16
    .line 17
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 p2, 0x1

    .line 22
    sub-int/2addr p1, p2

    .line 23
    const/4 p3, 0x0

    .line 24
    const/4 p6, 0x0

    .line 25
    const/4 p9, 0x0

    .line 26
    :goto_0
    if-gt p6, p1, :cond_5

    .line 27
    .line 28
    if-nez p9, :cond_0

    .line 29
    .line 30
    move p10, p6

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move p10, p1

    .line 33
    :goto_1
    invoke-virtual {p5, p10}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result p10

    .line 37
    const/16 v0, 0x20

    .line 38
    .line 39
    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 40
    .line 41
    .line 42
    move-result p10

    .line 43
    if-gtz p10, :cond_1

    .line 44
    .line 45
    const/4 p10, 0x1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    const/4 p10, 0x0

    .line 48
    :goto_2
    if-nez p9, :cond_3

    .line 49
    .line 50
    if-nez p10, :cond_2

    .line 51
    .line 52
    const/4 p9, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    add-int/lit8 p6, p6, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    if-nez p10, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    add-int/lit8 p1, p1, -0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_5
    :goto_3
    add-int/2addr p1, p2

    .line 64
    invoke-virtual {p5, p6, p1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-lez p2, :cond_6

    .line 77
    .line 78
    const-string p2, "*"

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    :cond_6
    invoke-virtual {p7, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_7
    const-string p1, ""

    .line 89
    .line 90
    invoke-virtual {p7, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    :goto_4
    const-string p1, "type"

    .line 94
    .line 95
    iput-object p1, p8, Lׅ/cf1;->B:Ljava/lang/String;

    .line 96
    .line 97
    return-object p4
.end method

.method public final w(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bi1;->x:Lׅ/zh1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lׅ/zh1;->А(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bi1;->x:Lׅ/zh1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lׅ/zh1;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
