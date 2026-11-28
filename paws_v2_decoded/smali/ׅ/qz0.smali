.class public final Lׅ/qz0;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static A(Lׅ/x10;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/x10;->Н:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/x10;->Р:Lׅ/ci0;

    .line 4
    .line 5
    iget v1, v1, Lׅ/zf0;->А:I

    .line 6
    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/x10;->P:Lׅ/ci0;

    .line 10
    .line 11
    iget v1, v1, Lׅ/zf0;->А:I

    .line 12
    .line 13
    if-gtz v1, :cond_6

    .line 14
    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v0, v1}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x6

    .line 30
    if-ge v4, v6, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/16 v4, 0x1f

    .line 34
    .line 35
    invoke-static {v0, v4, v5, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-lez v4, :cond_4

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    add-int/lit8 v6, v6, -0x4

    .line 46
    .line 47
    if-lt v4, v6, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    sub-int/2addr v6, v1

    .line 55
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    const/16 v6, 0x5f

    .line 60
    .line 61
    if-eq v1, v6, :cond_3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-virtual {v0, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    :cond_4
    :goto_0
    if-eqz v2, :cond_6

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_5

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_5
    const/16 v0, 0xff

    .line 77
    .line 78
    if-eq v3, v0, :cond_6

    .line 79
    .line 80
    invoke-static {p0, v5}, Lׅ/qz0;->p(Lׅ/x10;Z)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    :goto_1
    return-void
.end method

.method public static B(Lׅ/x10;Ljava/lang/String;I)Z
    .locals 1

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/qz0;->О(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    const-string p2, "com.maxmpz.audioplayer/output.usbx"

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lׅ/x10;->m:Lׅ/zh0;

    .line 21
    .line 22
    iget-boolean p1, p0, Lׅ/hh;->А:Z

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    invoke-virtual {p0, p1}, Lׅ/hh;->у(Z)V

    .line 28
    .line 29
    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static H(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x6

    .line 5
    invoke-static {p0, v0, v1, v2}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    const/16 v4, 0x5f

    .line 13
    .line 14
    invoke-static {p0, v4, v0, v3}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v5, 0x0

    .line 19
    if-le v3, v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    add-int/lit8 v6, v6, -0x2

    .line 26
    .line 27
    if-ge v3, v6, :cond_1

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    add-int/lit8 p1, p1, -0x1

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-ne p1, v4, :cond_1

    .line 42
    .line 43
    :cond_0
    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object p0, v5

    .line 49
    :goto_0
    if-eqz p0, :cond_3

    .line 50
    .line 51
    sget-object p1, Lׅ/pl2;->Х:[Ljava/lang/String;

    .line 52
    .line 53
    :goto_1
    if-ge v1, v2, :cond_3

    .line 54
    .line 55
    aget-object v0, p1, v1

    .line 56
    .line 57
    invoke-static {v0, p0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    if-le v3, v4, :cond_2

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    sub-int/2addr v3, v4

    .line 84
    add-int/lit8 v3, v3, -0x1

    .line 85
    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    const/16 v4, 0x2e

    .line 91
    .line 92
    if-ne v3, v4, :cond_2

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    return-object v5
.end method

.method public static K(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x6

    .line 2
    const/16 v1, 0x5f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p0, v1, v2, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-gez v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-object p0

    .line 45
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public static final P(Ljava/lang/String;Z)Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/4 v3, 0x6

    .line 5
    const/4 v4, 0x0

    .line 6
    if-ge v1, v3, :cond_3

    .line 7
    .line 8
    const-string v3, "com.maxmpz.audioplayer/output.cc"

    .line 9
    .line 10
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    const/4 v6, 0x5

    .line 15
    if-nez v5, :cond_0

    .line 16
    .line 17
    if-ne v1, v6, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    if-ne v1, v6, :cond_2

    .line 26
    .line 27
    :cond_1
    invoke-static {p0, v4, v1, p1}, Lׅ/qz0;->р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    or-int/2addr v2, v3

    .line 32
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    sget-object v1, Lׅ/z10;->Н:Lׅ/z10;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lׅ/z10;->i()Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    :cond_4
    :goto_1
    if-ge v0, v5, :cond_5

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    check-cast v6, Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v3, v6, v4}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-static {v7, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_4

    .line 71
    .line 72
    invoke-static {v6}, Lׅ/qz0;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-static {v7}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    invoke-static {v6}, Lׅ/qz0;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-static {p0, v6, v7, p1}, Lׅ/qz0;->р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    or-int/2addr v2, v6

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    return v2
.end method

.method public static X()Ljava/util/LinkedHashSet;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v0, v2}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    sget-object v2, Lׅ/m30;->у:Ljava/io/File;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-eqz v2, :cond_3

    .line 22
    .line 23
    array-length v3, v2

    .line 24
    const/4 v4, 0x0

    .line 25
    :goto_1
    if-ge v4, v3, :cond_3

    .line 26
    .line 27
    aget-object v5, v2, v4

    .line 28
    .line 29
    const-string v6, "foutp-"

    .line 30
    .line 31
    invoke-static {v5, v6}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_2

    .line 36
    .line 37
    const/4 v6, 0x6

    .line 38
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-static {v5, v1}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    if-eqz v6, :cond_2

    .line 47
    .line 48
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_1

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    invoke-static {v5, v1}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    const/16 v7, 0xff

    .line 60
    .line 61
    if-eq v6, v7, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0, v5}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    return-object v0
.end method

.method public static p(Lׅ/x10;Z)Z
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/x10;->C:Lׅ/zh0;

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/x10;->e:Lׅ/ci0;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/x10;->s:Lׅ/zh0;

    .line 8
    .line 9
    iget-object v4, v0, Lׅ/x10;->j:Lׅ/ci0;

    .line 10
    .line 11
    iget-object v5, v0, Lׅ/x10;->p:Lׅ/ci0;

    .line 12
    .line 13
    iget-object v6, v0, Lׅ/x10;->H:Lׅ/ci0;

    .line 14
    .line 15
    iget-object v7, v0, Lׅ/x10;->р:Lׅ/ci0;

    .line 16
    .line 17
    iget-object v8, v0, Lׅ/x10;->P:Lׅ/ci0;

    .line 18
    .line 19
    iget-object v9, v0, Lׅ/x10;->Р:Lׅ/ci0;

    .line 20
    .line 21
    const/high16 v10, 0x100000

    .line 22
    .line 23
    invoke-static {v10}, Lׅ/pl2;->l(I)I

    .line 24
    .line 25
    .line 26
    move-result v10

    .line 27
    iget-object v11, v0, Lׅ/x10;->Н:Ljava/lang/String;

    .line 28
    .line 29
    const/4 v12, 0x1

    .line 30
    invoke-static {v11, v12}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v13

    .line 34
    invoke-static {v11, v12}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 35
    .line 36
    .line 37
    move-result v11

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0, v12}, Lׅ/m30;->К(Z)Ljava/util/LinkedHashMap;

    .line 41
    .line 42
    .line 43
    move-result-object v14

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v14, 0x0

    .line 46
    :goto_0
    invoke-virtual {v0}, Lׅ/m30;->А()Z

    .line 47
    .line 48
    .line 49
    const-string v15, "com.maxmpz.audioplayer/output.athd"

    .line 50
    .line 51
    invoke-virtual {v15, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v15

    .line 55
    const-string v12, "com.maxmpz.audioplayer/output.at"

    .line 56
    .line 57
    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v12

    .line 61
    move/from16 p1, v12

    .line 62
    .line 63
    const-string v12, "com.maxmpz.audioplayer/output.cc"

    .line 64
    .line 65
    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    move/from16 v17, v12

    .line 70
    .line 71
    sget-object v12, Lׅ/jz0;->X:Lׅ/jz0;

    .line 72
    .line 73
    invoke-virtual {v12, v11, v13}, Lׅ/jz0;->B(ILjava/lang/String;)Lׅ/jz0;

    .line 74
    .line 75
    .line 76
    move-result-object v12

    .line 77
    move/from16 v18, v15

    .line 78
    .line 79
    iget v15, v12, Lׅ/jz0;->B:I

    .line 80
    .line 81
    invoke-virtual {v9, v15}, Lׅ/zf0;->у(I)V

    .line 82
    .line 83
    .line 84
    iget v15, v12, Lׅ/jz0;->А:I

    .line 85
    .line 86
    invoke-virtual {v8, v15}, Lׅ/zf0;->у(I)V

    .line 87
    .line 88
    .line 89
    iget v15, v12, Lׅ/jz0;->A:I

    .line 90
    .line 91
    invoke-virtual {v7, v15}, Lׅ/zf0;->у(I)V

    .line 92
    .line 93
    .line 94
    iget v15, v12, Lׅ/jz0;->В:I

    .line 95
    .line 96
    invoke-virtual {v6, v15}, Lׅ/zf0;->у(I)V

    .line 97
    .line 98
    .line 99
    iget v12, v12, Lׅ/jz0;->х:I

    .line 100
    .line 101
    invoke-virtual {v5, v12}, Lׅ/zf0;->у(I)V

    .line 102
    .line 103
    .line 104
    const/16 v12, 0x1d

    .line 105
    .line 106
    const/4 v15, 0x0

    .line 107
    if-eqz v18, :cond_2

    .line 108
    .line 109
    invoke-virtual {v4, v10}, Lׅ/zf0;->у(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v15}, Lׅ/hh;->у(Z)V

    .line 113
    .line 114
    .line 115
    sget-boolean v19, Lׅ/p31;->у:Z

    .line 116
    .line 117
    if-eqz v19, :cond_1

    .line 118
    .line 119
    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 120
    .line 121
    if-lt v15, v12, :cond_1

    .line 122
    .line 123
    const/16 v15, 0xff0

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_1
    const v15, 0x5500ff0

    .line 127
    .line 128
    .line 129
    :goto_1
    invoke-virtual {v2, v15}, Lׅ/zf0;->у(I)V

    .line 130
    .line 131
    .line 132
    :cond_2
    const-string v15, "com.maxmpz.audioplayer/output.usbx"

    .line 133
    .line 134
    invoke-virtual {v15, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v15

    .line 138
    if-eqz v15, :cond_3

    .line 139
    .line 140
    invoke-virtual {v4, v10}, Lׅ/zf0;->у(I)V

    .line 141
    .line 142
    .line 143
    const/4 v4, 0x1

    .line 144
    invoke-virtual {v3, v4}, Lׅ/hh;->у(Z)V

    .line 145
    .line 146
    .line 147
    const v3, 0xff00ff0

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, v3}, Lׅ/zf0;->у(I)V

    .line 151
    .line 152
    .line 153
    invoke-static {v0, v13, v11}, Lׅ/qz0;->B(Lׅ/x10;Ljava/lang/String;I)Z

    .line 154
    .line 155
    .line 156
    :cond_3
    const/16 v2, 0x19

    .line 157
    .line 158
    const/16 v3, 0x18

    .line 159
    .line 160
    const/4 v10, 0x3

    .line 161
    const/16 v13, 0x1c

    .line 162
    .line 163
    const/4 v15, 0x2

    .line 164
    if-eqz v17, :cond_5

    .line 165
    .line 166
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 167
    .line 168
    if-lt v12, v13, :cond_4

    .line 169
    .line 170
    sget-boolean v12, Lׅ/p31;->В:Z

    .line 171
    .line 172
    if-eqz v12, :cond_4

    .line 173
    .line 174
    const/16 v12, 0x708

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_4
    const/16 v12, 0x5dc

    .line 178
    .line 179
    :goto_2
    const/16 v4, 0x1f4

    .line 180
    .line 181
    invoke-virtual {v5, v4}, Lׅ/zf0;->у(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v9, v12}, Lׅ/zf0;->у(I)V

    .line 185
    .line 186
    .line 187
    const/4 v4, 0x0

    .line 188
    invoke-virtual {v1, v4}, Lׅ/hh;->у(Z)V

    .line 189
    .line 190
    .line 191
    const/4 v4, 0x1

    .line 192
    invoke-virtual {v0, v4}, Lׅ/x10;->e(Z)V

    .line 193
    .line 194
    .line 195
    iget-object v5, v0, Lׅ/x10;->о:Lׅ/zh0;

    .line 196
    .line 197
    invoke-virtual {v5, v4}, Lׅ/hh;->у(Z)V

    .line 198
    .line 199
    .line 200
    iget-object v5, v0, Lׅ/x10;->c:Lׅ/zh0;

    .line 201
    .line 202
    invoke-virtual {v5, v4}, Lׅ/hh;->у(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v8, v4}, Lׅ/zf0;->у(I)V

    .line 206
    .line 207
    .line 208
    const/4 v4, -0x1

    .line 209
    invoke-virtual {v7, v4}, Lׅ/zf0;->у(I)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6, v4}, Lׅ/zf0;->у(I)V

    .line 213
    .line 214
    .line 215
    const/4 v4, 0x1

    .line 216
    const/4 v5, 0x0

    .line 217
    const/4 v6, 0x1

    .line 218
    goto :goto_5

    .line 219
    :cond_5
    if-eqz p1, :cond_c

    .line 220
    .line 221
    if-ne v11, v10, :cond_7

    .line 222
    .line 223
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 224
    .line 225
    const/16 v5, 0x17

    .line 226
    .line 227
    if-lt v4, v5, :cond_7

    .line 228
    .line 229
    if-ge v4, v13, :cond_7

    .line 230
    .line 231
    sget-boolean v5, Lׅ/p31;->В:Z

    .line 232
    .line 233
    if-eqz v5, :cond_6

    .line 234
    .line 235
    if-lt v4, v3, :cond_6

    .line 236
    .line 237
    if-le v4, v2, :cond_7

    .line 238
    .line 239
    :cond_6
    const/4 v4, 0x1

    .line 240
    goto :goto_3

    .line 241
    :cond_7
    const/4 v4, 0x0

    .line 242
    :goto_3
    if-ne v11, v15, :cond_9

    .line 243
    .line 244
    sget-boolean v5, Lׅ/p31;->у:Z

    .line 245
    .line 246
    if-eqz v5, :cond_8

    .line 247
    .line 248
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 249
    .line 250
    const/16 v6, 0x1a

    .line 251
    .line 252
    if-eq v5, v6, :cond_9

    .line 253
    .line 254
    :cond_8
    sget-boolean v5, Lׅ/p31;->B:Z

    .line 255
    .line 256
    if-eqz v5, :cond_9

    .line 257
    .line 258
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 259
    .line 260
    if-lt v5, v3, :cond_9

    .line 261
    .line 262
    if-lt v5, v13, :cond_a

    .line 263
    .line 264
    :cond_9
    if-ne v11, v15, :cond_b

    .line 265
    .line 266
    sget-boolean v5, Lׅ/p31;->p:Z

    .line 267
    .line 268
    if-eqz v5, :cond_b

    .line 269
    .line 270
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 271
    .line 272
    const/16 v6, 0x1a

    .line 273
    .line 274
    if-ne v5, v6, :cond_b

    .line 275
    .line 276
    :cond_a
    const/4 v4, 0x0

    .line 277
    const/4 v5, 0x1

    .line 278
    :goto_4
    const/4 v6, 0x0

    .line 279
    goto :goto_5

    .line 280
    :cond_b
    move v5, v4

    .line 281
    const/4 v4, 0x0

    .line 282
    goto :goto_4

    .line 283
    :cond_c
    const/4 v4, 0x0

    .line 284
    const/4 v5, 0x0

    .line 285
    goto :goto_4

    .line 286
    :goto_5
    sget-object v7, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 287
    .line 288
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 289
    .line 290
    .line 291
    move-result v7

    .line 292
    if-eqz v7, :cond_e

    .line 293
    .line 294
    if-eqz v11, :cond_d

    .line 295
    .line 296
    if-ne v11, v10, :cond_e

    .line 297
    .line 298
    :cond_d
    const/4 v5, 0x0

    .line 299
    const/4 v6, 0x1

    .line 300
    :cond_e
    invoke-virtual {v1, v5}, Lׅ/hh;->у(Z)V

    .line 301
    .line 302
    .line 303
    if-eqz v18, :cond_10

    .line 304
    .line 305
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 306
    .line 307
    if-eqz v1, :cond_10

    .line 308
    .line 309
    if-eq v11, v15, :cond_10

    .line 310
    .line 311
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 312
    .line 313
    if-eq v1, v3, :cond_f

    .line 314
    .line 315
    if-ne v1, v2, :cond_10

    .line 316
    .line 317
    :cond_f
    const/4 v6, 0x1

    .line 318
    :cond_10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 319
    .line 320
    if-ne v1, v13, :cond_11

    .line 321
    .line 322
    if-eqz v18, :cond_11

    .line 323
    .line 324
    if-nez v11, :cond_11

    .line 325
    .line 326
    sget-object v2, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 327
    .line 328
    const-string v3, "mt"

    .line 329
    .line 330
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    if-eqz v2, :cond_11

    .line 335
    .line 336
    const v2, 0x17700

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v2}, Lׅ/x10;->f(I)V

    .line 340
    .line 341
    .line 342
    :cond_11
    sget-boolean v2, Lׅ/p31;->В:Z

    .line 343
    .line 344
    if-eqz v2, :cond_12

    .line 345
    .line 346
    const/16 v3, 0x1a

    .line 347
    .line 348
    if-ne v1, v3, :cond_12

    .line 349
    .line 350
    if-eqz v18, :cond_12

    .line 351
    .line 352
    if-ne v11, v15, :cond_12

    .line 353
    .line 354
    const/4 v6, 0x1

    .line 355
    :cond_12
    if-eqz v18, :cond_15

    .line 356
    .line 357
    const/16 v3, 0x1d

    .line 358
    .line 359
    if-lt v1, v3, :cond_15

    .line 360
    .line 361
    const/16 v3, 0x1e

    .line 362
    .line 363
    if-gt v1, v3, :cond_15

    .line 364
    .line 365
    if-eqz v11, :cond_13

    .line 366
    .line 367
    if-eq v11, v10, :cond_13

    .line 368
    .line 369
    if-ne v11, v15, :cond_15

    .line 370
    .line 371
    :cond_13
    sget-boolean v3, Lׅ/p31;->p:Z

    .line 372
    .line 373
    if-nez v3, :cond_14

    .line 374
    .line 375
    sget-boolean v3, Lׅ/p31;->А:Z

    .line 376
    .line 377
    if-eqz v3, :cond_15

    .line 378
    .line 379
    :cond_14
    if-nez v2, :cond_15

    .line 380
    .line 381
    sget-boolean v3, Lׅ/p31;->A:Z

    .line 382
    .line 383
    if-nez v3, :cond_15

    .line 384
    .line 385
    :goto_6
    const/4 v3, 0x1

    .line 386
    goto :goto_9

    .line 387
    :cond_15
    const v3, 0xbb80

    .line 388
    .line 389
    .line 390
    if-lt v1, v13, :cond_1a

    .line 391
    .line 392
    if-eqz v18, :cond_18

    .line 393
    .line 394
    if-eqz v2, :cond_17

    .line 395
    .line 396
    if-eq v11, v15, :cond_16

    .line 397
    .line 398
    if-eq v11, v10, :cond_16

    .line 399
    .line 400
    invoke-virtual {v0, v3}, Lׅ/x10;->f(I)V

    .line 401
    .line 402
    .line 403
    :cond_16
    const/4 v3, 0x1

    .line 404
    if-ne v11, v3, :cond_18

    .line 405
    .line 406
    invoke-virtual {v0, v3}, Lׅ/x10;->e(Z)V

    .line 407
    .line 408
    .line 409
    const/16 v16, 0x1

    .line 410
    .line 411
    :goto_7
    const/4 v3, 0x1

    .line 412
    goto :goto_8

    .line 413
    :cond_17
    sget-boolean v5, Lׅ/p31;->К:Z

    .line 414
    .line 415
    if-eqz v5, :cond_18

    .line 416
    .line 417
    if-eq v11, v15, :cond_18

    .line 418
    .line 419
    if-eq v11, v10, :cond_18

    .line 420
    .line 421
    invoke-virtual {v0, v3}, Lׅ/x10;->f(I)V

    .line 422
    .line 423
    .line 424
    :cond_18
    move/from16 v16, v6

    .line 425
    .line 426
    goto :goto_7

    .line 427
    :goto_8
    if-eq v11, v3, :cond_19

    .line 428
    .line 429
    const/4 v5, 0x4

    .line 430
    if-eq v11, v5, :cond_19

    .line 431
    .line 432
    move/from16 v3, v16

    .line 433
    .line 434
    goto :goto_9

    .line 435
    :cond_19
    invoke-virtual {v0, v3}, Lׅ/x10;->e(Z)V

    .line 436
    .line 437
    .line 438
    goto :goto_6

    .line 439
    :cond_1a
    const/16 v5, 0x1a

    .line 440
    .line 441
    if-lt v1, v5, :cond_1b

    .line 442
    .line 443
    sget-boolean v5, Lׅ/p31;->у:Z

    .line 444
    .line 445
    if-eqz v5, :cond_1b

    .line 446
    .line 447
    const-string v5, "LM-G710"

    .line 448
    .line 449
    sget-object v7, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 450
    .line 451
    invoke-static {v5, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    if-eqz v5, :cond_1b

    .line 456
    .line 457
    if-nez v11, :cond_1b

    .line 458
    .line 459
    invoke-virtual {v0, v3}, Lׅ/x10;->f(I)V

    .line 460
    .line 461
    .line 462
    :cond_1b
    move v3, v6

    .line 463
    :goto_9
    if-nez v11, :cond_1c

    .line 464
    .line 465
    sget-boolean v5, Lׅ/p31;->B:Z

    .line 466
    .line 467
    if-eqz v5, :cond_1c

    .line 468
    .line 469
    if-eqz v18, :cond_1c

    .line 470
    .line 471
    iget-object v5, v0, Lׅ/x10;->С:Lׅ/zh0;

    .line 472
    .line 473
    const/4 v6, 0x1

    .line 474
    invoke-virtual {v5, v6}, Lׅ/hh;->у(Z)V

    .line 475
    .line 476
    .line 477
    :cond_1c
    if-eqz v11, :cond_1d

    .line 478
    .line 479
    if-ne v11, v15, :cond_1e

    .line 480
    .line 481
    :cond_1d
    if-eqz v18, :cond_1e

    .line 482
    .line 483
    sget-boolean v5, Lׅ/r9;->А:Z

    .line 484
    .line 485
    if-eqz v5, :cond_1e

    .line 486
    .line 487
    if-nez v2, :cond_1e

    .line 488
    .line 489
    const/4 v4, 0x1

    .line 490
    :cond_1e
    if-ne v1, v13, :cond_1f

    .line 491
    .line 492
    if-eqz v18, :cond_1f

    .line 493
    .line 494
    sget-boolean v1, Lׅ/p31;->A:Z

    .line 495
    .line 496
    if-nez v1, :cond_1f

    .line 497
    .line 498
    sget-boolean v1, Lׅ/p31;->Х:Z

    .line 499
    .line 500
    if-nez v1, :cond_1f

    .line 501
    .line 502
    if-nez v2, :cond_1f

    .line 503
    .line 504
    sget-boolean v1, Lׅ/p31;->А:Z

    .line 505
    .line 506
    if-nez v1, :cond_1f

    .line 507
    .line 508
    const/4 v4, 0x1

    .line 509
    :cond_1f
    iget-object v1, v0, Lׅ/x10;->o:Lׅ/zh0;

    .line 510
    .line 511
    invoke-virtual {v1, v4}, Lׅ/hh;->у(Z)V

    .line 512
    .line 513
    .line 514
    iget-object v1, v0, Lׅ/x10;->О:Lׅ/zh0;

    .line 515
    .line 516
    invoke-virtual {v1, v3}, Lׅ/hh;->у(Z)V

    .line 517
    .line 518
    .line 519
    if-eqz v14, :cond_20

    .line 520
    .line 521
    const/4 v4, 0x0

    .line 522
    invoke-virtual {v0, v4}, Lׅ/m30;->К(Z)Ljava/util/LinkedHashMap;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    invoke-virtual {v14, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    const/16 v16, 0x1

    .line 531
    .line 532
    xor-int/lit8 v0, v0, 0x1

    .line 533
    .line 534
    return v0

    .line 535
    :cond_20
    const/16 v16, 0x1

    .line 536
    .line 537
    return v16
.end method

.method public static x(I)Ljava/lang/String;
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    const-string v2, "mt"

    .line 6
    .line 7
    const/16 v3, 0x1c

    .line 8
    .line 9
    if-ge v0, v3, :cond_0

    .line 10
    .line 11
    sget-object v4, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v4, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-nez v4, :cond_4

    .line 18
    .line 19
    :cond_0
    if-ne v0, v3, :cond_1

    .line 20
    .line 21
    sget-boolean v3, Lׅ/p31;->К:Z

    .line 22
    .line 23
    if-nez v3, :cond_4

    .line 24
    .line 25
    :cond_1
    sget-boolean v3, Lׅ/p31;->Х:Z

    .line 26
    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    const-string v3, "Mi A1"

    .line 30
    .line 31
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_4

    .line 38
    .line 39
    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v3, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_4

    .line 46
    .line 47
    :cond_2
    sget-boolean v2, Lׅ/p31;->х:Z

    .line 48
    .line 49
    if-nez v2, :cond_4

    .line 50
    .line 51
    if-eq v0, v1, :cond_4

    .line 52
    .line 53
    const/16 v2, 0x1b

    .line 54
    .line 55
    if-eq v0, v2, :cond_4

    .line 56
    .line 57
    invoke-static {}, Lׅ/tt0;->А()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_4

    .line 62
    .line 63
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 64
    .line 65
    const-string v3, "Shanling"

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    const-string v3, "ONIX"

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const/4 v2, 0x0

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    :goto_0
    const/4 v2, 0x1

    .line 85
    :goto_1
    const/4 v3, 0x5

    .line 86
    if-ne v3, p0, :cond_5

    .line 87
    .line 88
    const-string p0, "com.maxmpz.audioplayer/output.cc"

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_5
    if-nez v2, :cond_8

    .line 92
    .line 93
    const/4 v2, 0x3

    .line 94
    if-ne p0, v2, :cond_6

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_6
    const/4 v2, 0x2

    .line 98
    if-ne p0, v2, :cond_7

    .line 99
    .line 100
    if-lt v0, v1, :cond_7

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_7
    const-string p0, "com.maxmpz.audioplayer/output.osl"

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_8
    :goto_2
    const-string p0, "com.maxmpz.audioplayer/output.at"

    .line 107
    .line 108
    return-object p0
.end method

.method public static y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lׅ/vp0;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "_"

    .line 6
    .line 7
    invoke-static {p0, v0, p1, v0}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final А()Z
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/qz0;->О(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-static {}, Lׅ/qz0;->X()Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/4 v4, 0x1

    .line 36
    invoke-static {v2, v4}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-static {v2, v4}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-static {v3, v5, v2}, Lׅ/qz0;->B(Lׅ/x10;Ljava/lang/String;I)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    or-int/2addr v1, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return v1
.end method

.method public static final В()Z
    .locals 8

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_3

    .line 7
    .line 8
    const/16 v1, 0x25

    .line 9
    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const-string v0, "HONOR"

    .line 14
    .line 15
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v0, 0x1

    .line 25
    invoke-static {v0}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    :cond_2
    :goto_0
    if-ge v4, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    check-cast v5, Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {v5, v0}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    const-string v7, "com.maxmpz.audioplayer/output.athd"

    .line 49
    .line 50
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    invoke-static {v5}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    iget-object v5, v5, Lׅ/x10;->a:Lׅ/ci0;

    .line 61
    .line 62
    iget v6, v5, Lׅ/zf0;->А:I

    .line 63
    .line 64
    const/4 v7, 0x2

    .line 65
    if-ne v6, v7, :cond_2

    .line 66
    .line 67
    const/4 v2, -0x1

    .line 68
    invoke-virtual {v5, v2}, Lׅ/zf0;->у(I)V

    .line 69
    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    :goto_1
    return v2
.end method

.method public static К(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x6

    .line 2
    const/16 v1, 0x5f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p0, v1, v2, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    if-lt v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-gez v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-object v1

    .line 45
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public static Н(Ljava/lang/String;Z)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v2, 0x5f

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eq p1, v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    const/4 v0, 0x6

    .line 24
    const/16 v3, 0x1f

    .line 25
    .line 26
    invoke-static {p0, v3, p1, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    add-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    invoke-static {p0, v2, p1, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-le v0, p1, :cond_4

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    add-int/lit8 p1, p1, -0x1

    .line 43
    .line 44
    if-lt v0, p1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    add-int/lit8 p1, v0, 0x1

    .line 48
    .line 49
    invoke-static {p0, v2, p1, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-gt v1, v0, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {p0, p1, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    invoke-static {p0}, Lׅ/cz0;->у(I)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    return p0

    .line 71
    :cond_4
    :goto_0
    const/16 p0, 0xff

    .line 72
    .line 73
    return p0
.end method

.method public static final О(I)Z
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/p31;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const/16 v0, 0x21

    .line 6
    .line 7
    if-lt p0, v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "HONOR"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->X(Ljava/lang/String;Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    sget-boolean v0, Lׅ/p31;->А:Z

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    :cond_0
    const/16 v0, 0x24

    .line 24
    .line 25
    if-lt p0, v0, :cond_1

    .line 26
    .line 27
    sget-boolean p0, Lׅ/p31;->В:Z

    .line 28
    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 35
    return p0
.end method

.method public static final Р(Z)Z
    .locals 7

    .line 1
    sget-object v0, Lׅ/pl2;->Х:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x6

    .line 8
    if-ge v2, v5, :cond_2

    .line 9
    .line 10
    aget-object v5, v0, v2

    .line 11
    .line 12
    invoke-static {v5, p0}, Lׅ/qz0;->P(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-nez v5, :cond_1

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    const/4 v3, 0x1

    .line 24
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    const/4 p0, 0x0

    .line 28
    const/4 v0, 0x0

    .line 29
    :goto_3
    if-ge p0, v5, :cond_5

    .line 30
    .line 31
    invoke-static {p0}, Lׅ/qz0;->x(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-static {p0, v2, v6}, Lׅ/z10;->j(ILjava/lang/String;Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_4

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    goto :goto_4

    .line 45
    :cond_3
    const/4 v0, 0x0

    .line 46
    goto :goto_5

    .line 47
    :cond_4
    :goto_4
    const/4 v0, 0x1

    .line 48
    :goto_5
    add-int/lit8 p0, p0, 0x1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_5
    if-nez v0, :cond_7

    .line 52
    .line 53
    if-eqz v3, :cond_6

    .line 54
    .line 55
    goto :goto_6

    .line 56
    :cond_6
    return v1

    .line 57
    :cond_7
    :goto_6
    return v4
.end method

.method public static Х(Z)Ljava/util/ArrayList;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lׅ/pl2;->Х:[Ljava/lang/String;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    const/4 v4, 0x6

    .line 11
    if-ge v3, v4, :cond_3

    .line 12
    .line 13
    aget-object v5, v1, v3

    .line 14
    .line 15
    const-string v6, "com.maxmpz.audioplayer/output.cc"

    .line 16
    .line 17
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    if-eqz v6, :cond_0

    .line 22
    .line 23
    const-string v4, "chromecast"

    .line 24
    .line 25
    invoke-static {v5, v4}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_0
    const/4 v6, 0x0

    .line 34
    :goto_1
    if-ge v6, v4, :cond_2

    .line 35
    .line 36
    const/4 v7, 0x5

    .line 37
    if-eq v6, v7, :cond_1

    .line 38
    .line 39
    invoke-static {v6}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    invoke-static {v5, v7}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    if-eqz p0, :cond_8

    .line 57
    .line 58
    sget-object p0, Lׅ/z10;->Н:Lׅ/z10;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lׅ/z10;->i()Ljava/util/ArrayList;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    :cond_4
    :goto_3
    if-ge v2, v3, :cond_8

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    check-cast v4, Ljava/lang/String;

    .line 84
    .line 85
    const/4 v5, 0x0

    .line 86
    invoke-virtual {v1, v4, v5}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {v4}, Lׅ/qz0;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-static {v4}, Lׅ/qz0;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v5, :cond_4

    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-nez v7, :cond_5

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_5
    if-eqz v6, :cond_4

    .line 108
    .line 109
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-nez v7, :cond_6

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    if-eqz v4, :cond_4

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-nez v7, :cond_7

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_7
    invoke-static {v5, v4, v6}, Lׅ/qz0;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_8
    return-object v0
.end method

.method public static final р(Ljava/lang/String;Ljava/lang/String;IZ)Z
    .locals 1

    .line 1
    if-ltz p2, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    if-lt p2, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-static {p2}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p0, p2, p1}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0, p3}, Lׅ/qz0;->p(Lׅ/x10;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const-string p0, "bad deviceId="

    .line 21
    .line 22
    invoke-static {p2, p0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "OutputPrefs"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lׅ/vp0;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p2, "\u001f"

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "_"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static х(Ljava/nio/ByteBuffer;Lׅ/x10;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;III)J
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lׅ/x10;->Р:Lׅ/ci0;

    .line 11
    .line 12
    iget v2, v2, Lׅ/zf0;->А:I

    .line 13
    .line 14
    iget-object v3, v1, Lׅ/x10;->P:Lׅ/ci0;

    .line 15
    .line 16
    iget v3, v3, Lׅ/zf0;->А:I

    .line 17
    .line 18
    iget-object v4, v1, Lׅ/x10;->р:Lׅ/ci0;

    .line 19
    .line 20
    iget v4, v4, Lׅ/zf0;->А:I

    .line 21
    .line 22
    iget-object v5, v1, Lׅ/x10;->О:Lׅ/zh0;

    .line 23
    .line 24
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 25
    .line 26
    iget-object v6, v1, Lׅ/x10;->O:Lׅ/zh0;

    .line 27
    .line 28
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 29
    .line 30
    iget-object v7, v1, Lׅ/x10;->о:Lׅ/zh0;

    .line 31
    .line 32
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 33
    .line 34
    iget-object v8, v1, Lׅ/x10;->o:Lׅ/zh0;

    .line 35
    .line 36
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 37
    .line 38
    iget-object v9, v1, Lׅ/x10;->C:Lׅ/zh0;

    .line 39
    .line 40
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 41
    .line 42
    iget-object v10, v1, Lׅ/x10;->c:Lׅ/zh0;

    .line 43
    .line 44
    iget-boolean v10, v10, Lׅ/hh;->А:Z

    .line 45
    .line 46
    sget-object v11, Lׅ/p20;->K1:Lׅ/mt1;

    .line 47
    .line 48
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 49
    .line 50
    iget-object v12, v1, Lׅ/x10;->с:Lׅ/ci0;

    .line 51
    .line 52
    iget v12, v12, Lׅ/zf0;->А:I

    .line 53
    .line 54
    iget-object v13, v1, Lׅ/x10;->a:Lׅ/ci0;

    .line 55
    .line 56
    iget v13, v13, Lׅ/zf0;->А:I

    .line 57
    .line 58
    iget-object v14, v1, Lׅ/x10;->p:Lׅ/ci0;

    .line 59
    .line 60
    iget v14, v14, Lׅ/zf0;->А:I

    .line 61
    .line 62
    iget-object v15, v1, Lׅ/x10;->d:Lׅ/ci0;

    .line 63
    .line 64
    iget v15, v15, Lׅ/zf0;->А:I

    .line 65
    .line 66
    move/from16 v16, v5

    .line 67
    .line 68
    iget-object v5, v1, Lׅ/x10;->e:Lׅ/ci0;

    .line 69
    .line 70
    iget v5, v5, Lׅ/zf0;->А:I

    .line 71
    .line 72
    const v17, 0x3ff03ff0

    .line 73
    .line 74
    .line 75
    and-int v5, v5, v17

    .line 76
    .line 77
    move/from16 v17, v6

    .line 78
    .line 79
    iget-object v6, v1, Lׅ/x10;->j:Lׅ/ci0;

    .line 80
    .line 81
    iget v6, v6, Lׅ/zf0;->А:I

    .line 82
    .line 83
    move/from16 v18, v7

    .line 84
    .line 85
    iget-object v7, v1, Lׅ/x10;->G:Lׅ/ci0;

    .line 86
    .line 87
    iget v7, v7, Lׅ/zf0;->А:I

    .line 88
    .line 89
    move/from16 v19, v8

    .line 90
    .line 91
    sget-object v8, Lׅ/p20;->H:Lׅ/mt1;

    .line 92
    .line 93
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 94
    .line 95
    if-eqz v8, :cond_0

    .line 96
    .line 97
    if-nez v16, :cond_0

    .line 98
    .line 99
    const-wide/16 v20, 0x10

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    const-wide/16 v20, 0x0

    .line 103
    .line 104
    :goto_0
    if-eqz v9, :cond_1

    .line 105
    .line 106
    const-wide/16 v8, 0x80

    .line 107
    .line 108
    or-long v20, v20, v8

    .line 109
    .line 110
    :cond_1
    if-eqz v17, :cond_2

    .line 111
    .line 112
    const-wide/16 v8, 0x20

    .line 113
    .line 114
    or-long v20, v20, v8

    .line 115
    .line 116
    :cond_2
    if-eqz v18, :cond_3

    .line 117
    .line 118
    const-wide/16 v8, 0x40

    .line 119
    .line 120
    or-long v20, v20, v8

    .line 121
    .line 122
    :cond_3
    sget-object v8, Lׅ/p20;->f:Lׅ/pt1;

    .line 123
    .line 124
    iget v8, v8, Lׅ/zf0;->А:I

    .line 125
    .line 126
    if-eqz v8, :cond_4

    .line 127
    .line 128
    const-wide/16 v8, 0x1000

    .line 129
    .line 130
    or-long v20, v20, v8

    .line 131
    .line 132
    :cond_4
    iget-object v8, v1, Lׅ/x10;->k:Lׅ/zh0;

    .line 133
    .line 134
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 135
    .line 136
    if-eqz v8, :cond_5

    .line 137
    .line 138
    const-wide/32 v8, 0x10000

    .line 139
    .line 140
    .line 141
    or-long v20, v20, v8

    .line 142
    .line 143
    :cond_5
    iget-object v8, v1, Lׅ/x10;->l:Lׅ/zh0;

    .line 144
    .line 145
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 146
    .line 147
    if-eqz v8, :cond_6

    .line 148
    .line 149
    const-wide v8, 0x100000000L

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    or-long v20, v20, v8

    .line 155
    .line 156
    :cond_6
    iget-object v8, v1, Lׅ/x10;->E:Lׅ/zh0;

    .line 157
    .line 158
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 159
    .line 160
    if-eqz v8, :cond_7

    .line 161
    .line 162
    iget-object v8, v1, Lׅ/x10;->u:Lׅ/zh0;

    .line 163
    .line 164
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 165
    .line 166
    if-eqz v8, :cond_7

    .line 167
    .line 168
    const-wide v8, 0x200000000L

    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    or-long v20, v20, v8

    .line 174
    .line 175
    :cond_7
    iget-object v8, v1, Lׅ/x10;->n:Lׅ/zh0;

    .line 176
    .line 177
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 178
    .line 179
    if-eqz v8, :cond_8

    .line 180
    .line 181
    const-wide/32 v8, 0x20000

    .line 182
    .line 183
    .line 184
    or-long v20, v20, v8

    .line 185
    .line 186
    :cond_8
    iget-object v8, v1, Lׅ/x10;->q:Lׅ/zh0;

    .line 187
    .line 188
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 189
    .line 190
    if-eqz v8, :cond_9

    .line 191
    .line 192
    const-wide/32 v8, 0x80000

    .line 193
    .line 194
    .line 195
    or-long v20, v20, v8

    .line 196
    .line 197
    :cond_9
    iget-object v8, v1, Lׅ/x10;->r:Lׅ/ci0;

    .line 198
    .line 199
    iget v8, v8, Lׅ/zf0;->А:I

    .line 200
    .line 201
    const/4 v9, 0x1

    .line 202
    if-ne v8, v9, :cond_a

    .line 203
    .line 204
    const-wide/32 v16, 0x40000

    .line 205
    .line 206
    .line 207
    or-long v20, v20, v16

    .line 208
    .line 209
    :cond_a
    const/4 v8, -0x2

    .line 210
    if-eq v12, v8, :cond_b

    .line 211
    .line 212
    if-nez v12, :cond_c

    .line 213
    .line 214
    sget-object v8, Lׅ/z10;->Н:Lׅ/z10;

    .line 215
    .line 216
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object v8, Lׅ/z10;->C:Lׅ/mt1;

    .line 220
    .line 221
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 222
    .line 223
    if-eqz v8, :cond_c

    .line 224
    .line 225
    :cond_b
    const-wide/32 v17, 0x800000

    .line 226
    .line 227
    .line 228
    or-long v20, v20, v17

    .line 229
    .line 230
    const/4 v12, 0x0

    .line 231
    :cond_c
    const/4 v8, -0x3

    .line 232
    if-ne v12, v8, :cond_e

    .line 233
    .line 234
    if-lez p4, :cond_d

    .line 235
    .line 236
    move/from16 v12, p4

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_d
    const/4 v12, 0x0

    .line 240
    :cond_e
    :goto_1
    const/16 v17, -0x1

    .line 241
    .line 242
    if-ne v13, v8, :cond_10

    .line 243
    .line 244
    if-lez p5, :cond_f

    .line 245
    .line 246
    invoke-static/range {p5 .. p5}, Lׅ/yn1;->р(I)I

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    goto :goto_2

    .line 251
    :cond_f
    const/4 v13, -0x1

    .line 252
    :cond_10
    :goto_2
    if-gez v13, :cond_11

    .line 253
    .line 254
    const/4 v13, -0x1

    .line 255
    :cond_11
    if-gez v12, :cond_12

    .line 256
    .line 257
    const/4 v12, 0x0

    .line 258
    :cond_12
    iget-object v8, v1, Lׅ/x10;->f:Lׅ/ci0;

    .line 259
    .line 260
    iget v8, v8, Lׅ/zf0;->А:I

    .line 261
    .line 262
    const/4 v9, 0x1

    .line 263
    if-eq v8, v9, :cond_13

    .line 264
    .line 265
    if-nez v8, :cond_14

    .line 266
    .line 267
    sget-object v8, Lׅ/z10;->Н:Lׅ/z10;

    .line 268
    .line 269
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    sget-object v8, Lׅ/z10;->С:Lׅ/mt1;

    .line 273
    .line 274
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 275
    .line 276
    if-eqz v8, :cond_14

    .line 277
    .line 278
    :cond_13
    const-wide/32 v8, 0x2000000

    .line 279
    .line 280
    .line 281
    or-long v20, v20, v8

    .line 282
    .line 283
    :cond_14
    iget-object v8, v1, Lׅ/x10;->g:Lׅ/ci0;

    .line 284
    .line 285
    iget v8, v8, Lׅ/zf0;->А:I

    .line 286
    .line 287
    const/4 v9, 0x1

    .line 288
    if-eq v8, v9, :cond_15

    .line 289
    .line 290
    if-nez v8, :cond_16

    .line 291
    .line 292
    sget-object v8, Lׅ/z10;->Н:Lׅ/z10;

    .line 293
    .line 294
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    sget-object v8, Lׅ/z10;->c:Lׅ/mt1;

    .line 298
    .line 299
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 300
    .line 301
    if-eqz v8, :cond_16

    .line 302
    .line 303
    :cond_15
    const-wide/32 v8, 0x4000000

    .line 304
    .line 305
    .line 306
    or-long v20, v20, v8

    .line 307
    .line 308
    :cond_16
    iget-object v8, v1, Lׅ/x10;->h:Lׅ/ci0;

    .line 309
    .line 310
    iget v8, v8, Lׅ/zf0;->А:I

    .line 311
    .line 312
    const/4 v9, 0x1

    .line 313
    if-eq v8, v9, :cond_17

    .line 314
    .line 315
    if-nez v8, :cond_18

    .line 316
    .line 317
    sget-object v8, Lׅ/z10;->Н:Lׅ/z10;

    .line 318
    .line 319
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    sget-object v8, Lׅ/z10;->с:Lׅ/mt1;

    .line 323
    .line 324
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 325
    .line 326
    if-eqz v8, :cond_18

    .line 327
    .line 328
    :cond_17
    const-wide/32 v8, 0x8000000

    .line 329
    .line 330
    .line 331
    or-long v20, v20, v8

    .line 332
    .line 333
    :cond_18
    iget-object v8, v1, Lׅ/x10;->i:Lׅ/zh0;

    .line 334
    .line 335
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 336
    .line 337
    if-eqz v8, :cond_19

    .line 338
    .line 339
    const-wide/32 v8, 0x20000000

    .line 340
    .line 341
    .line 342
    or-long v20, v20, v8

    .line 343
    .line 344
    :cond_19
    if-eqz v19, :cond_1a

    .line 345
    .line 346
    const-wide/16 v8, 0x2000

    .line 347
    .line 348
    or-long v20, v20, v8

    .line 349
    .line 350
    :cond_1a
    if-eqz v10, :cond_1b

    .line 351
    .line 352
    const-wide/32 v8, 0x100000

    .line 353
    .line 354
    .line 355
    or-long v20, v20, v8

    .line 356
    .line 357
    :cond_1b
    if-eqz v11, :cond_1c

    .line 358
    .line 359
    const-wide/32 v8, 0x200000

    .line 360
    .line 361
    .line 362
    or-long v20, v20, v8

    .line 363
    .line 364
    :cond_1c
    iget-object v8, v1, Lׅ/x10;->s:Lׅ/zh0;

    .line 365
    .line 366
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 367
    .line 368
    if-eqz v8, :cond_1d

    .line 369
    .line 370
    const-wide v8, 0x80000000L

    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    or-long v20, v20, v8

    .line 376
    .line 377
    :cond_1d
    iget-object v8, v1, Lׅ/x10;->t:Lׅ/zh0;

    .line 378
    .line 379
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 380
    .line 381
    if-eqz v8, :cond_1e

    .line 382
    .line 383
    const-wide/16 v8, 0x2

    .line 384
    .line 385
    or-long v20, v20, v8

    .line 386
    .line 387
    :cond_1e
    iget-object v8, v1, Lׅ/x10;->v:Lׅ/zh0;

    .line 388
    .line 389
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 390
    .line 391
    if-eqz v8, :cond_1f

    .line 392
    .line 393
    const-wide/32 v8, 0x40000000

    .line 394
    .line 395
    .line 396
    or-long v20, v20, v8

    .line 397
    .line 398
    :cond_1f
    iget-object v8, v1, Lׅ/x10;->w:Lׅ/zh0;

    .line 399
    .line 400
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 401
    .line 402
    if-eqz v8, :cond_20

    .line 403
    .line 404
    const-wide/32 v8, 0x10000000

    .line 405
    .line 406
    .line 407
    or-long v20, v20, v8

    .line 408
    .line 409
    :cond_20
    iget-object v1, v1, Lׅ/x10;->z:Lׅ/zh0;

    .line 410
    .line 411
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 412
    .line 413
    if-eqz v1, :cond_21

    .line 414
    .line 415
    const-wide/32 v8, 0x1000000

    .line 416
    .line 417
    .line 418
    or-long v20, v20, v8

    .line 419
    .line 420
    :cond_21
    move-wide/from16 v8, v20

    .line 421
    .line 422
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 423
    .line 424
    .line 425
    move-object/from16 v1, p2

    .line 426
    .line 427
    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 428
    .line 429
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 430
    .line 431
    .line 432
    move/from16 v1, p3

    .line 433
    .line 434
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v0, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 444
    .line 445
    .line 446
    const/4 v1, 0x3

    .line 447
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v0, v8, v9}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v0, v14}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v0, v12}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v0, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v0, v15}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 466
    .line 467
    .line 468
    invoke-virtual {v0, v6}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 469
    .line 470
    .line 471
    const/16 v1, -0x258

    .line 472
    .line 473
    const/4 v2, 0x0

    .line 474
    invoke-static {v7, v1, v2}, Lkotlin/text/CharsKt;->А(III)I

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 479
    .line 480
    .line 481
    return-wide v8
.end method
