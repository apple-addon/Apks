.class public abstract Lׅ/u12;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 1
    const v0, 0x7f0d015d

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x2

    .line 9
    new-array v0, v0, [Ljava/lang/CharSequence;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    aput-object p2, v0, v1

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    aput-object p3, v0, p2

    .line 16
    .line 17
    const p2, 0x7f0d0056

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, p2, p1, p4, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static final B(Lcom/auris/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, v0, v1}, Lׅ/l30;->f(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_3

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget p1, p0, Lcom/auris/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 24
    .line 25
    and-int/lit16 v2, p1, 0xff

    .line 26
    .line 27
    if-ne v2, v0, :cond_3

    .line 28
    .line 29
    const/high16 v0, -0x80000000

    .line 30
    .line 31
    and-int/2addr p1, v0

    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    iget-object p0, p0, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 36
    .line 37
    const-string p1, "com.auris.audioplayer/output.usbx"

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_3
    :goto_0
    return v1
.end method

.method public static H(III)V
    .locals 2

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    if-lt p1, p0, :cond_1

    .line 4
    .line 5
    if-le p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-void

    .line 9
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 10
    .line 11
    if-ltz p0, :cond_4

    .line 12
    .line 13
    if-gt p0, p2, :cond_4

    .line 14
    .line 15
    if-ltz p1, :cond_3

    .line 16
    .line 17
    if-le p1, p2, :cond_2

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/4 p2, 0x2

    .line 29
    new-array p2, p2, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aput-object p1, p2, v1

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    aput-object p0, p2, p1

    .line 36
    .line 37
    const-string p0, "end index (%s) must not be less than start index (%s)"

    .line 38
    .line 39
    invoke-static {p0, p2}, Lׅ/v80;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    :goto_1
    const-string p0, "end index"

    .line 45
    .line 46
    invoke-static {p0, p1, p2}, Lׅ/u12;->р(Ljava/lang/String;II)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const-string p1, "start index"

    .line 52
    .line 53
    invoke-static {p1, p0, p2}, Lׅ/u12;->р(Ljava/lang/String;II)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :goto_2
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0
.end method

.method public static K(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static P(III)V
    .locals 2

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    if-lt p1, p0, :cond_1

    .line 4
    .line 5
    if-le p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-void

    .line 9
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 10
    .line 11
    if-ltz p0, :cond_4

    .line 12
    .line 13
    if-gt p0, p2, :cond_4

    .line 14
    .line 15
    if-ltz p1, :cond_3

    .line 16
    .line 17
    if-le p1, p2, :cond_2

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/4 p2, 0x2

    .line 29
    new-array p2, p2, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aput-object p1, p2, v1

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    aput-object p0, p2, p1

    .line 36
    .line 37
    const-string p0, "end index (%s) must not be less than start index (%s)"

    .line 38
    .line 39
    invoke-static {p0, p2}, Lׅ/g12;->P(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    :goto_1
    const-string p0, "end index"

    .line 45
    .line 46
    invoke-static {p0, p1, p2}, Lׅ/u12;->О(Ljava/lang/String;II)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const-string p1, "start index"

    .line 52
    .line 53
    invoke-static {p1, p0, p2}, Lׅ/u12;->О(Ljava/lang/String;II)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :goto_2
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0
.end method

.method public static X(II)V
    .locals 6

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    if-lt p0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    return-void

    .line 7
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    const-string v4, "index"

    .line 13
    .line 14
    if-ltz p0, :cond_3

    .line 15
    .line 16
    if-gez p1, :cond_2

    .line 17
    .line 18
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "negative size: "

    .line 21
    .line 22
    invoke-static {p1, v0}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_2
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 v5, 0x3

    .line 39
    new-array v5, v5, [Ljava/lang/Object;

    .line 40
    .line 41
    aput-object v4, v5, v3

    .line 42
    .line 43
    aput-object p0, v5, v2

    .line 44
    .line 45
    aput-object p1, v5, v1

    .line 46
    .line 47
    const-string p0, "%s (%s) must be less than size (%s)"

    .line 48
    .line 49
    invoke-static {p0, v5}, Lׅ/v80;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-array p1, v1, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v4, p1, v3

    .line 61
    .line 62
    aput-object p0, p1, v2

    .line 63
    .line 64
    const-string p0, "%s (%s) must not be negative"

    .line 65
    .line 66
    invoke-static {p0, p1}, Lׅ/v80;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    :goto_1
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public static x(I[Ljava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p0, :cond_1

    .line 3
    .line 4
    aget-object v1, p1, v0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x9

    .line 24
    .line 25
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const-string p1, "at index "

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    return-void
.end method

.method public static А(Landroid/content/Context;Lׅ/pd;Lׅ/ci1;Landroid/net/Uri;JI)Landroid/net/Uri;
    .locals 13

    .line 1
    move/from16 v4, p6

    .line 2
    .line 3
    const v0, 0x7f0d0034

    .line 4
    .line 5
    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v4, v1, :cond_2

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v4, v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v4, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const v2, 0x7f0d00ca

    .line 21
    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    move-object v1, p1

    .line 25
    move-object/from16 v5, p3

    .line 26
    .line 27
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object v6

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    move-object/from16 v5, p3

    .line 33
    .line 34
    invoke-interface {p2, v0, v5}, Lׅ/ci1;->l0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    new-instance v12, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 39
    .line 40
    new-array v4, v1, [J

    .line 41
    .line 42
    aput-wide p4, v4, v0

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    const/16 v7, 0x1c

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    move-object v2, v12

    .line 49
    invoke-direct/range {v2 .. v7}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 50
    .line 51
    .line 52
    const p2, 0x7f0d0037

    .line 53
    .line 54
    .line 55
    invoke-static {p0, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const/4 v10, 0x0

    .line 60
    const/4 v11, 0x0

    .line 61
    const v9, 0x7f0d007e

    .line 62
    .line 63
    .line 64
    move-object v8, p1

    .line 65
    invoke-interface/range {v7 .. v12}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_1
    move-object/from16 v5, p3

    .line 72
    .line 73
    sget-object p2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 74
    .line 75
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const v2, 0x7f0d00ca

    .line 80
    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    move-object v1, p1

    .line 84
    move/from16 v4, p6

    .line 85
    .line 86
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-object p2

    .line 90
    :cond_2
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v2, 0x7f0d00ca

    .line 95
    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    move-object v1, p1

    .line 99
    move-object/from16 v5, p3

    .line 100
    .line 101
    move/from16 v4, p6

    .line 102
    .line 103
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-object v6
.end method

.method public static В(Lׅ/uf1;)[Ljava/lang/String;
    .locals 8

    .line 1
    sget-object v0, Lׅ/g32;->m:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0}, Lׅ/uf1;->U()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    aput-object v2, v0, v1

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/uf1;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    aput-object v1, v0, v2

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/uf1;->C0()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v3, 0x2

    .line 28
    aput-object v1, v0, v3

    .line 29
    .line 30
    invoke-virtual {p0}, Lׅ/uf1;->m0()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v4, 0x3

    .line 35
    aput-object v1, v0, v4

    .line 36
    .line 37
    const/4 v1, 0x4

    .line 38
    invoke-virtual {p0}, Lׅ/uf1;->g1()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    aput-object v5, v0, v1

    .line 43
    .line 44
    sget-object v1, Lׅ/c40;->T:Lׅ/av1;

    .line 45
    .line 46
    iget v5, v1, Lׅ/qg0;->А:I

    .line 47
    .line 48
    const-string v6, "0"

    .line 49
    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    if-eq v5, v2, :cond_2

    .line 53
    .line 54
    if-eq v5, v3, :cond_2

    .line 55
    .line 56
    if-eq v5, v4, :cond_1

    .line 57
    .line 58
    :cond_0
    move-object v5, v6

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {p0}, Lׅ/uf1;->k1()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {p0}, Lׅ/uf1;->l1()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_0

    .line 70
    .line 71
    invoke-virtual {p0}, Lׅ/uf1;->k1()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    :goto_0
    const/4 v7, 0x7

    .line 76
    aput-object v5, v0, v7

    .line 77
    .line 78
    sget-object v5, Lׅ/c40;->U:Lׅ/xu1;

    .line 79
    .line 80
    iget-boolean v5, v5, Lׅ/ih;->А:Z

    .line 81
    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    iget v1, v1, Lׅ/qg0;->А:I

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    if-eq v1, v2, :cond_4

    .line 89
    .line 90
    if-eq v1, v3, :cond_4

    .line 91
    .line 92
    if-eq v1, v4, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {p0}, Lׅ/uf1;->j1()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    goto :goto_1

    .line 100
    :cond_4
    invoke-virtual {p0}, Lׅ/uf1;->l1()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    invoke-virtual {p0}, Lׅ/uf1;->j1()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    :cond_5
    :goto_1
    const/16 p0, 0x8

    .line 111
    .line 112
    aput-object v6, v0, p0

    .line 113
    .line 114
    const/16 p0, 0x9

    .line 115
    .line 116
    const-string v1, "(has_lyrics_tag OR lrc_files_id IS NOT NULL OR cached_lyrics_id IS NOT NULL AND cached_lyrics_loading_started_at IS NULL AND file_type!=23) AS _has_lyrics"

    .line 117
    .line 118
    aput-object v1, v0, p0

    .line 119
    .line 120
    return-object v0
.end method

.method public static К(II)V
    .locals 6

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    if-lt p0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    return-void

    .line 7
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    const-string v4, "index"

    .line 13
    .line 14
    if-ltz p0, :cond_3

    .line 15
    .line 16
    if-gez p1, :cond_2

    .line 17
    .line 18
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    add-int/lit8 v0, v0, 0xf

    .line 31
    .line 32
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 33
    .line 34
    .line 35
    const-string v0, "negative size: "

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/4 v5, 0x3

    .line 60
    new-array v5, v5, [Ljava/lang/Object;

    .line 61
    .line 62
    aput-object v4, v5, v3

    .line 63
    .line 64
    aput-object p0, v5, v2

    .line 65
    .line 66
    aput-object p1, v5, v1

    .line 67
    .line 68
    const-string p0, "%s (%s) must be less than size (%s)"

    .line 69
    .line 70
    invoke-static {p0, v5}, Lׅ/g12;->P(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-array p1, v1, [Ljava/lang/Object;

    .line 80
    .line 81
    aput-object v4, p1, v3

    .line 82
    .line 83
    aput-object p0, p1, v2

    .line 84
    .line 85
    const-string p0, "%s (%s) must not be negative"

    .line 86
    .line 87
    invoke-static {p0, p1}, Lׅ/g12;->P(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    :goto_1
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0
.end method

.method public static О(Ljava/lang/String;II)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-array p2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    aput-object p0, p2, v1

    .line 13
    .line 14
    aput-object p1, p2, v0

    .line 15
    .line 16
    const-string p0, "%s (%s) must not be negative"

    .line 17
    .line 18
    invoke-static {p0, p2}, Lׅ/g12;->P(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    if-ltz p2, :cond_1

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const/4 v3, 0x3

    .line 34
    new-array v3, v3, [Ljava/lang/Object;

    .line 35
    .line 36
    aput-object p0, v3, v1

    .line 37
    .line 38
    aput-object p1, v3, v0

    .line 39
    .line 40
    aput-object p2, v3, v2

    .line 41
    .line 42
    const-string p0, "%s (%s) must not be greater than size (%s)"

    .line 43
    .line 44
    invoke-static {p0, v3}, Lׅ/g12;->P(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    add-int/lit8 p1, p1, 0xf

    .line 62
    .line 63
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 64
    .line 65
    .line 66
    const-string p1, "negative size: "

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p0
.end method

.method public static р(Ljava/lang/String;II)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-array p2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    aput-object p0, p2, v1

    .line 13
    .line 14
    aput-object p1, p2, v0

    .line 15
    .line 16
    const-string p0, "%s (%s) must not be negative"

    .line 17
    .line 18
    invoke-static {p0, p2}, Lׅ/v80;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    if-ltz p2, :cond_1

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const/4 v3, 0x3

    .line 34
    new-array v3, v3, [Ljava/lang/Object;

    .line 35
    .line 36
    aput-object p0, v3, v1

    .line 37
    .line 38
    aput-object p1, v3, v0

    .line 39
    .line 40
    aput-object p2, v3, v2

    .line 41
    .line 42
    const-string p0, "%s (%s) must not be greater than size (%s)"

    .line 43
    .line 44
    invoke-static {p0, v3}, Lׅ/v80;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    const-string p1, "negative size: "

    .line 52
    .line 53
    invoke-static {p2, p1}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0
.end method

.method public static у(II)V
    .locals 2

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-gt p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    const-string v1, "index"

    .line 9
    .line 10
    invoke-static {v1, p0, p1}, Lׅ/u12;->р(Ljava/lang/String;II)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public static final х(Lcom/auris/widget/base/FastLayout;ILׅ/ba1;)Lcom/auris/widget/base/BusSelectablePopupButtonLayout;
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v0, v2, p1}, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 9
    .line 10
    .line 11
    const v3, 0x7f0d0211

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v3}, Landroid/view/View;->setId(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const v4, 0x7f0d015d

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v4}, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->R(I)V

    .line 25
    .line 26
    .line 27
    const v5, 0x7f0d0086

    .line 28
    .line 29
    .line 30
    iput v5, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->C0:I

    .line 31
    .line 32
    const v5, 0x7f0d008b

    .line 33
    .line 34
    .line 35
    iput v5, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->B0:I

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    iput v5, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->K0:I

    .line 39
    .line 40
    iput-boolean v5, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->H0:Z

    .line 41
    .line 42
    const v5, 0x7f0f008d

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    iput-object v5, v1, Lׅ/fp1;->i0:[Ljava/lang/CharSequence;

    .line 50
    .line 51
    const v5, 0x7f0f0005

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v5}, Lׅ/fp1;->M1(I)V

    .line 55
    .line 56
    .line 57
    iput v4, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->N0:I

    .line 58
    .line 59
    const v4, 0x7f0d005b

    .line 60
    .line 61
    .line 62
    iput v4, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->M0:I

    .line 63
    .line 64
    const v4, 0x7f0f008e

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iput-object v3, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->O0:[I

    .line 72
    .line 73
    const v3, 0x7f0808be

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    iput-object v3, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->a1:Ljava/lang/String;

    .line 85
    .line 86
    const v3, 0x7f010c82

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v3}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    iput v3, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->b1:I

    .line 94
    .line 95
    const v3, 0x7f0d015c

    .line 96
    .line 97
    .line 98
    iput v3, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->c1:I

    .line 99
    .line 100
    const v3, 0x7f0d003e

    .line 101
    .line 102
    .line 103
    iput v3, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->d1:I

    .line 104
    .line 105
    const-string v3, "vis"

    .line 106
    .line 107
    iput-object v3, v1, Lcom/auris/widget/base/BusSelectablePopupButtonLayout;->g1:Ljava/lang/String;

    .line 108
    .line 109
    const v3, 0x7f0809b0

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v1, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    new-instance v3, Lׅ/r40;

    .line 124
    .line 125
    const/4 v4, 0x0

    .line 126
    invoke-direct {v3, v0, v2, p1, v4}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 127
    .line 128
    .line 129
    invoke-static {v1}, Landroid/view/PowerUIViewWrapper;->callOnFinishInflate(Landroid/view/View;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 133
    .line 134
    .line 135
    if-eqz p2, :cond_0

    .line 136
    .line 137
    new-instance v9, Lׅ/gy1;

    .line 138
    .line 139
    const/4 p1, 0x2

    .line 140
    invoke-direct {v9, p1}, Lׅ/gy1;-><init>(I)V

    .line 141
    .line 142
    .line 143
    const/16 v10, 0xe

    .line 144
    .line 145
    const v7, 0x7f0103ae

    .line 146
    .line 147
    .line 148
    const/4 v8, 0x0

    .line 149
    move-object v6, p0

    .line 150
    move-object v5, p2

    .line 151
    invoke-static/range {v5 .. v10}, Lׅ/su0;->h(Lׅ/ba1;Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;I)Lׅ/zn1;

    .line 152
    .line 153
    .line 154
    :cond_0
    return-object v1
.end method


# virtual methods
.method public abstract O(Lׅ/ek2;Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public abstract p(Lׅ/tk2;Lׅ/yj2;Lׅ/yj2;)Z
.end method

.method public abstract y(Lׅ/tk2;)Lׅ/dk2;
.end method

.method public abstract Н(Lׅ/dk2;Lׅ/dk2;)V
.end method

.method public abstract Р(Lׅ/dk2;Ljava/lang/Thread;)V
.end method

.method public abstract Х(Lׅ/tk2;)Lׅ/yj2;
.end method

.method public abstract о(Lׅ/ek2;Lׅ/dk2;Lׅ/dk2;)Z
.end method
