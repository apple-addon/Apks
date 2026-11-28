.class public abstract Lׅ/fe1;
.super Lׅ/ge;
.source "_"

# interfaces
.implements Lׅ/hg1;
.implements Lׅ/jg1;
.implements Lׅ/wf1;
.implements Lׅ/sf1;
.implements Lׅ/ag1;
.implements Lׅ/ph1;


# static fields
.field public static final H:[Ljava/lang/String;

.field public static final K:[Ljava/lang/String;

.field public static final x:[Ljava/lang/String;

.field public static y:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    const-string v1, "txt"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/fe1;->x:[Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "eq_presets._id"

    .line 12
    .line 13
    filled-new-array {v0}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lׅ/fe1;->K:[Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "eq_presets.name"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lׅ/fe1;->H:[Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public static P0(Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;JZZZ)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "eq_presets"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    cmp-long v3, p5, v1

    .line 11
    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    const-string p8, " LEFT JOIN eq_preset_songs ON eq_preset_songs.preset_id=eq_presets._id AND eq_preset_songs.file_id="

    .line 15
    .line 16
    invoke-virtual {v0, p8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-eqz p8, :cond_1

    .line 24
    .line 25
    const-string p5, " LEFT JOIN eq_preset_songs ON eq_preset_songs.preset_id=eq_presets._id"

    .line 26
    .line 27
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    if-eqz p7, :cond_2

    .line 31
    .line 32
    const-string p5, " LEFT JOIN eq_preset_devices ON eq_preset_devices.preset_id=eq_presets._id"

    .line 33
    .line 34
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p5

    .line 41
    iput-object p5, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    const/4 v5, 0x1

    .line 45
    sget-object v1, Lׅ/fe1;->H:[Ljava/lang/String;

    .line 46
    .line 47
    move-object v0, p1

    .line 48
    move-object v2, p2

    .line 49
    move-object v3, p3

    .line 50
    invoke-static/range {v0 .. v5}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 51
    .line 52
    .line 53
    if-eqz p9, :cond_3

    .line 54
    .line 55
    const-string p1, " eq_presets.data_blob IS NOT NULL  OR bind_to_bt!=0 OR bind_to_cc!=0 OR bind_to_other!=0 OR bind_to_speaker!=0 OR bind_to_usb!=0 OR bind_to_wired!=0 OR meta_bound_device_name IS NOT NULL OR meta_bound_devices IS NOT NULL"

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    const-string p0, "name COLLATE NOCASE"

    .line 61
    .line 62
    iput-object p0, p4, Lׅ/cf1;->B:Ljava/lang/String;

    .line 63
    .line 64
    return-void
.end method

.method public static R0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;Ljava/lang/String;Z)Ljava/lang/String;
    .locals 8

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const p2, 0x7f080344

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    :cond_1
    sget-object p1, Lׅ/fe1;->y:Ljava/util/regex/Pattern;

    .line 17
    .line 18
    if-nez p1, :cond_2

    .line 19
    .line 20
    const-string p1, "\\(\\d+\\)$"

    .line 21
    .line 22
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sput-object p1, Lׅ/fe1;->y:Ljava/util/regex/Pattern;

    .line 27
    .line 28
    :cond_2
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x0

    .line 40
    const/4 v2, 0x2

    .line 41
    const/4 v3, 0x1

    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->start()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/2addr v0, v3

    .line 49
    const/16 v4, 0xa

    .line 50
    .line 51
    const/4 v5, -0x1

    .line 52
    invoke-static {p2, v0, v5, v4, v5}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-ltz v0, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const/4 v0, 0x2

    .line 60
    :goto_0
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->start()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    invoke-virtual {p2, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    goto :goto_1

    .line 69
    :cond_4
    const/4 v0, 0x2

    .line 70
    :goto_1
    invoke-static {p2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    :try_start_0
    const-string p2, "SELECT COUNT(_id) FROM eq_presets WHERE name=? AND parametric=?"

    .line 79
    .line 80
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 81
    .line 82
    .line 83
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 84
    const-wide/16 v4, 0x0

    .line 85
    .line 86
    if-eqz p3, :cond_5

    .line 87
    .line 88
    const-wide/16 p2, 0x1

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    move-wide p2, v4

    .line 92
    :goto_2
    :try_start_1
    invoke-virtual {p0, v2, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 93
    .line 94
    .line 95
    :goto_3
    const/16 p2, 0x32

    .line 96
    .line 97
    if-ge v1, p2, :cond_8

    .line 98
    .line 99
    if-nez v1, :cond_6

    .line 100
    .line 101
    move-object p2, p1

    .line 102
    goto :goto_4

    .line 103
    :cond_6
    add-int p2, v0, v1

    .line 104
    .line 105
    sub-int/2addr p2, v3

    .line 106
    new-instance p3, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v2, " ("

    .line 115
    .line 116
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string p2, ")"

    .line 123
    .line 124
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    :goto_4
    invoke-virtual {p0, v3, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 135
    .line 136
    .line 137
    move-result-wide v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    cmp-long p3, v6, v4

    .line 139
    .line 140
    if-nez p3, :cond_7

    .line 141
    .line 142
    :try_start_2
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 143
    .line 144
    .line 145
    return-object p2

    .line 146
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :catchall_0
    move-exception p2

    .line 150
    goto :goto_5

    .line 151
    :cond_8
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 152
    .line 153
    .line 154
    return-object p1

    .line 155
    :goto_5
    :try_start_3
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 156
    :catchall_1
    move-exception p3

    .line 157
    :try_start_4
    invoke-static {p0, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    throw p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 161
    :catchall_2
    return-object p1
.end method

.method public static W0(Landroid/content/ContentValues;)V
    .locals 5

    .line 1
    const-string v0, "__bind_to_track"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "__bind_to_cat"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "__bound_track_id"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "__bound_cat_uri"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "__bind_to_track_id"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "__unbind_to_track_id"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "__bind_to_cat_uri"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "__unbind_from_all_track_ids"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "__unbind_from_all_devices"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "__num_bind_devices"

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->getAsInteger(Ljava/lang/String;)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const/4 v2, 0x0

    .line 59
    :goto_0
    if-ge v2, v1, :cond_0

    .line 60
    .line 61
    new-instance v3, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v4, "__bind_to_device_"

    .line 64
    .line 65
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {p0, v3}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v4, "__device_"

    .line 81
    .line 82
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {p0, v3}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    new-instance v3, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    const-string v4, "__device_address_"

    .line 98
    .line 99
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {p0, v3}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v3, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    const-string v4, "__device_name_"

    .line 115
    .line 116
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {p0, v3}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    add-int/lit8 v2, v2, 0x1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_0
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->remove(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_1
    return-void
.end method

.method public static X0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;)V
    .locals 6

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lׅ/s21;->d()[Lׅ/ce1;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    const/16 v4, 0x8

    .line 13
    .line 14
    if-ge v3, v4, :cond_1

    .line 15
    .line 16
    aget-object v4, v1, v3

    .line 17
    .line 18
    iget-boolean v5, v4, Lׅ/ce1;->A:Z

    .line 19
    .line 20
    iget-object v4, v4, Lׅ/ce1;->В:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1, v4}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v0, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0}, Landroid/content/ContentValues;->size()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-lez p1, :cond_2

    .line 51
    .line 52
    const-string p1, "eq_presets"

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-virtual {p0, p1, v0, v1, v1}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method


# virtual methods
.method public final E0()I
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

.method public J0(Lׅ/ls0;Landroid/net/Uri;Ljava/util/ArrayList;[Ljava/lang/String;Lׅ/cf1;)Lׅ/ls0;
    .locals 2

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
    move-result-wide p4

    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    cmp-long p2, p4, v0

    .line 12
    .line 13
    if-eqz p2, :cond_0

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
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public final N0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 11

    .line 1
    const-string v0, "with_devices"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/yy1;->A(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v8

    .line 7
    const-string v0, "with_files"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lׅ/yy1;->A(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v9

    .line 13
    const-string v0, "exportableOnly"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lׅ/yy1;->A(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    const/4 v3, 0x0

    .line 20
    const-wide/16 v6, 0x0

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    move-object v1, p2

    .line 24
    move-object v4, p3

    .line 25
    move-object v5, p4

    .line 26
    invoke-static/range {v1 .. v10}, Lׅ/fe1;->P0(Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;JZZZ)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lׅ/fe1;->K:[Ljava/lang/String;

    .line 30
    .line 31
    return-object p1
.end method

.method public final Q0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JZ)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "UPDATE eq_presets SET "

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    const-string v2, "SELECT eq_presets.updated_at==share_blob_updated_at AND share_blob IS NOT NULL  FROM eq_presets WHERE _id=?"

    .line 5
    .line 6
    invoke-virtual {p2, v2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    .line 9
    move-result-object v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 10
    const/4 v3, 0x1

    .line 11
    :try_start_1
    invoke-virtual {v2, v3, p3, p4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    const-wide/16 v6, 0x0

    .line 19
    .line 20
    cmp-long v8, v4, v6

    .line 21
    .line 22
    if-nez v8, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, p1, p3, p4}, Lׅ/fe1;->S0(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    :try_start_2
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_0
    :try_start_3
    const-string p5, "share_blob"

    .line 35
    .line 36
    invoke-static {p5}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p5

    .line 40
    const-string v4, "share_blob_updated_at"

    .line 41
    .line 42
    invoke-static {v4}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const-string v5, "eq_presets.updated_at"

    .line 47
    .line 48
    invoke-static {v5}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    new-instance v6, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string p5, "=?, "

    .line 61
    .line 62
    invoke-virtual {v6, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string p5, "="

    .line 69
    .line 70
    invoke-virtual {v6, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p5, "  WHERE _id=?"

    .line 77
    .line 78
    invoke-virtual {v6, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p5

    .line 85
    invoke-virtual {p2, p5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 86
    .line 87
    .line 88
    move-result-object p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 89
    :try_start_4
    sget-object p5, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 90
    .line 91
    invoke-virtual {p1, p5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 92
    .line 93
    .line 94
    move-result-object p5

    .line 95
    invoke-virtual {p2, v3, p5}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V

    .line 96
    .line 97
    .line 98
    const/4 p5, 0x2

    .line 99
    invoke-virtual {p2, p5, p3, p4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 103
    .line 104
    .line 105
    :try_start_5
    invoke-interface {p2}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 106
    .line 107
    .line 108
    :goto_0
    :try_start_6
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 109
    .line 110
    .line 111
    return-object p1

    .line 112
    :catchall_0
    move-exception p1

    .line 113
    goto :goto_1

    .line 114
    :catchall_1
    move-exception p1

    .line 115
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 116
    :catchall_2
    move-exception p3

    .line 117
    :try_start_8
    invoke-static {p2, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    throw p3

    .line 121
    :cond_1
    if-eqz p5, :cond_2

    .line 122
    .line 123
    const-string p1, "RestEqPresets"

    .line 124
    .line 125
    const-string p5, "SELECT share_blob  FROM eq_presets WHERE _id=?"

    .line 126
    .line 127
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    filled-new-array {p3}, [Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    invoke-static {p2, p1, p5, p3}, Lׅ/i2;->K(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    goto :goto_0

    .line 140
    :cond_2
    const-string p1, ""
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :goto_1
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 144
    :catchall_3
    move-exception p2

    .line 145
    :try_start_a
    invoke-static {v2, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    throw p2
    :try_end_a
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 149
    :catch_0
    :catchall_4
    return-object v1
.end method

.method public final S0(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const-string v0, "eq_presets._data"

    .line 6
    .line 7
    const-string v2, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 8
    .line 9
    const-string v3, "eq_presets.name"

    .line 10
    .line 11
    filled-new-array {v3, v0, v2}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    filled-new-array {p2}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const-string v3, "eq_presets._id=?"

    .line 26
    .line 27
    move-object v0, p1

    .line 28
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 p2, 0x0

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-object p2

    .line 39
    :cond_0
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_6

    .line 44
    .line 45
    const/4 p3, 0x0

    .line 46
    invoke-interface {p1, p3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    const/4 v0, 0x2

    .line 51
    invoke-interface {p1, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-static {v0}, Lׅ/yn1;->g(Ljava/lang/String;)Lׅ/iq;

    .line 72
    .line 73
    .line 74
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    move-object p2, v0

    .line 78
    goto :goto_4

    .line 79
    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 80
    .line 81
    .line 82
    return-object p2

    .line 83
    :cond_3
    :try_start_1
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 84
    .line 85
    .line 86
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    if-nez v0, :cond_4

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 90
    .line 91
    .line 92
    return-object p2

    .line 93
    :cond_4
    :try_start_2
    new-instance v1, Lׅ/r71;

    .line 94
    .line 95
    invoke-direct {v1, v0}, Lׅ/r71;-><init>([B)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Lׅ/jq;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Lׅ/jq;->х(Lׅ/r71;)Lׅ/iq;

    .line 104
    .line 105
    .line 106
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    :goto_1
    if-nez v0, :cond_5

    .line 108
    .line 109
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 110
    .line 111
    .line 112
    return-object p2

    .line 113
    :cond_5
    :try_start_3
    iput-object p3, v0, Lׅ/iq;->Х:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {v0, v2}, Lׅ/s21;->N(Lׅ/iq;Z)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 119
    goto :goto_2

    .line 120
    :cond_6
    move-object p3, p2

    .line 121
    :goto_2
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 122
    .line 123
    .line 124
    if-eqz p3, :cond_8

    .line 125
    .line 126
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-nez p1, :cond_7

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_7
    return-object p3

    .line 134
    :cond_8
    :goto_3
    return-object p2

    .line 135
    :goto_4
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 136
    :catchall_1
    move-exception v0

    .line 137
    move-object p3, v0

    .line 138
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    throw p3
.end method

.method public final T0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Z)[Ljava/lang/CharSequence;
    .locals 10

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-eqz v3, :cond_8

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v4, p2

    .line 24
    goto :goto_6

    .line 25
    :cond_1
    :goto_0
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const-string p1, "_display_name"

    .line 30
    .line 31
    const-string v0, "mime_type"

    .line 32
    .line 33
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v9, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    move-object v5, p2

    .line 41
    :try_start_1
    invoke-virtual/range {v4 .. v9}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 42
    .line 43
    .line 44
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 45
    move-object v4, v5

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    :try_start_2
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_3

    .line 53
    .line 54
    invoke-interface {p1}, Landroid/database/Cursor;->getColumnCount()I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    const/4 v0, 0x1

    .line 59
    if-lt p2, v0, :cond_2

    .line 60
    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    goto :goto_1

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    move-object p2, v0

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->getColumnCount()I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    const/4 v1, 0x2

    .line 75
    if-lt p2, v1, :cond_3

    .line 76
    .line 77
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_4

    .line 81
    :goto_2
    :try_start_3
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 82
    :catchall_1
    move-exception v0

    .line 83
    :try_start_4
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :catchall_2
    move-exception v0

    .line 88
    :goto_3
    move-object p1, v0

    .line 89
    goto :goto_5

    .line 90
    :cond_3
    :goto_4
    const/4 p2, 0x0

    .line 91
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 92
    .line 93
    .line 94
    goto :goto_6

    .line 95
    :catchall_3
    move-exception v0

    .line 96
    move-object v4, v5

    .line 97
    goto :goto_3

    .line 98
    :catchall_4
    move-exception v0

    .line 99
    move-object v4, p2

    .line 100
    goto :goto_3

    .line 101
    :goto_5
    const-string p2, "RestEqPresets"

    .line 102
    .line 103
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 108
    .line 109
    .line 110
    :goto_6
    if-nez p3, :cond_4

    .line 111
    .line 112
    const-string p3, ""

    .line 113
    .line 114
    :cond_4
    invoke-static {p3}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p1}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    new-instance v5, Lׅ/ra0;

    .line 123
    .line 124
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 125
    .line 126
    .line 127
    move-object v1, p0

    .line 128
    invoke-virtual/range {v1 .. v6}, Lׅ/fe1;->V0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ee1;Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-eqz p1, :cond_5

    .line 133
    .line 134
    return-object p1

    .line 135
    :cond_5
    if-nez p4, :cond_7

    .line 136
    .line 137
    new-instance v5, Lׅ/wq;

    .line 138
    .line 139
    iget-object p1, v1, Lׅ/ge;->B:Lׅ/bf1;

    .line 140
    .line 141
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    const/4 p1, 0x0

    .line 145
    invoke-direct {v5, v2, p1}, Lׅ/wq;-><init>(Landroid/content/Context;B)V

    .line 146
    .line 147
    .line 148
    invoke-virtual/range {v1 .. v6}, Lׅ/fe1;->V0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ee1;Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-eqz p1, :cond_6

    .line 153
    .line 154
    return-object p1

    .line 155
    :cond_6
    new-instance p1, Ljava/lang/RuntimeException;

    .line 156
    .line 157
    invoke-direct {p1, v6}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw p1

    .line 161
    :cond_7
    new-instance p1, Ljava/lang/RuntimeException;

    .line 162
    .line 163
    invoke-direct {p1, v6}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw p1

    .line 167
    :cond_8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 168
    .line 169
    const-string p2, "!db"

    .line 170
    .line 171
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw p1
.end method

.method public final U0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Ljava/io/FileReader;Lׅ/ee1;Ljava/lang/String;)Lׅ/a00;
    .locals 10

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const p5, 0x7f080344

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p5

    .line 16
    :cond_1
    invoke-interface {p4, p3, p5}, Lׅ/ee1;->В(Ljava/io/FileReader;Ljava/lang/String;)[Lׅ/iq;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    if-eqz p3, :cond_c

    .line 21
    .line 22
    array-length p4, p3

    .line 23
    if-lez p4, :cond_c

    .line 24
    .line 25
    new-instance p4, Lׅ/a00;

    .line 26
    .line 27
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p5, p4, Lׅ/a00;->А:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 38
    .line 39
    .line 40
    :try_start_0
    array-length v0, p3

    .line 41
    const/4 v1, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    :goto_0
    if-ge v2, v0, :cond_9

    .line 44
    .line 45
    aget-object v3, p3, v2

    .line 46
    .line 47
    if-eqz v3, :cond_8

    .line 48
    .line 49
    iget-object v4, v3, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 50
    .line 51
    array-length v5, v4

    .line 52
    const/4 v6, 0x0

    .line 53
    :goto_1
    if-ge v6, v5, :cond_3

    .line 54
    .line 55
    aget-object v7, v4, v6

    .line 56
    .line 57
    invoke-virtual {v7}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    const/4 v9, 0x6

    .line 62
    if-le v8, v9, :cond_2

    .line 63
    .line 64
    const/4 v8, 0x2

    .line 65
    invoke-virtual {v7, v8}, Lcom/maxmpz/dsp/data/Band;->Р(I)Z

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    new-instance v4, Lׅ/jq;

    .line 76
    .line 77
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v3}, Lׅ/jq;->Х(Lׅ/iq;)Lׅ/r71;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    if-eqz v4, :cond_8

    .line 85
    .line 86
    iget-object v5, v3, Lׅ/iq;->Х:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v5, :cond_4

    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-nez v6, :cond_5

    .line 95
    .line 96
    :cond_4
    move-object v5, p5

    .line 97
    :cond_5
    invoke-virtual {v3}, Lׅ/iq;->К()Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-static {p2, p1, v5, v6}, Lׅ/fe1;->R0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;Ljava/lang/String;Z)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    iput-object v5, p4, Lׅ/a00;->А:Ljava/lang/Object;

    .line 106
    .line 107
    new-instance v6, Landroid/content/ContentValues;

    .line 108
    .line 109
    invoke-direct {v6}, Landroid/content/ContentValues;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v7, "eq_presets.name"

    .line 113
    .line 114
    invoke-static {v7}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-virtual {v6, v7, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const-string v5, "eq_presets.data_blob"

    .line 122
    .line 123
    invoke-static {v5}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {v4}, Lׅ/iv0;->y()[B

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v6, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 132
    .line 133
    .line 134
    const-string v4, "eq_presets._data"

    .line 135
    .line 136
    invoke-static {v4}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    const-string v5, ""

    .line 141
    .line 142
    invoke-virtual {v6, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const-string v4, "parametric"

    .line 146
    .line 147
    invoke-static {v4}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-virtual {v3}, Lׅ/iq;->К()Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_6

    .line 156
    .line 157
    const-string v5, "1"

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_6
    const-string v5, "0"

    .line 161
    .line 162
    :goto_3
    invoke-virtual {v6, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    const-string v4, "eq_presets"

    .line 166
    .line 167
    const/4 v5, 0x0

    .line 168
    invoke-virtual {p2, v4, v5, v6}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 169
    .line 170
    .line 171
    move-result-wide v4

    .line 172
    const-wide/16 v6, -0x1

    .line 173
    .line 174
    cmp-long v8, v4, v6

    .line 175
    .line 176
    if-eqz v8, :cond_8

    .line 177
    .line 178
    invoke-virtual {v3}, Lׅ/iq;->К()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_7

    .line 183
    .line 184
    iget v3, p4, Lׅ/a00;->В:I

    .line 185
    .line 186
    add-int/lit8 v3, v3, 0x1

    .line 187
    .line 188
    iput v3, p4, Lׅ/a00;->В:I

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_7
    iget v3, p4, Lׅ/a00;->B:I

    .line 192
    .line 193
    add-int/lit8 v3, v3, 0x1

    .line 194
    .line 195
    iput v3, p4, Lׅ/a00;->B:I

    .line 196
    .line 197
    :cond_8
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 198
    .line 199
    goto/16 :goto_0

    .line 200
    .line 201
    :cond_9
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 205
    .line 206
    .line 207
    iget p1, p4, Lׅ/a00;->В:I

    .line 208
    .line 209
    if-nez p1, :cond_b

    .line 210
    .line 211
    iget p1, p4, Lׅ/a00;->B:I

    .line 212
    .line 213
    if-eqz p1, :cond_a

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    .line 217
    .line 218
    invoke-direct {p1, p5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p1

    .line 222
    :cond_b
    :goto_5
    return-object p4

    .line 223
    :goto_6
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 224
    .line 225
    .line 226
    throw p1

    .line 227
    :cond_c
    new-instance p1, Ljava/lang/RuntimeException;

    .line 228
    .line 229
    invoke-direct {p1, p5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw p1
.end method

.method public final V0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ee1;Ljava/lang/String;)[Ljava/lang/CharSequence;
    .locals 8

    .line 1
    const/4 v1, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const-string v2, "r"

    .line 7
    .line 8
    invoke-virtual {v0, p3, v2}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    .line 11
    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 12
    if-eqz p3, :cond_3

    .line 13
    .line 14
    :try_start_1
    new-instance v5, Ljava/io/FileReader;

    .line 15
    .line 16
    invoke-virtual {p3}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {v5, v0}, Ljava/io/FileReader;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    .line 22
    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v6, p4

    .line 27
    move-object v7, p5

    .line 28
    :try_start_2
    invoke-virtual/range {v2 .. v7}, Lׅ/fe1;->U0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Ljava/io/FileReader;Lׅ/ee1;Ljava/lang/String;)Lׅ/a00;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget p2, p1, Lׅ/a00;->В:I

    .line 33
    .line 34
    const/4 p4, 0x0

    .line 35
    const/4 p5, 0x1

    .line 36
    const v0, 0x7f080342

    .line 37
    .line 38
    .line 39
    if-lez p2, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    new-array v2, p5, [Ljava/lang/Object;

    .line 46
    .line 47
    aput-object p2, v2, p4

    .line 48
    .line 49
    invoke-virtual {v3, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    iget v0, p1, Lׅ/a00;->В:I

    .line 54
    .line 55
    if-ne v0, p5, :cond_0

    .line 56
    .line 57
    iget-object p1, p1, Lׅ/a00;->А:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, Ljava/lang/String;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move-object p1, v1

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    iget v2, p1, Lׅ/a00;->B:I

    .line 68
    .line 69
    const v4, 0x7f080341

    .line 70
    .line 71
    .line 72
    if-lez v2, :cond_2

    .line 73
    .line 74
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    new-array v0, p5, [Ljava/lang/Object;

    .line 79
    .line 80
    aput-object p2, v0, p4

    .line 81
    .line 82
    invoke-virtual {v3, v4, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iget v0, p1, Lׅ/a00;->B:I

    .line 87
    .line 88
    if-ne v0, p5, :cond_0

    .line 89
    .line 90
    iget-object p1, p1, Lׅ/a00;->А:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p1, Ljava/lang/String;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    new-array v2, p5, [Ljava/lang/Object;

    .line 100
    .line 101
    aput-object p2, v2, p4

    .line 102
    .line 103
    invoke-virtual {v3, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    iget p1, p1, Lׅ/a00;->B:I

    .line 108
    .line 109
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-array v0, p5, [Ljava/lang/Object;

    .line 114
    .line 115
    aput-object p1, v0, p4

    .line 116
    .line 117
    invoke-virtual {v3, v4, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    :goto_0
    const/4 v0, 0x2

    .line 122
    new-array v0, v0, [Ljava/lang/CharSequence;

    .line 123
    .line 124
    aput-object p2, v0, p4

    .line 125
    .line 126
    aput-object p1, v0, p5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 127
    .line 128
    :try_start_3
    invoke-interface {v5}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 129
    .line 130
    .line 131
    :try_start_4
    invoke-interface {p3}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 132
    .line 133
    .line 134
    return-object v0

    .line 135
    :catchall_1
    move-exception v0

    .line 136
    move-object p1, v0

    .line 137
    goto :goto_2

    .line 138
    :goto_1
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 139
    :catchall_2
    move-exception v0

    .line 140
    move-object p2, v0

    .line 141
    :try_start_6
    invoke-static {v5, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 145
    :goto_2
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 146
    :catchall_3
    move-exception v0

    .line 147
    move-object p2, v0

    .line 148
    :try_start_8
    invoke-static {p3, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    throw p2

    .line 152
    :cond_3
    invoke-static {p3, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 153
    .line 154
    .line 155
    :catchall_4
    return-object v1
.end method

.method public final Y(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    const-string p1, "(preset IS NOT 0)"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, " AND (preset IS NOT 0)"

    .line 7
    .line 8
    invoke-virtual {p4, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    const-string p3, "eq_presets"

    .line 13
    .line 14
    invoke-virtual {p2, p3, p1, p5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final Y0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JLandroid/content/ContentValues;)I
    .locals 27

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-wide/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v3, p5

    .line 6
    .line 7
    const-wide/16 v5, 0x0

    .line 8
    .line 9
    cmp-long v7, v1, v5

    .line 10
    .line 11
    if-nez v7, :cond_0

    .line 12
    .line 13
    const/16 v19, 0x0

    .line 14
    .line 15
    goto/16 :goto_d

    .line 16
    .line 17
    :cond_0
    const-string v7, "__unbind_from_all_devices"

    .line 18
    .line 19
    invoke-virtual {v3, v7}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    const/4 v8, 0x2

    .line 24
    const/4 v9, 0x1

    .line 25
    if-eqz v7, :cond_2

    .line 26
    .line 27
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-eqz v7, :cond_2

    .line 32
    .line 33
    :try_start_0
    const-string v7, "DELETE FROM eq_preset_devices WHERE preset_id=?"

    .line 34
    .line 35
    invoke-virtual {v0, v7}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 36
    .line 37
    .line 38
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 39
    :try_start_1
    invoke-virtual {v7, v9, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 43
    .line 44
    .line 45
    const-string v11, "UPDATE eq_presets SET bind_to_speaker=0, bind_to_wired=0, bind_to_bt=0, bind_to_usb=0, bind_to_other=0, bind_to_cc=0 WHERE _id=?"

    .line 46
    .line 47
    invoke-virtual {v0, v11}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 48
    .line 49
    .line 50
    move-result-object v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    :try_start_2
    invoke-virtual {v11, v9, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    .line 56
    .line 57
    invoke-static {v7}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v11}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    move-wide/from16 v16, v5

    .line 64
    .line 65
    const/16 v19, 0x0

    .line 66
    .line 67
    goto/16 :goto_7

    .line 68
    .line 69
    :catchall_0
    move-exception v0

    .line 70
    move-object v10, v7

    .line 71
    goto :goto_1

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    move-object v10, v7

    .line 74
    :goto_0
    const/4 v11, 0x0

    .line 75
    goto :goto_1

    .line 76
    :catchall_2
    move-exception v0

    .line 77
    const/4 v10, 0x0

    .line 78
    goto :goto_0

    .line 79
    :goto_1
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v11}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_2
    const-string v7, "__num_bind_devices"

    .line 87
    .line 88
    invoke-virtual {v3, v7}, Landroid/content/ContentValues;->getAsInteger(Ljava/lang/String;)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    if-eqz v7, :cond_1

    .line 93
    .line 94
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v11

    .line 98
    if-lez v11, :cond_1

    .line 99
    .line 100
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    :try_start_3
    const-string v11, "REPLACE INTO eq_preset_devices (device, device_address, device_name, preset_id) VALUES (?, ?, ?, ?)"

    .line 105
    .line 106
    invoke-virtual {v0, v11}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 107
    .line 108
    .line 109
    move-result-object v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 110
    :try_start_4
    const-string v12, "DELETE FROM eq_preset_devices WHERE device=? AND device_address=? AND preset_id=?"

    .line 111
    .line 112
    invoke-virtual {v0, v12}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 113
    .line 114
    .line 115
    move-result-object v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 116
    const/4 v13, 0x0

    .line 117
    :goto_2
    if-ge v13, v7, :cond_7

    .line 118
    .line 119
    :try_start_5
    new-instance v14, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v15, "__device_"

    .line 125
    .line 126
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    invoke-virtual {v3, v14}, Landroid/content/ContentValues;->getAsInteger(Ljava/lang/String;)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v14

    .line 140
    new-instance v15, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    move-wide/from16 v16, v5

    .line 146
    .line 147
    const-string v5, "__device_address_"

    .line 148
    .line 149
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-virtual {v3, v5}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    new-instance v6, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    const-string v15, "__device_name_"

    .line 169
    .line 170
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-virtual {v3, v6}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    new-instance v15, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    const-string v10, "__bind_to_device_"

    .line 190
    .line 191
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v10

    .line 201
    invoke-virtual {v3, v10}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    if-eqz v14, :cond_6

    .line 206
    .line 207
    if-eqz v10, :cond_6

    .line 208
    .line 209
    if-eqz v6, :cond_6

    .line 210
    .line 211
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 212
    .line 213
    .line 214
    move-result v15

    .line 215
    if-nez v15, :cond_3

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_3
    if-eqz v5, :cond_6

    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 221
    .line 222
    .line 223
    move-result v15

    .line 224
    if-nez v15, :cond_4

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_4
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 228
    .line 229
    .line 230
    move-result v10

    .line 231
    const/4 v15, 0x3

    .line 232
    if-eqz v10, :cond_5

    .line 233
    .line 234
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    move-object/from16 v20, v5

    .line 239
    .line 240
    const/16 v19, 0x0

    .line 241
    .line 242
    int-to-long v4, v10

    .line 243
    invoke-virtual {v11, v9, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 244
    .line 245
    .line 246
    move-object/from16 v4, v20

    .line 247
    .line 248
    invoke-virtual {v11, v8, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v11, v15, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 252
    .line 253
    .line 254
    const/4 v4, 0x4

    .line 255
    invoke-virtual {v11, v4, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :catchall_3
    move-exception v0

    .line 263
    move-object v10, v11

    .line 264
    goto/16 :goto_6

    .line 265
    .line 266
    :cond_5
    move-object v4, v5

    .line 267
    const/16 v19, 0x0

    .line 268
    .line 269
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    int-to-long v5, v5

    .line 274
    invoke-virtual {v12, v9, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v12, v8, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v12, v15, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 284
    .line 285
    .line 286
    goto :goto_4

    .line 287
    :cond_6
    :goto_3
    move-object v4, v5

    .line 288
    const/16 v19, 0x0

    .line 289
    .line 290
    const-string v5, "RestEqPresets"

    .line 291
    .line 292
    new-instance v15, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 295
    .line 296
    .line 297
    const-string v8, "bindDevices FAIL device bind="

    .line 298
    .line 299
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    const-string v8, " presetId="

    .line 306
    .line 307
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v15, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const-string v8, " #="

    .line 314
    .line 315
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    const-string v8, " device="

    .line 322
    .line 323
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    const-string v8, " deviceName="

    .line 330
    .line 331
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    const-string v6, " deviceAddress="

    .line 338
    .line 339
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    new-instance v6, Ljava/lang/Exception;

    .line 350
    .line 351
    invoke-direct {v6}, Ljava/lang/Exception;-><init>()V

    .line 352
    .line 353
    .line 354
    invoke-static {v5, v4, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 355
    .line 356
    .line 357
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 358
    .line 359
    move-wide/from16 v5, v16

    .line 360
    .line 361
    const/4 v8, 0x2

    .line 362
    goto/16 :goto_2

    .line 363
    .line 364
    :cond_7
    move-wide/from16 v16, v5

    .line 365
    .line 366
    const/16 v19, 0x0

    .line 367
    .line 368
    invoke-static {v11}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 369
    .line 370
    .line 371
    invoke-static {v12}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 372
    .line 373
    .line 374
    goto :goto_7

    .line 375
    :catchall_4
    move-exception v0

    .line 376
    move-object v10, v11

    .line 377
    :goto_5
    const/4 v12, 0x0

    .line 378
    goto :goto_6

    .line 379
    :catchall_5
    move-exception v0

    .line 380
    const/4 v10, 0x0

    .line 381
    goto :goto_5

    .line 382
    :goto_6
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 383
    .line 384
    .line 385
    invoke-static {v12}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 386
    .line 387
    .line 388
    throw v0

    .line 389
    :goto_7
    const-string v4, "__unbind_from_all_track_ids"

    .line 390
    .line 391
    invoke-virtual {v3, v4}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    if-eqz v4, :cond_8

    .line 396
    .line 397
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    if-eqz v4, :cond_8

    .line 402
    .line 403
    :try_start_6
    const-string v3, "DELETE FROM eq_preset_songs WHERE preset_id=?"

    .line 404
    .line 405
    invoke-virtual {v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 406
    .line 407
    .line 408
    move-result-object v10
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    .line 409
    :try_start_7
    invoke-virtual {v10, v9, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 413
    .line 414
    .line 415
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 416
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 417
    .line 418
    .line 419
    return v0

    .line 420
    :catchall_6
    move-exception v0

    .line 421
    goto :goto_8

    .line 422
    :catchall_7
    move-exception v0

    .line 423
    const/4 v10, 0x0

    .line 424
    :goto_8
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 425
    .line 426
    .line 427
    throw v0

    .line 428
    :cond_8
    const-string v4, "__bound_track_id"

    .line 429
    .line 430
    invoke-virtual {v3, v4}, Landroid/content/ContentValues;->getAsLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    if-eqz v4, :cond_a

    .line 435
    .line 436
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 437
    .line 438
    .line 439
    move-result-wide v5

    .line 440
    cmp-long v7, v5, v16

    .line 441
    .line 442
    if-eqz v7, :cond_a

    .line 443
    .line 444
    const-string v5, "__bind_to_track"

    .line 445
    .line 446
    invoke-virtual {v3, v5}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    if-eqz v5, :cond_a

    .line 451
    .line 452
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 453
    .line 454
    .line 455
    move-result v5

    .line 456
    if-eqz v5, :cond_9

    .line 457
    .line 458
    :goto_9
    const/4 v5, 0x0

    .line 459
    goto :goto_a

    .line 460
    :cond_9
    move-object v5, v4

    .line 461
    const/4 v4, 0x0

    .line 462
    goto :goto_a

    .line 463
    :cond_a
    const/4 v4, 0x0

    .line 464
    goto :goto_9

    .line 465
    :goto_a
    const-string v6, "__bound_cat_uri"

    .line 466
    .line 467
    invoke-virtual {v3, v6}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    if-eqz v6, :cond_c

    .line 472
    .line 473
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 474
    .line 475
    .line 476
    move-result v7

    .line 477
    if-nez v7, :cond_b

    .line 478
    .line 479
    goto :goto_b

    .line 480
    :cond_b
    const-string v7, "__bind_to_cat"

    .line 481
    .line 482
    invoke-virtual {v3, v7}, Landroid/content/ContentValues;->getAsBoolean(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 483
    .line 484
    .line 485
    move-result-object v7

    .line 486
    if-eqz v7, :cond_c

    .line 487
    .line 488
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 489
    .line 490
    .line 491
    move-result v7

    .line 492
    if-eqz v7, :cond_c

    .line 493
    .line 494
    goto :goto_c

    .line 495
    :cond_c
    :goto_b
    const/4 v6, 0x0

    .line 496
    :goto_c
    if-nez v4, :cond_d

    .line 497
    .line 498
    if-nez v5, :cond_d

    .line 499
    .line 500
    const-string v4, "__bind_to_track_id"

    .line 501
    .line 502
    invoke-virtual {v3, v4}, Landroid/content/ContentValues;->getAsLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 503
    .line 504
    .line 505
    move-result-object v4

    .line 506
    const-string v5, "__unbind_to_track_id"

    .line 507
    .line 508
    invoke-virtual {v3, v5}, Landroid/content/ContentValues;->getAsLong(Ljava/lang/String;)Ljava/lang/Long;

    .line 509
    .line 510
    .line 511
    move-result-object v5

    .line 512
    :cond_d
    if-nez v6, :cond_e

    .line 513
    .line 514
    const-string v6, "__bind_to_cat_uri"

    .line 515
    .line 516
    invoke-virtual {v3, v6}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    :cond_e
    if-nez v4, :cond_10

    .line 521
    .line 522
    if-nez v5, :cond_10

    .line 523
    .line 524
    if-eqz v6, :cond_f

    .line 525
    .line 526
    goto :goto_e

    .line 527
    :cond_f
    :goto_d
    return v19

    .line 528
    :cond_10
    :goto_e
    :try_start_8
    const-string v3, "REPLACE INTO eq_preset_songs (file_id, preset_id) VALUES (?, ?)"

    .line 529
    .line 530
    invoke-virtual {v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 531
    .line 532
    .line 533
    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_b

    .line 534
    if-eqz v4, :cond_11

    .line 535
    .line 536
    :try_start_9
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 537
    .line 538
    .line 539
    move-result-wide v4

    .line 540
    invoke-virtual {v3, v9, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 541
    .line 542
    .line 543
    const/4 v0, 0x2

    .line 544
    invoke-virtual {v3, v0, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    :goto_f
    const/4 v10, 0x0

    .line 552
    goto :goto_12

    .line 553
    :catchall_8
    move-exception v0

    .line 554
    const/16 v18, 0x0

    .line 555
    .line 556
    move-object/from16 v5, p0

    .line 557
    .line 558
    :goto_10
    move-object v10, v3

    .line 559
    goto/16 :goto_17

    .line 560
    .line 561
    :cond_11
    if-eqz v5, :cond_12

    .line 562
    .line 563
    const-string v4, "DELETE FROM eq_preset_songs WHERE file_id=? AND preset_id=?"

    .line 564
    .line 565
    invoke-virtual {v0, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 566
    .line 567
    .line 568
    move-result-object v10
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 569
    :try_start_a
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 570
    .line 571
    .line 572
    move-result-wide v4

    .line 573
    invoke-virtual {v10, v9, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 574
    .line 575
    .line 576
    const/4 v0, 0x2

    .line 577
    invoke-virtual {v10, v0, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v10}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 581
    .line 582
    .line 583
    move-result v0

    .line 584
    goto :goto_12

    .line 585
    :catchall_9
    move-exception v0

    .line 586
    move-object/from16 v5, p0

    .line 587
    .line 588
    :goto_11
    move-object/from16 v18, v10

    .line 589
    .line 590
    goto :goto_10

    .line 591
    :cond_12
    const/4 v0, 0x0

    .line 592
    goto :goto_f

    .line 593
    :goto_12
    if-eqz v6, :cond_17

    .line 594
    .line 595
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 596
    .line 597
    .line 598
    move-result-object v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    .line 599
    move-object/from16 v5, p0

    .line 600
    .line 601
    :try_start_b
    iget-object v6, v5, Lׅ/ge;->B:Lׅ/bf1;

    .line 602
    .line 603
    invoke-virtual {v6, v4}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 604
    .line 605
    .line 606
    move-result-object v6

    .line 607
    instance-of v7, v6, Lׅ/bg1;

    .line 608
    .line 609
    if-eqz v7, :cond_18

    .line 610
    .line 611
    new-instance v7, Landroid/os/Bundle;

    .line 612
    .line 613
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 614
    .line 615
    .line 616
    const-string v8, "num_cats"

    .line 617
    .line 618
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 619
    .line 620
    .line 621
    instance-of v8, v6, Lׅ/ig1;

    .line 622
    .line 623
    if-eqz v8, :cond_14

    .line 624
    .line 625
    new-array v8, v9, [J

    .line 626
    .line 627
    aput-wide v16, v8, v19

    .line 628
    .line 629
    :cond_13
    :goto_13
    move-object/from16 v23, v8

    .line 630
    .line 631
    goto :goto_14

    .line 632
    :cond_14
    new-array v8, v9, [J

    .line 633
    .line 634
    move-object v11, v6

    .line 635
    check-cast v11, Lׅ/rg1;

    .line 636
    .line 637
    invoke-interface {v11}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 638
    .line 639
    .line 640
    move-result-object v11

    .line 641
    invoke-interface {v11, v4}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 642
    .line 643
    .line 644
    move-result-wide v11

    .line 645
    aput-wide v11, v8, v19

    .line 646
    .line 647
    instance-of v13, v6, Lׅ/te1;

    .line 648
    .line 649
    if-eqz v13, :cond_13

    .line 650
    .line 651
    neg-long v11, v11

    .line 652
    aput-wide v11, v8, v19

    .line 653
    .line 654
    goto :goto_13

    .line 655
    :catchall_a
    move-exception v0

    .line 656
    goto :goto_11

    .line 657
    :goto_14
    move-object v8, v6

    .line 658
    check-cast v8, Lׅ/rg1;

    .line 659
    .line 660
    const/4 v11, 0x0

    .line 661
    invoke-interface {v8, v11, v4}, Lׅ/rg1;->k0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 662
    .line 663
    .line 664
    move-result-object v22

    .line 665
    new-instance v21, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 666
    .line 667
    const/16 v24, 0x0

    .line 668
    .line 669
    const/16 v26, 0x10

    .line 670
    .line 671
    move-object/from16 v25, v7

    .line 672
    .line 673
    invoke-direct/range {v21 .. v26}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 674
    .line 675
    .line 676
    move-object/from16 v4, v21

    .line 677
    .line 678
    check-cast v6, Lׅ/bg1;

    .line 679
    .line 680
    const-string v7, "folder_files._id"

    .line 681
    .line 682
    filled-new-array {v7}, [Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v7

    .line 686
    move-object/from16 v8, p1

    .line 687
    .line 688
    const/4 v11, 0x0

    .line 689
    invoke-interface {v6, v8, v4, v7, v11}, Lׅ/bg1;->D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 690
    .line 691
    .line 692
    move-result-object v4

    .line 693
    if-eqz v4, :cond_18

    .line 694
    .line 695
    :cond_15
    :goto_15
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 696
    .line 697
    .line 698
    move-result v6

    .line 699
    if-eqz v6, :cond_16

    .line 700
    .line 701
    invoke-interface {v4, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 702
    .line 703
    .line 704
    move-result-wide v6

    .line 705
    cmp-long v8, v6, v16

    .line 706
    .line 707
    if-eqz v8, :cond_15

    .line 708
    .line 709
    invoke-virtual {v3, v9, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 710
    .line 711
    .line 712
    const/4 v6, 0x2

    .line 713
    invoke-virtual {v3, v6, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 714
    .line 715
    .line 716
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 717
    .line 718
    .line 719
    move-result v7

    .line 720
    add-int/2addr v0, v7

    .line 721
    goto :goto_15

    .line 722
    :cond_16
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    .line 723
    .line 724
    .line 725
    goto :goto_16

    .line 726
    :cond_17
    move-object/from16 v5, p0

    .line 727
    .line 728
    :cond_18
    :goto_16
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 729
    .line 730
    .line 731
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 732
    .line 733
    .line 734
    return v0

    .line 735
    :catchall_b
    move-exception v0

    .line 736
    move-object/from16 v5, p0

    .line 737
    .line 738
    const/4 v10, 0x0

    .line 739
    const/16 v18, 0x0

    .line 740
    .line 741
    :goto_17
    invoke-static {v10}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 742
    .line 743
    .line 744
    invoke-static/range {v18 .. v18}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 745
    .line 746
    .line 747
    throw v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 8

    .line 1
    new-instance p3, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {p3, p4}, Landroid/content/ContentValues;-><init>(Landroid/content/ContentValues;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, Lׅ/fe1;->W0(Landroid/content/ContentValues;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "eq_presets.updated_at"

    .line 10
    .line 11
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p3, v0}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p3, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    :try_start_0
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 33
    .line 34
    .line 35
    invoke-static {p2, p3}, Lׅ/fe1;->X0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "eq_presets"

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p2, v0, v1, p3}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 45
    move-object v2, p0

    .line 46
    move-object v3, p1

    .line 47
    move-object v4, p2

    .line 48
    move-object v7, p4

    .line 49
    :try_start_1
    invoke-virtual/range {v2 .. v7}, Lׅ/fe1;->Y0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JLandroid/content/ContentValues;)I

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 56
    .line 57
    .line 58
    return-wide v5

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    :goto_0
    move-object p1, v0

    .line 61
    goto :goto_1

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    move-object v4, p2

    .line 64
    goto :goto_0

    .line 65
    :goto_1
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p3}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v4

    .line 6
    const-string p3, "eq_presets.updated_at"

    .line 7
    .line 8
    invoke-static {p3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p4, p3}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    const-string v1, "eq_presets.name"

    .line 19
    .line 20
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p4, v1}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    const-string v1, "eq_presets._data"

    .line 31
    .line 32
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p4, v1}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    const-string v1, "eq_presets.data_blob"

    .line 43
    .line 44
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p4, v1}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    const-string v1, "parametric"

    .line 55
    .line 56
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p4, v1}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v1

    .line 70
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p4, p3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 78
    .line 79
    .line 80
    const-wide/16 v1, 0x0

    .line 81
    .line 82
    cmp-long p3, v4, v1

    .line 83
    .line 84
    if-eqz p3, :cond_2

    .line 85
    .line 86
    move-object v1, p0

    .line 87
    move-object v2, p1

    .line 88
    move-object v3, p2

    .line 89
    move-object v6, p4

    .line 90
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lׅ/fe1;->Y0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JLandroid/content/ContentValues;)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    goto :goto_0

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    move-object p1, v0

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    move-object v3, p2

    .line 99
    move-object v6, p4

    .line 100
    const/4 p1, 0x0

    .line 101
    :goto_0
    invoke-static {v6}, Lׅ/fe1;->W0(Landroid/content/ContentValues;)V

    .line 102
    .line 103
    .line 104
    if-eqz p3, :cond_4

    .line 105
    .line 106
    invoke-static {v3, v6}, Lׅ/fe1;->X0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;)V

    .line 107
    .line 108
    .line 109
    if-eqz p5, :cond_3

    .line 110
    .line 111
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    if-nez p2, :cond_4

    .line 116
    .line 117
    :cond_3
    const-string p5, "_id=?"

    .line 118
    .line 119
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    filled-new-array {p2}, [Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p6

    .line 127
    :cond_4
    invoke-virtual {v6}, Landroid/content/ContentValues;->size()I

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    if-lez p2, :cond_5

    .line 132
    .line 133
    const-string p2, "eq_presets"

    .line 134
    .line 135
    invoke-virtual {v3, p2, v6, p5, p6}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    :cond_5
    const-string p2, "UPDATE eq_presets SET meta_bound_devices=(SELECT GROUP_CONCAT(device) FROM eq_preset_devices WHERE preset_id=eq_presets._id), meta_bound_device_name=(SELECT device||\'-\'||device_name FROM eq_preset_devices WHERE preset_id=eq_presets._id LIMIT 1)"

    .line 140
    .line 141
    invoke-virtual {v3, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 148
    .line 149
    .line 150
    add-int/2addr v0, p1

    .line 151
    return v0

    .line 152
    :goto_1
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 153
    .line 154
    .line 155
    throw p1
.end method

.method public final u0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Ljava/util/ArrayList;Lׅ/gk1;Landroid/content/Intent;)V
    .locals 7

    .line 1
    invoke-virtual {p3}, Ljava/util/ArrayList;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 5
    .line 6
    array-length p4, p2

    .line 7
    if-nez p4, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const-string p4, "application/json"

    .line 18
    .line 19
    invoke-virtual {p5, p4}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const v0, 0x7f080846

    .line 30
    .line 31
    .line 32
    invoke-virtual {p4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p4

    .line 36
    const-string v0, "android.intent.extra.TITLE"

    .line 37
    .line 38
    invoke-virtual {p5, v0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    iget-object p4, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 42
    .line 43
    iget-object p4, p4, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 44
    .line 45
    invoke-virtual {p4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    const-string p5, "eq_presets_file"

    .line 50
    .line 51
    invoke-virtual {p4, p5}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    invoke-virtual {p4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 56
    .line 57
    .line 58
    move-result-object p4

    .line 59
    array-length p5, p2

    .line 60
    const/4 v0, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    :goto_0
    if-ge v6, p5, :cond_3

    .line 63
    .line 64
    aget-wide v3, p2, v6

    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    move-object v0, p0

    .line 68
    move-object v1, p1

    .line 69
    invoke-virtual/range {v0 .. v5}, Lׅ/fe1;->Q0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JZ)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    invoke-virtual {p4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p1, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 95
    .line 96
    move-object p1, v1

    .line 97
    goto :goto_0

    .line 98
    :cond_3
    :goto_1
    return-void
.end method
