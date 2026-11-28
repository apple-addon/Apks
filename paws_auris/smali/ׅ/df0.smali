.class public final synthetic Lׅ/df0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic B:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic H:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic K:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic P:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic X:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic x:Lׅ/hf0;

.field public final synthetic y:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic Р:Lkotlin/jvm/internal/Ref$IntRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lׅ/hf0;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/df0;->B:Lkotlin/jvm/internal/Ref$IntRef;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/df0;->A:Lkotlin/jvm/internal/Ref$IntRef;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/df0;->X:Lkotlin/jvm/internal/Ref$IntRef;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/df0;->x:Lׅ/hf0;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/df0;->y:Lkotlin/jvm/internal/Ref$IntRef;

    .line 13
    .line 14
    iput-object p6, p0, Lׅ/df0;->K:Lkotlin/jvm/internal/Ref$IntRef;

    .line 15
    .line 16
    iput-object p7, p0, Lׅ/df0;->H:Lkotlin/jvm/internal/Ref$IntRef;

    .line 17
    .line 18
    iput-object p8, p0, Lׅ/df0;->Р:Lkotlin/jvm/internal/Ref$IntRef;

    .line 19
    .line 20
    iput-object p9, p0, Lׅ/df0;->P:Lkotlin/jvm/internal/Ref$IntRef;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "ImporterImpl"

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/df0;->B:Lkotlin/jvm/internal/Ref$IntRef;

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/df0;->A:Lkotlin/jvm/internal/Ref$IntRef;

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/df0;->X:Lkotlin/jvm/internal/Ref$IntRef;

    .line 10
    .line 11
    iget-object v5, v1, Lׅ/df0;->x:Lׅ/hf0;

    .line 12
    .line 13
    iget-object v6, v1, Lׅ/df0;->y:Lkotlin/jvm/internal/Ref$IntRef;

    .line 14
    .line 15
    iget-object v7, v1, Lׅ/df0;->Р:Lkotlin/jvm/internal/Ref$IntRef;

    .line 16
    .line 17
    iget-object v8, v1, Lׅ/df0;->P:Lkotlin/jvm/internal/Ref$IntRef;

    .line 18
    .line 19
    move-object/from16 v9, p1

    .line 20
    .line 21
    check-cast v9, Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    if-eqz v9, :cond_7

    .line 24
    .line 25
    :try_start_0
    const-string v10, "SELECT name, type, value FROM prefs WHERE file=1"

    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    invoke-virtual {v9, v10, v11}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 29
    .line 30
    .line 31
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 32
    if-eqz v10, :cond_6

    .line 33
    .line 34
    :goto_0
    :try_start_1
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 35
    .line 36
    .line 37
    move-result v12

    .line 38
    if-eqz v12, :cond_6

    .line 39
    .line 40
    const/4 v12, 0x0

    .line 41
    invoke-interface {v10, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v12

    .line 45
    iget-object v13, v5, Lׅ/hf0;->Х:Ljava/util/regex/Matcher;

    .line 46
    .line 47
    iget-object v14, v5, Lׅ/hf0;->x:Ljava/util/regex/Matcher;

    .line 48
    .line 49
    invoke-virtual {v13, v12}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 50
    .line 51
    .line 52
    move-result-object v13

    .line 53
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->matches()Z

    .line 54
    .line 55
    .line 56
    move-result v13

    .line 57
    const/4 v15, 0x1

    .line 58
    if-eqz v13, :cond_0

    .line 59
    .line 60
    iget v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 61
    .line 62
    add-int/2addr v12, v15

    .line 63
    iput v12, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object v2, v0

    .line 68
    goto :goto_3

    .line 69
    :cond_0
    iget-object v13, v5, Lׅ/hf0;->X:Ljava/util/regex/Matcher;

    .line 70
    .line 71
    invoke-virtual {v13, v12}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 72
    .line 73
    .line 74
    move-result-object v13

    .line 75
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->matches()Z

    .line 76
    .line 77
    .line 78
    move-result v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    iget-object v11, v1, Lׅ/df0;->K:Lkotlin/jvm/internal/Ref$IntRef;

    .line 80
    .line 81
    if-eqz v13, :cond_1

    .line 82
    .line 83
    :try_start_2
    iget v12, v11, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 84
    .line 85
    add-int/2addr v12, v15

    .line 86
    iput v12, v11, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 87
    .line 88
    :goto_1
    const/4 v11, 0x0

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-virtual {v14, v12}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 91
    .line 92
    .line 93
    move-result-object v13

    .line 94
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->matches()Z

    .line 95
    .line 96
    .line 97
    move-result v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 98
    move-object/from16 v16, v6

    .line 99
    .line 100
    iget-object v6, v1, Lׅ/df0;->H:Lkotlin/jvm/internal/Ref$IntRef;

    .line 101
    .line 102
    if-eqz v13, :cond_3

    .line 103
    .line 104
    :try_start_3
    invoke-virtual {v14, v15}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    iget-object v13, v5, Lׅ/hf0;->y:Ljava/util/LinkedHashMap;

    .line 109
    .line 110
    invoke-interface {v13, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    if-eqz v12, :cond_2

    .line 115
    .line 116
    iget v6, v11, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 117
    .line 118
    add-int/2addr v6, v15

    .line 119
    iput v6, v11, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    iget v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 123
    .line 124
    add-int/2addr v11, v15

    .line 125
    iput v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 126
    .line 127
    :goto_2
    move-object/from16 v6, v16

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_3
    iget-object v11, v5, Lׅ/hf0;->у:Ljava/util/regex/Matcher;

    .line 131
    .line 132
    invoke-virtual {v11, v12}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    if-eqz v11, :cond_4

    .line 141
    .line 142
    iget v6, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 143
    .line 144
    add-int/2addr v6, v15

    .line 145
    iput v6, v7, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_4
    iget-object v11, v5, Lׅ/d30;->х:[Ljava/lang/String;

    .line 149
    .line 150
    invoke-static {v11, v12}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v11

    .line 154
    if-eqz v11, :cond_5

    .line 155
    .line 156
    iget v6, v8, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 157
    .line 158
    add-int/2addr v6, v15

    .line 159
    iput v6, v8, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    iget v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 163
    .line 164
    add-int/2addr v11, v15

    .line 165
    iput v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->element:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_6
    move-object v5, v11

    .line 169
    goto :goto_4

    .line 170
    :goto_3
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 171
    :catchall_1
    move-exception v0

    .line 172
    :try_start_5
    invoke-static {v10, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    throw v0

    .line 176
    :goto_4
    invoke-static {v10, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 177
    .line 178
    .line 179
    const-string v5, "SELECT COUNT(*) FROM prefs WHERE file=2"

    .line 180
    .line 181
    const-wide/16 v6, 0x0

    .line 182
    .line 183
    invoke-static {v0, v9, v5, v6, v7}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 184
    .line 185
    .line 186
    move-result-wide v10

    .line 187
    long-to-int v5, v10

    .line 188
    iput v5, v2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 189
    .line 190
    const-string v2, "SELECT COUNT(*) FROM eq_presets"

    .line 191
    .line 192
    invoke-static {v0, v9, v2, v6, v7}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 193
    .line 194
    .line 195
    move-result-wide v10

    .line 196
    long-to-int v2, v10

    .line 197
    iput v2, v3, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 198
    .line 199
    const-string v2, "SELECT COUNT(*) FROM reverb_presets"

    .line 200
    .line 201
    invoke-static {v0, v9, v2, v6, v7}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 202
    .line 203
    .line 204
    move-result-wide v2

    .line 205
    long-to-int v0, v2

    .line 206
    iput v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 207
    .line 208
    :catchall_2
    :cond_7
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 209
    .line 210
    return-object v0
.end method
