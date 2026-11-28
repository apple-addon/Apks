.class public abstract Lׅ/v41;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget v0, Lׅ/p31;->о:I

    .line 8
    .line 9
    const/16 v1, 0xc0

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x4

    .line 17
    :goto_0
    sput v0, Lׅ/v41;->В:I

    .line 18
    .line 19
    return-void
.end method

.method public static final A(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {p0}, Lׅ/vp0;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sparse-switch v1, :sswitch_data_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :sswitch_0
    const-string v1, "m3u8"

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :sswitch_1
    const-string v1, "wpl"

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-nez p0, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p0, 0x3

    .line 48
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :sswitch_2
    const-string v1, "pls"

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const/4 p0, 0x2

    .line 63
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :sswitch_3
    const-string v1, "m3u"

    .line 69
    .line 70
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_4

    .line 75
    .line 76
    :goto_0
    return-object v0

    .line 77
    :cond_4
    const/4 p0, 0x1

    .line 78
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :sswitch_data_0
    .sparse-switch
        0x19fcf -> :sswitch_3
        0x1b1f7 -> :sswitch_2
        0x1ccb3 -> :sswitch_1
        0x325a49 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final B(Lׅ/o41;Lׅ/gk1;Lׅ/n41;Lׅ/ka1;)V
    .locals 11

    .line 1
    iget-object v0, p2, Lׅ/n41;->В:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v2, p0, Lׅ/o41;->A:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, p0, Lׅ/o41;->х:Ljava/lang/String;

    .line 6
    .line 7
    iget-wide v4, p0, Lׅ/o41;->B:J

    .line 8
    .line 9
    iget-wide v6, p0, Lׅ/o41;->А:J

    .line 10
    .line 11
    iget-boolean v8, p2, Lׅ/n41;->A:Z

    .line 12
    .line 13
    iget-wide v9, p2, Lׅ/n41;->х:J

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    invoke-static/range {v0 .. v10}, Lׅ/v41;->у(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;Ljava/lang/String;JJZJ)Lׅ/nc1;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    sget-object p1, Lׅ/fb0;->B:Lׅ/fb0;

    .line 23
    .line 24
    move-object v0, p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v4, p1, Lׅ/nc1;->В:Ljava/lang/String;

    .line 27
    .line 28
    iget-wide v5, p1, Lׅ/nc1;->B:J

    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    move-object v0, p0

    .line 32
    move-object v2, p2

    .line 33
    move-object v3, p3

    .line 34
    invoke-static/range {v0 .. v7}, Lׅ/v41;->x(Lׅ/o41;Lׅ/gk1;Lׅ/n41;Lkotlin/Lazy;Ljava/lang/String;JZ)Lׅ/m41;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_0
    iput-object p1, v0, Lׅ/o41;->X:Lׅ/m41;

    .line 39
    .line 40
    return-void
.end method

.method public static final X(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;)Lׅ/j41;
    .locals 4

    .line 1
    invoke-static {p2}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x3e8

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p0, p2}, Lׅ/gk1;->К(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v3, Lׅ/j41;

    .line 16
    .line 17
    invoke-virtual {p1, p0, p2}, Lׅ/gk1;->H(Landroid/content/Context;Ljava/lang/String;)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    div-long/2addr p0, v1

    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-direct {v3, v0, p0, p1, p2}, Lׅ/j41;-><init>(Ljava/lang/Object;JI)V

    .line 24
    .line 25
    .line 26
    return-object v3

    .line 27
    :cond_0
    new-instance p0, Ljava/io/File;

    .line 28
    .line 29
    invoke-direct {p0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/io/File;->lastModified()J

    .line 33
    .line 34
    .line 35
    move-result-wide p0

    .line 36
    div-long/2addr p0, v1

    .line 37
    const-wide/16 v0, 0x0

    .line 38
    .line 39
    cmp-long v2, p0, v0

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    new-instance v0, Lׅ/j41;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, p2, p0, p1, v1}, Lׅ/j41;-><init>(Ljava/lang/Object;JI)V

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_1
    sget-object p0, Lׅ/j41;->A:Lׅ/j41;

    .line 51
    .line 52
    return-object p0
.end method

.method public static final x(Lׅ/o41;Lׅ/gk1;Lׅ/n41;Lkotlin/Lazy;Ljava/lang/String;JZ)Lׅ/m41;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-wide/from16 v3, p5

    .line 8
    .line 9
    sget-object v5, Lׅ/eb0;->B:Lׅ/eb0;

    .line 10
    .line 11
    :try_start_0
    iget-object v6, v1, Lׅ/n41;->В:Landroid/content/Context;

    .line 12
    .line 13
    iget-object v7, v0, Lׅ/o41;->A:Ljava/lang/String;

    .line 14
    .line 15
    move-object/from16 v8, p1

    .line 16
    .line 17
    invoke-virtual {v8, v6, v7}, Lׅ/gk1;->О(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 18
    .line 19
    .line 20
    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    :goto_0
    move-object v8, v6

    .line 22
    goto :goto_1

    .line 23
    :catch_0
    const/4 v6, 0x0

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    if-nez v8, :cond_1

    .line 26
    .line 27
    if-eqz p7, :cond_0

    .line 28
    .line 29
    new-instance v5, Lׅ/k41;

    .line 30
    .line 31
    sget-object v0, Lׅ/xn1;->B:Lׅ/xn1;

    .line 32
    .line 33
    invoke-direct {v5, v0, v2, v3, v4}, Lׅ/k41;-><init>(Lׅ/xn1;Ljava/lang/String;J)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-object v5

    .line 37
    :cond_1
    iget-object v6, v0, Lׅ/o41;->A:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v2, v6}, Lׅ/v41;->А(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    new-instance v15, Lׅ/di;

    .line 44
    .line 45
    invoke-direct {v15}, Lׅ/di;-><init>()V

    .line 46
    .line 47
    .line 48
    const/4 v9, 0x3

    .line 49
    const-string v10, "PlaylistProcessor"

    .line 50
    .line 51
    if-ne v7, v9, :cond_2

    .line 52
    .line 53
    :try_start_1
    invoke-interface/range {p3 .. p3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    check-cast v9, Lorg/xmlpull/v1/XmlPullParser;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_5

    .line 62
    :catch_1
    move-exception v0

    .line 63
    :try_start_2
    const-string v1, ""

    .line 64
    .line 65
    invoke-static {v10, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    .line 67
    .line 68
    invoke-static {v8}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 69
    .line 70
    .line 71
    return-object v5

    .line 72
    :cond_2
    :goto_2
    :try_start_3
    iget-object v9, v0, Lׅ/o41;->A:Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 73
    .line 74
    move-object v5, v10

    .line 75
    :try_start_4
    iget-boolean v10, v1, Lׅ/n41;->B:Z

    .line 76
    .line 77
    iget-object v11, v1, Lׅ/n41;->А:Ljava/nio/charset/Charset;

    .line 78
    .line 79
    iget-boolean v13, v0, Lׅ/o41;->Х:Z

    .line 80
    .line 81
    const/4 v12, 0x1

    .line 82
    move-object/from16 v14, p3

    .line 83
    .line 84
    invoke-static/range {v7 .. v15}, Lׅ/v41;->y(ILjava/io/InputStream;Ljava/lang/String;ZLjava/nio/charset/Charset;ZZLkotlin/Lazy;Lׅ/x21;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 85
    .line 86
    .line 87
    const/4 v0, 0x1

    .line 88
    goto :goto_4

    .line 89
    :catch_2
    move-exception v0

    .line 90
    goto :goto_3

    .line 91
    :catch_3
    move-exception v0

    .line 92
    move-object v5, v10

    .line 93
    :goto_3
    :try_start_5
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 94
    .line 95
    .line 96
    const/4 v0, 0x0

    .line 97
    :goto_4
    invoke-static {v8}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 98
    .line 99
    .line 100
    iget-boolean v1, v15, Lׅ/di;->B:Z

    .line 101
    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    new-instance v0, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v1, "playlist too large to buffer, using streaming fallback path="

    .line 107
    .line 108
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {v5, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    new-instance v0, Lׅ/k41;

    .line 122
    .line 123
    sget-object v1, Lׅ/xn1;->A:Lׅ/xn1;

    .line 124
    .line 125
    invoke-direct {v0, v1, v2, v3, v4}, Lׅ/k41;-><init>(Lׅ/xn1;Ljava/lang/String;J)V

    .line 126
    .line 127
    .line 128
    return-object v0

    .line 129
    :cond_3
    move v5, v0

    .line 130
    new-instance v0, Lׅ/l41;

    .line 131
    .line 132
    iget-object v1, v15, Lׅ/di;->А:Ljava/io/Serializable;

    .line 133
    .line 134
    check-cast v1, Ljava/util/ArrayList;

    .line 135
    .line 136
    move-wide/from16 v16, v3

    .line 137
    .line 138
    move-object v4, v1

    .line 139
    move-wide/from16 v1, v16

    .line 140
    .line 141
    move v3, v7

    .line 142
    invoke-direct/range {v0 .. v5}, Lׅ/l41;-><init>(JILjava/util/ArrayList;Z)V

    .line 143
    .line 144
    .line 145
    return-object v0

    .line 146
    :goto_5
    invoke-static {v8}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 147
    .line 148
    .line 149
    throw v0
.end method

.method public static final y(ILjava/io/InputStream;Ljava/lang/String;ZLjava/nio/charset/Charset;ZZLkotlin/Lazy;Lׅ/x21;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_6

    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    const/4 p4, -0x1

    .line 6
    const/4 v1, 0x4

    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "PlaylistProcessor"

    .line 9
    .line 10
    const/4 v4, 0x2

    .line 11
    if-eq p0, v4, :cond_2

    .line 12
    .line 13
    const/4 v5, 0x3

    .line 14
    if-eq p0, v5, :cond_0

    .line 15
    .line 16
    sget-object v2, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 17
    .line 18
    move-object v0, p1

    .line 19
    move-object v1, p2

    .line 20
    move v3, p5

    .line 21
    move v4, p6

    .line 22
    move-object v5, p8

    .line 23
    invoke-static/range {v0 .. v5}, Lׅ/v41;->Х(Ljava/io/InputStream;Ljava/lang/String;Ljava/nio/charset/Charset;ZZLׅ/x21;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-interface {p7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lorg/xmlpull/v1/XmlPullParser;

    .line 32
    .line 33
    :try_start_0
    invoke-interface {p2, p1, v2}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    :goto_0
    if-eq p0, v0, :cond_5

    .line 41
    .line 42
    if-ne p0, v4, :cond_1

    .line 43
    .line 44
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-ne p0, v1, :cond_1

    .line 49
    .line 50
    const-string p0, "media"

    .line 51
    .line 52
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    const-string p0, "src"

    .line 63
    .line 64
    invoke-interface {p2, v2, p0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_1

    .line 69
    .line 70
    invoke-interface {p8, p0, v2, p4, p3}, Lׅ/x21;->В(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_1

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :catch_0
    move-exception v0

    .line 78
    move-object p0, v0

    .line 79
    goto :goto_1

    .line 80
    :catch_1
    move-exception v0

    .line 81
    move-object p0, v0

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 84
    .line 85
    .line 86
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {v3, p0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 93
    .line 94
    .line 95
    goto :goto_3

    .line 96
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-static {v3, p0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_2
    :try_start_1
    new-instance p2, Ljava/io/BufferedReader;

    .line 105
    .line 106
    new-instance v0, Lׅ/o42;

    .line 107
    .line 108
    sget-object v4, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 109
    .line 110
    invoke-direct {v0, p1, v4}, Lׅ/o42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 111
    .line 112
    .line 113
    const/16 p0, 0x4000

    .line 114
    .line 115
    invoke-direct {p2, v0, p0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {p2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-nez p0, :cond_4

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    const-string p1, "File"

    .line 126
    .line 127
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_3

    .line 132
    .line 133
    const/16 p1, 0x3d

    .line 134
    .line 135
    const/4 v0, 0x6

    .line 136
    invoke-static {p0, p1, p3, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-lez p1, :cond_3

    .line 141
    .line 142
    add-int/lit8 p1, p1, 0x1

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-le p1, v1, :cond_3

    .line 161
    .line 162
    invoke-interface {p8, p0, v2, p4, p3}, Lׅ/x21;->В(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 163
    .line 164
    .line 165
    move-result p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 166
    if-nez p0, :cond_3

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :catch_2
    move-exception v0

    .line 170
    move-object p0, v0

    .line 171
    const-string p1, ""

    .line 172
    .line 173
    invoke-static {v3, p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 174
    .line 175
    .line 176
    :cond_5
    :goto_3
    return-void

    .line 177
    :cond_6
    if-eqz p3, :cond_7

    .line 178
    .line 179
    sget-object p4, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 180
    .line 181
    :cond_7
    move-object v0, p1

    .line 182
    move-object v1, p2

    .line 183
    move-object v2, p4

    .line 184
    move v3, p5

    .line 185
    move v4, p6

    .line 186
    move-object v5, p8

    .line 187
    invoke-static/range {v0 .. v5}, Lׅ/v41;->Х(Ljava/io/InputStream;Ljava/lang/String;Ljava/nio/charset/Charset;ZZLׅ/x21;)V

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method public static final А(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lׅ/v41;->A(Ljava/lang/String;)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p1}, Lׅ/v41;->A(Ljava/lang/String;)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static final В(Ljava/util/List;Ljava/util/concurrent/atomic/AtomicInteger;)V
    .locals 2

    .line 1
    :goto_0
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lׅ/o41;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/o41;->y:Ljava/util/concurrent/CountDownLatch;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public static final Х(Ljava/io/InputStream;Ljava/lang/String;Ljava/nio/charset/Charset;ZZLׅ/x21;)V
    .locals 10

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/BufferedReader;

    .line 2
    .line 3
    new-instance v1, Lׅ/o42;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lׅ/o42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 6
    .line 7
    .line 8
    const/high16 p0, 0x10000

    .line 9
    .line 10
    invoke-direct {v0, v1, p0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/io/BufferedReader;->mark(I)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 v1, -0x1

    .line 19
    const/4 v3, -0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    :goto_0
    move-object v2, p0

    .line 22
    :cond_0
    :goto_1
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    if-nez v5, :cond_1

    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_1
    invoke-static {v5}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/4 v7, 0x4

    .line 43
    if-le v6, v7, :cond_0

    .line 44
    .line 45
    invoke-virtual {v5, p2}, Ljava/lang/String;->charAt(I)C

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    const/16 v8, 0x23

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    if-ne v6, v8, :cond_5

    .line 53
    .line 54
    const-string v6, "EXT"

    .line 55
    .line 56
    invoke-static {v9, v5, v6}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_0

    .line 61
    .line 62
    const-string v6, "-X-"

    .line 63
    .line 64
    invoke-static {v7, v5, v6}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_4

    .line 69
    .line 70
    const/4 v6, 0x7

    .line 71
    if-nez v4, :cond_3

    .line 72
    .line 73
    const-string v7, "STREAM-INF:"

    .line 74
    .line 75
    invoke-static {v6, v5, v7}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_2

    .line 80
    .line 81
    const-string v7, "VERSION:"

    .line 82
    .line 83
    invoke-static {v6, v5, v7}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-nez v7, :cond_2

    .line 88
    .line 89
    const-string v7, "MEDIA-SEQUENCE:"

    .line 90
    .line 91
    invoke-static {v6, v5, v7}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-nez v7, :cond_2

    .line 96
    .line 97
    const-string v7, "PLAYLIST-TYPE:"

    .line 98
    .line 99
    invoke-static {v6, v5, v7}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_3

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catch_0
    move-exception p0

    .line 107
    goto :goto_4

    .line 108
    :cond_2
    :goto_2
    invoke-static {p1, v0, p3, p5}, Lׅ/v41;->х(Ljava/lang/String;Ljava/io/BufferedReader;ZLׅ/x21;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_3
    const-string v7, "RATING:"

    .line 113
    .line 114
    if-eqz p4, :cond_0

    .line 115
    .line 116
    invoke-static {v6, v5, v7}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_0

    .line 121
    .line 122
    const/16 v3, 0xe

    .line 123
    .line 124
    invoke-static {v3, v5}, Lcom/maxmpz/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    const/16 v6, 0xa

    .line 129
    .line 130
    invoke-static {v5, v3, v1, v6, v1}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    goto :goto_1

    .line 135
    :cond_4
    const-string v6, "EXTINF:"

    .line 136
    .line 137
    invoke-static {v9, v5, v6}, Lkotlin/text/StringsKt;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_0

    .line 142
    .line 143
    const/16 v6, 0x2c

    .line 144
    .line 145
    const/16 v8, 0x8

    .line 146
    .line 147
    invoke-static {v5, v6, v8, v7}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-eq v6, v1, :cond_0

    .line 152
    .line 153
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    sub-int/2addr v7, v9

    .line 158
    if-ge v6, v7, :cond_0

    .line 159
    .line 160
    add-int/lit8 v6, v6, 0x1

    .line 161
    .line 162
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    goto/16 :goto_1

    .line 175
    .line 176
    :cond_5
    invoke-interface {p5, v5, v2, v3, p2}, Lׅ/x21;->В(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 177
    .line 178
    .line 179
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    if-nez v2, :cond_6

    .line 181
    .line 182
    :goto_3
    return-void

    .line 183
    :cond_6
    const/4 v3, -0x1

    .line 184
    const/4 v4, 0x1

    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :goto_4
    const-string p2, "PlaylistProcessor"

    .line 188
    .line 189
    invoke-static {p2, p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public static final у(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;Ljava/lang/String;JJZJ)Lׅ/nc1;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide/16 v1, -0x1

    .line 3
    .line 4
    if-eqz p8, :cond_0

    .line 5
    .line 6
    :try_start_0
    invoke-static {p0, p1, p2}, Lׅ/v41;->X(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;)Lׅ/j41;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p1, p0, Lׅ/j41;->А:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 13
    .line 14
    :try_start_1
    iget-wide v1, p0, Lׅ/j41;->B:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :catch_0
    move-exception p0

    .line 18
    goto :goto_1

    .line 19
    :goto_0
    move-object p1, v0

    .line 20
    goto :goto_1

    .line 21
    :catch_1
    move-exception p0

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v4, "metadata failed path="

    .line 26
    .line 27
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    const-string v3, "PlaylistProcessor"

    .line 38
    .line 39
    invoke-static {v3, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_0
    move-object p1, v0

    .line 44
    :goto_2
    if-nez p8, :cond_2

    .line 45
    .line 46
    if-eqz p3, :cond_a

    .line 47
    .line 48
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-nez p0, :cond_1

    .line 53
    .line 54
    goto :goto_8

    .line 55
    :cond_1
    new-instance v0, Lׅ/nc1;

    .line 56
    .line 57
    invoke-direct {v0, p3, p6, p7}, Lׅ/nc1;-><init>(Ljava/lang/String;J)V

    .line 58
    .line 59
    .line 60
    goto :goto_8

    .line 61
    :cond_2
    if-eqz p3, :cond_4

    .line 62
    .line 63
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-lez p0, :cond_3

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move-object p3, v0

    .line 71
    :goto_3
    if-nez p3, :cond_7

    .line 72
    .line 73
    :cond_4
    if-eqz p1, :cond_6

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-lez p0, :cond_5

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_5
    move-object p1, v0

    .line 83
    :goto_4
    move-object p3, p1

    .line 84
    goto :goto_5

    .line 85
    :cond_6
    move-object p3, v0

    .line 86
    :goto_5
    if-nez p3, :cond_7

    .line 87
    .line 88
    goto :goto_8

    .line 89
    :cond_7
    const-wide/16 p0, 0x0

    .line 90
    .line 91
    cmp-long p2, v1, p0

    .line 92
    .line 93
    if-lez p2, :cond_8

    .line 94
    .line 95
    goto :goto_7

    .line 96
    :cond_8
    const/4 p0, 0x3

    .line 97
    new-array p1, p0, [J

    .line 98
    .line 99
    const/4 p2, 0x0

    .line 100
    aput-wide p9, p1, p2

    .line 101
    .line 102
    const/4 p8, 0x1

    .line 103
    aput-wide p4, p1, p8

    .line 104
    .line 105
    const/4 p4, 0x2

    .line 106
    aput-wide p6, p1, p4

    .line 107
    .line 108
    const-wide/16 p4, 0x1

    .line 109
    .line 110
    move-wide v1, p4

    .line 111
    :goto_6
    if-ge p2, p0, :cond_9

    .line 112
    .line 113
    aget-wide p4, p1, p2

    .line 114
    .line 115
    invoke-static {v1, v2, p4, p5}, Ljava/lang/Math;->max(JJ)J

    .line 116
    .line 117
    .line 118
    move-result-wide v1

    .line 119
    add-int/lit8 p2, p2, 0x1

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_9
    :goto_7
    new-instance v0, Lׅ/nc1;

    .line 123
    .line 124
    invoke-direct {v0, p3, v1, v2}, Lׅ/nc1;-><init>(Ljava/lang/String;J)V

    .line 125
    .line 126
    .line 127
    :cond_a
    :goto_8
    return-object v0
.end method

.method public static final х(Ljava/lang/String;Ljava/io/BufferedReader;ZLׅ/x21;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, -0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-interface {p3, p0, v2, v1, v0}, Lׅ/x21;->В(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Ljava/io/BufferedReader;->reset()V

    .line 11
    .line 12
    .line 13
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const/high16 v3, 0x10000

    .line 16
    .line 17
    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v3, "data:application/x-mpegurl;base64,"

    .line 33
    .line 34
    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sget-object v3, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 38
    .line 39
    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v3, 0x2

    .line 44
    invoke-static {p1, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p3, p1, v2, v1, v0}, Lׅ/x21;->В(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :catch_0
    move-exception p1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const/16 v3, 0xa

    .line 65
    .line 66
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :goto_1
    const-string p2, "PlaylistProcessor"

    .line 71
    .line 72
    invoke-static {p2, p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 73
    .line 74
    .line 75
    return-void
.end method
