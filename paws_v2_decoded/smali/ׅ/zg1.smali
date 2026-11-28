.class public final Lׅ/zg1;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static В(Landroid/database/Cursor;Lcom/maxmpz/audioplayer/rest/RestProvider;)Lׅ/dx;
    .locals 13

    .line 1
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 13
    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    new-instance v0, Lׅ/dx;

    .line 17
    .line 18
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-direct {v0, v2, v3}, Lׅ/dx;-><init>(IZ)V

    .line 24
    .line 25
    .line 26
    const/4 v2, -0x1

    .line 27
    invoke-interface {p0, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 28
    .line 29
    .line 30
    new-instance v4, Lׅ/gk1;

    .line 31
    .line 32
    invoke-direct {v4}, Lׅ/gk1;-><init>()V

    .line 33
    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    :goto_0
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_9

    .line 43
    .line 44
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    const/4 v9, 0x6

    .line 49
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    invoke-interface {p0, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 54
    .line 55
    .line 56
    move-result-wide v10

    .line 57
    if-eqz v8, :cond_8

    .line 58
    .line 59
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    if-nez v12, :cond_1

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_1
    invoke-static {v9}, Lׅ/ww0;->k(I)Z

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    if-eqz v9, :cond_2

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-interface {p0, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-eqz v9, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    const/4 v9, 0x2

    .line 81
    invoke-interface {p0, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_4

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    invoke-virtual {v4, p1, v8}, Lׅ/gk1;->B(Landroid/content/Context;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    if-eq v9, v2, :cond_7

    .line 93
    .line 94
    if-eqz v9, :cond_5

    .line 95
    .line 96
    if-eq v9, v3, :cond_6

    .line 97
    .line 98
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 99
    .line 100
    :goto_1
    move-object v1, v8

    .line 101
    goto :goto_0

    .line 102
    :cond_6
    invoke-virtual {v0, v10, v11}, Lׅ/dx;->В(J)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    goto :goto_6

    .line 108
    :catch_0
    move-exception p0

    .line 109
    goto :goto_5

    .line 110
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_8
    :goto_2
    invoke-virtual {v0, v10, v11}, Lׅ/dx;->В(J)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_9
    if-lez v6, :cond_b

    .line 118
    .line 119
    if-nez v1, :cond_a

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_a
    new-instance p0, Lׅ/x20;

    .line 123
    .line 124
    invoke-direct {p0, v0, v1}, Lׅ/ad;-><init>(Lׅ/dx;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_b
    :goto_3
    if-lez v7, :cond_d

    .line 129
    .line 130
    if-nez v1, :cond_c

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_c
    new-instance p0, Lׅ/y20;

    .line 134
    .line 135
    invoke-direct {p0, v0, v1}, Lׅ/ad;-><init>(Lׅ/dx;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw p0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 139
    :cond_d
    :goto_4
    invoke-virtual {v4}, Lׅ/gk1;->close()V

    .line 140
    .line 141
    .line 142
    return-object v0

    .line 143
    :goto_5
    :try_start_1
    const-string p1, "RestMassOps"

    .line 144
    .line 145
    const-string v1, ""

    .line 146
    .line 147
    invoke-static {p1, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4}, Lׅ/gk1;->close()V

    .line 151
    .line 152
    .line 153
    return-object v0

    .line 154
    :goto_6
    invoke-virtual {v4}, Lׅ/gk1;->close()V

    .line 155
    .line 156
    .line 157
    throw p0
.end method
