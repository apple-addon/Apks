.class public final Lׅ/e00;
.super Lׅ/ez0;
.source "_"


# instance fields
.field public final synthetic H:Ljava/lang/Object;

.field public final synthetic K:I

.field public final synthetic P:Ljava/lang/Object;

.field public final synthetic Р:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;Lׅ/yq;Lׅ/bf1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/e00;->K:I

    .line 1
    iput-object p1, p0, Lׅ/e00;->P:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/e00;->H:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/e00;->Р:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/yf1;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/e00;->K:I

    .line 2
    iput-object p1, p0, Lׅ/e00;->H:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/e00;->Р:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/e00;->P:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/e00;->K:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Lׅ/al0;

    .line 11
    .line 12
    iget-object v2, v0, Lׅ/e00;->H:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/yf1;

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/e00;->Р:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    iget-object v4, v0, Lׅ/e00;->P:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v4, Landroid/net/Uri;

    .line 23
    .line 24
    invoke-interface {v2, v3, v4}, Lׅ/yf1;->g0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;)Lׅ/dg1;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, v1, Lׅ/al0;->В:Lׅ/dg1;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    return v1

    .line 32
    :pswitch_0
    move-object/from16 v1, p1

    .line 33
    .line 34
    check-cast v1, Lׅ/g00;

    .line 35
    .line 36
    iget-object v2, v0, Lׅ/e00;->H:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, Lׅ/yq;

    .line 39
    .line 40
    iget-object v3, v2, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 41
    .line 42
    iget-object v4, v0, Lׅ/e00;->Р:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v10, v4

    .line 45
    check-cast v10, Lׅ/bf1;

    .line 46
    .line 47
    invoke-virtual {v10}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const-string v5, "with_devices"

    .line 60
    .line 61
    const-string v6, "1"

    .line 62
    .line 63
    invoke-virtual {v4, v5, v6}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    iget-wide v5, v1, Lׅ/g00;->В:J

    .line 72
    .line 73
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    filled-new-array {v5}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    const/4 v8, 0x0

    .line 82
    const/4 v9, 0x0

    .line 83
    sget-object v5, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->O:[Ljava/lang/String;

    .line 84
    .line 85
    const-string v6, "eq_presets._id=? AND eq_preset_devices._id IS NOT NULL"

    .line 86
    .line 87
    invoke-virtual/range {v3 .. v9}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    iput-object v3, v1, Lׅ/g00;->А:Landroid/database/Cursor;

    .line 92
    .line 93
    if-eqz v3, :cond_0

    .line 94
    .line 95
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 96
    .line 97
    .line 98
    :cond_0
    new-instance v3, Lׅ/bx;

    .line 99
    .line 100
    const-class v4, Ljava/lang/String;

    .line 101
    .line 102
    invoke-direct {v3, v4}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    const/4 v5, 0x0

    .line 107
    :goto_0
    iget-object v6, v0, Lׅ/e00;->P:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v6, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 110
    .line 111
    iget-object v6, v6, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->Р:[Lׅ/ce1;

    .line 112
    .line 113
    array-length v7, v6

    .line 114
    if-ge v5, v7, :cond_2

    .line 115
    .line 116
    aget-object v6, v6, v5

    .line 117
    .line 118
    iget-boolean v7, v6, Lׅ/ce1;->A:Z

    .line 119
    .line 120
    if-eqz v7, :cond_1

    .line 121
    .line 122
    iget-object v6, v6, Lׅ/ce1;->В:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v3, v6}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_2
    const-string v5, "(SELECT file_id FROM eq_preset_songs WHERE preset_id=eq_presets._id AND file_id=?) AS file_id"

    .line 131
    .line 132
    invoke-virtual {v3, v5}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object v11, v2, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 136
    .line 137
    invoke-virtual {v10}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    iget-object v2, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    iget v5, v3, Lׅ/bx;->A:I

    .line 156
    .line 157
    invoke-static {v2, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    check-cast v2, [Ljava/lang/Object;

    .line 162
    .line 163
    iget-object v5, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 164
    .line 165
    iget v3, v3, Lׅ/bx;->A:I

    .line 166
    .line 167
    invoke-static {v5, v4, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 168
    .line 169
    .line 170
    move-object v13, v2

    .line 171
    check-cast v13, [Ljava/lang/String;

    .line 172
    .line 173
    iget-wide v2, v1, Lׅ/g00;->B:J

    .line 174
    .line 175
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    iget-wide v3, v1, Lׅ/g00;->В:J

    .line 180
    .line 181
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v15

    .line 189
    const/16 v16, 0x0

    .line 190
    .line 191
    const/16 v17, 0x0

    .line 192
    .line 193
    const-string v14, "eq_presets._id=?"

    .line 194
    .line 195
    invoke-virtual/range {v11 .. v17}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iput-object v2, v1, Lׅ/g00;->A:Landroid/database/Cursor;

    .line 200
    .line 201
    if-eqz v2, :cond_3

    .line 202
    .line 203
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 204
    .line 205
    .line 206
    :cond_3
    const/4 v1, 0x1

    .line 207
    return v1

    .line 208
    nop

    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
