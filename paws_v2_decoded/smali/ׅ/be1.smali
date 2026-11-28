.class public final Lׅ/be1;
.super Lׅ/fe1;
.source "_"

# interfaces
.implements Lׅ/df1;
.implements Lׅ/ai1;


# static fields
.field public static final p:Ljava/lang/String;


# instance fields
.field public final P:[Lׅ/ai1;

.field public final Р:Lׅ/au0;

.field public final р:Lׅ/zh1;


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
    sget-boolean v1, Lׅ/p31;->c:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lׅ/p31;->B()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v0, "10000"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v1, 0x1c

    .line 21
    .line 22
    if-lt v0, v1, :cond_1

    .line 23
    .line 24
    sget-boolean v0, Lׅ/p31;->c:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const-string v0, "5000"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-string v0, "1000"

    .line 32
    .line 33
    :goto_0
    sput-object v0, Lׅ/be1;->p:Ljava/lang/String;

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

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
    iput-object v0, p0, Lׅ/be1;->Р:Lׅ/au0;

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    new-array v1, v0, [Lׅ/ai1;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v0, :cond_0

    .line 17
    .line 18
    aput-object p0, v1, v3

    .line 19
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iput-object v1, p0, Lׅ/be1;->P:[Lׅ/ai1;

    .line 24
    .line 25
    new-instance v0, Lׅ/zh1;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p1, v2, v1}, Lׅ/zh1;-><init>(Lׅ/bf1;ZLjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lׅ/be1;->р:Lׅ/zh1;

    .line 32
    .line 33
    return-void
.end method

.method public static Z0(Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)J
    .locals 6

    .line 1
    invoke-static {p1}, Lׅ/cz0;->y(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    :cond_1
    move-object v0, p0

    .line 19
    goto :goto_0

    .line 20
    :cond_2
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const-string v2, "SELECT IFNULL((SELECT eq_preset_devices.preset_id FROM eq_preset_devices WHERE device=? AND device_address=? LIMIT 1), 0)"

    .line 29
    .line 30
    const-wide/16 v4, 0x0

    .line 31
    .line 32
    const-string v1, "RestEqPresets"

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    invoke-static/range {v0 .. v5}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 36
    .line 37
    .line 38
    move-result-wide p0

    .line 39
    return-wide p0

    .line 40
    :goto_0
    if-eqz p1, :cond_8

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    if-eq p1, p0, :cond_7

    .line 44
    .line 45
    const/4 p0, 0x2

    .line 46
    if-eq p1, p0, :cond_6

    .line 47
    .line 48
    const/4 p0, 0x3

    .line 49
    if-eq p1, p0, :cond_5

    .line 50
    .line 51
    const/4 p0, 0x4

    .line 52
    if-eq p1, p0, :cond_4

    .line 53
    .line 54
    const/4 p0, 0x5

    .line 55
    if-eq p1, p0, :cond_3

    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const-string p0, "bind_to_cc"

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    const-string p0, "bind_to_other"

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_5
    const-string p0, "bind_to_usb"

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_6
    const-string p0, "bind_to_bt"

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_7
    const-string p0, "bind_to_speaker"

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_8
    const-string p0, "bind_to_wired"

    .line 75
    .line 76
    :goto_1
    if-eqz p0, :cond_a

    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_9

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_9
    const-string p1, "SELECT IFNULL((SELECT eq_presets._id FROM eq_presets WHERE "

    .line 86
    .line 87
    const-string p2, "=1 AND (bind_to_wired=1 OR bind_to_speaker=1 OR bind_to_bt=1 OR bind_to_usb=1 OR bind_to_cc=1 OR bind_to_other=1) ORDER BY +eq_presets._id LIMIT 1), 0)"

    .line 88
    .line 89
    invoke-static {p1, p0, p2}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    const-string p1, "RestEqPresets"

    .line 94
    .line 95
    invoke-static {p1, v0, p0, v1, v2}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 96
    .line 97
    .line 98
    move-result-wide p0

    .line 99
    return-wide p0

    .line 100
    :cond_a
    :goto_2
    return-wide v1
.end method


# virtual methods
.method public final A0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;)Landroid/database/Cursor;
    .locals 6

    .line 1
    move-object v3, p3

    .line 2
    check-cast v3, Lׅ/h00;

    .line 3
    .line 4
    const/4 v4, 0x1

    .line 5
    const/4 v5, 0x0

    .line 6
    iget-object v0, p0, Lׅ/be1;->р:Lׅ/zh1;

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    invoke-virtual/range {v0 .. v5}, Lׅ/zh1;->B(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;ZLׅ/xh1;)Landroid/database/Cursor;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p2, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p2, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p2, v0, :cond_0

    .line 11
    .line 12
    const p2, 0x7f080a51

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const p2, 0x7f0800fb

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const p2, 0x7f080946

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const p2, 0x7f08013c

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    const p2, 0x7f080a66

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final G()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final R(I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    const-string p1, "name COLLATE NOCASE"

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_1
    const-string p1, "preset DESC, name COLLATE NOCASE"

    .line 12
    .line 13
    return-object p1
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/be1;->Р:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "eq_presets"

    .line 2
    .line 3
    return-object v0
.end method

.method public final v0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ls0;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;ILׅ/in1;)[Ljava/lang/String;
    .locals 23

    .line 1
    move-object/from16 v3, p7

    .line 2
    .line 3
    move/from16 v10, p9

    .line 4
    .line 5
    move-object/from16 v0, p10

    .line 6
    .line 7
    instance-of v1, v0, Lׅ/h00;

    .line 8
    .line 9
    if-eqz v1, :cond_15

    .line 10
    .line 11
    const-wide/16 v11, 0x0

    .line 12
    .line 13
    const/4 v13, 0x2

    .line 14
    if-ne v10, v13, :cond_0

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lׅ/h00;

    .line 18
    .line 19
    iget-wide v1, v1, Lׅ/h00;->e:J

    .line 20
    .line 21
    cmp-long v4, v1, v11

    .line 22
    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto/16 :goto_9

    .line 26
    .line 27
    :cond_0
    move-object v14, v0

    .line 28
    check-cast v14, Lׅ/h00;

    .line 29
    .line 30
    iget-object v0, v14, Lׅ/h00;->h:Lׅ/ka1;

    .line 31
    .line 32
    iget-wide v1, v14, Lׅ/h00;->e:J

    .line 33
    .line 34
    iget-boolean v15, v14, Lׅ/h00;->b:Z

    .line 35
    .line 36
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/util/ArrayList;

    .line 41
    .line 42
    const-string v5, "t/graphic"

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v16

    .line 48
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/util/ArrayList;

    .line 53
    .line 54
    const-string v5, "t/parametric"

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v17

    .line 60
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Ljava/util/ArrayList;

    .line 65
    .line 66
    const-string v5, "f/assigned"

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v18

    .line 72
    const/4 v4, 0x1

    .line 73
    const/4 v5, 0x3

    .line 74
    if-eqz v10, :cond_4

    .line 75
    .line 76
    if-eq v10, v4, :cond_3

    .line 77
    .line 78
    if-eq v10, v13, :cond_2

    .line 79
    .line 80
    if-ne v10, v5, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 84
    .line 85
    invoke-direct {v0, v10}, Ljava/lang/AssertionError;-><init>(I)V

    .line 86
    .line 87
    .line 88
    throw v0

    .line 89
    :cond_2
    :goto_0
    const-string v6, "g/auto_eq"

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    const-string v6, "g/built_in"

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    const-string v6, "g/user"

    .line 96
    .line 97
    :goto_1
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_14

    .line 108
    .line 109
    if-eqz v15, :cond_5

    .line 110
    .line 111
    if-ne v10, v13, :cond_5

    .line 112
    .line 113
    goto/16 :goto_9

    .line 114
    .line 115
    :cond_5
    if-eqz v10, :cond_9

    .line 116
    .line 117
    if-eq v10, v4, :cond_8

    .line 118
    .line 119
    if-eq v10, v13, :cond_7

    .line 120
    .line 121
    if-ne v10, v5, :cond_6

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_6
    new-instance v0, Ljava/lang/AssertionError;

    .line 125
    .line 126
    invoke-direct {v0, v10}, Ljava/lang/AssertionError;-><init>(I)V

    .line 127
    .line 128
    .line 129
    throw v0

    .line 130
    :cond_7
    :goto_2
    const/16 v0, 0x14

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_8
    const/16 v0, 0xa

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_9
    const/4 v0, 0x0

    .line 137
    :goto_3
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    if-ne v10, v13, :cond_b

    .line 145
    .line 146
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    :cond_a
    :goto_4
    const/4 v0, 0x3

    .line 154
    goto :goto_5

    .line 155
    :cond_b
    if-ne v10, v5, :cond_a

    .line 156
    .line 157
    cmp-long v0, v1, v11

    .line 158
    .line 159
    if-eqz v0, :cond_a

    .line 160
    .line 161
    if-nez v15, :cond_a

    .line 162
    .line 163
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    goto :goto_4

    .line 171
    :goto_5
    iget-wide v5, v14, Lׅ/h00;->d:J

    .line 172
    .line 173
    const/4 v8, 0x0

    .line 174
    const/4 v9, 0x0

    .line 175
    const/4 v7, 0x0

    .line 176
    move-object/from16 v0, p3

    .line 177
    .line 178
    move-object/from16 v4, p8

    .line 179
    .line 180
    move-wide/from16 v19, v1

    .line 181
    .line 182
    move-wide/from16 v21, v11

    .line 183
    .line 184
    const/4 v11, 0x1

    .line 185
    const/4 v12, 0x3

    .line 186
    move-object/from16 v1, p5

    .line 187
    .line 188
    move-object/from16 v2, p6

    .line 189
    .line 190
    invoke-static/range {v0 .. v9}, Lׅ/fe1;->P0(Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;JZZZ)V

    .line 191
    .line 192
    .line 193
    const-string v1, "eq_presets.type=?"

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    if-ne v10, v13, :cond_c

    .line 199
    .line 200
    const-string v1, "eq_presets._id=?"

    .line 201
    .line 202
    invoke-virtual {v0, v1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_c
    if-ne v10, v12, :cond_d

    .line 207
    .line 208
    cmp-long v1, v19, v21

    .line 209
    .line 210
    if-eqz v1, :cond_d

    .line 211
    .line 212
    if-nez v15, :cond_d

    .line 213
    .line 214
    const-string v1, "eq_presets._id!=?"

    .line 215
    .line 216
    invoke-virtual {v0, v1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    :cond_d
    :goto_6
    if-eqz v16, :cond_e

    .line 220
    .line 221
    if-eqz v17, :cond_e

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_e
    if-eqz v17, :cond_f

    .line 225
    .line 226
    const-string v1, "parametric=1"

    .line 227
    .line 228
    invoke-virtual {v0, v1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_f
    const-string v1, "parametric=0"

    .line 233
    .line 234
    invoke-virtual {v0, v1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    :goto_7
    if-eqz v18, :cond_11

    .line 238
    .line 239
    iget-wide v1, v14, Lׅ/h00;->d:J

    .line 240
    .line 241
    cmp-long v3, v1, v21

    .line 242
    .line 243
    if-eqz v3, :cond_10

    .line 244
    .line 245
    const-string v1, " OR eq_preset_songs.file_id IS NOT NULL"

    .line 246
    .line 247
    goto :goto_8

    .line 248
    :cond_10
    const-string v1, ""

    .line 249
    .line 250
    :goto_8
    const-string v2, "bind_to_bt!=0 OR bind_to_speaker!=0 OR bind_to_cc!=0 OR bind_to_other!=0 OR bind_to_usb!=0 OR bind_to_wired!=0  OR eq_presets._id IN (SELECT preset_id FROM eq_preset_devices LIMIT 1)"

    .line 251
    .line 252
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-virtual {v0, v1}, Lׅ/ls0;->Н(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    :cond_11
    if-ne v10, v12, :cond_12

    .line 260
    .line 261
    sget-object v0, Lׅ/be1;->p:Ljava/lang/String;

    .line 262
    .line 263
    move-object/from16 v4, p8

    .line 264
    .line 265
    iput-object v0, v4, Lׅ/cf1;->А:Ljava/lang/String;

    .line 266
    .line 267
    :cond_12
    iget-boolean v0, v14, Lׅ/h00;->j:Z

    .line 268
    .line 269
    iget v1, v14, Lׅ/h00;->f:I

    .line 270
    .line 271
    if-nez v0, :cond_13

    .line 272
    .line 273
    invoke-static {v1}, Lׅ/cz0;->y(I)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_13

    .line 278
    .line 279
    iget-object v0, v14, Lׅ/h00;->g:Ljava/lang/String;

    .line 280
    .line 281
    move-object/from16 v2, p1

    .line 282
    .line 283
    invoke-static {v2, v1, v0}, Lׅ/be1;->Z0(Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)J

    .line 284
    .line 285
    .line 286
    move-result-wide v0

    .line 287
    iput-wide v0, v14, Lׅ/h00;->i:J

    .line 288
    .line 289
    iput-wide v0, v14, Lׅ/kl0;->H:J

    .line 290
    .line 291
    :cond_13
    iput-boolean v11, v14, Lׅ/h00;->j:Z

    .line 292
    .line 293
    return-object p4

    .line 294
    :cond_14
    :goto_9
    const/4 v0, 0x0

    .line 295
    return-object v0

    .line 296
    :cond_15
    new-instance v1, Ljava/lang/AssertionError;

    .line 297
    .line 298
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    throw v1
.end method
