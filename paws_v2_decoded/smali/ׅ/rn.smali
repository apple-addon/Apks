.class public final synthetic Lׅ/rn;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/String;

.field public final synthetic B:I

.field public final synthetic X:Z

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/rn;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p3, p0, Lׅ/rn;->X:Z

    iput-object p2, p0, Lׅ/rn;->A:Ljava/lang/String;

    iput-object p1, p0, Lׅ/rn;->x:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/maxmpz/audioplayer/preference/TagsEdit;Z)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/rn;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/rn;->A:Ljava/lang/String;

    iput-object p2, p0, Lׅ/rn;->x:Ljava/lang/Object;

    iput-boolean p3, p0, Lׅ/rn;->X:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget v0, p0, Lׅ/rn;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    iget-boolean v3, p0, Lׅ/rn;->X:Z

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/rn;->x:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v5, p0, Lׅ/rn;->A:Ljava/lang/String;

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast v4, Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 16
    .line 17
    sget v0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->R:I

    .line 18
    .line 19
    if-eqz v5, :cond_f

    .line 20
    .line 21
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto/16 :goto_9

    .line 28
    .line 29
    :cond_0
    iget-boolean v0, v4, Lcom/maxmpz/audioplayer/preference/TagsEdit;->M:Z

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x1

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    :goto_0
    iget-object v8, v4, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    const-string v0, "\u001f"

    .line 45
    .line 46
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    const-string v0, " "

    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_2
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    sub-int/2addr v0, v7

    .line 60
    const/4 v9, 0x0

    .line 61
    const/4 v10, 0x0

    .line 62
    :goto_1
    if-gt v9, v0, :cond_8

    .line 63
    .line 64
    if-nez v10, :cond_3

    .line 65
    .line 66
    move v11, v9

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    move v11, v0

    .line 69
    :goto_2
    invoke-virtual {v8, v11}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v11

    .line 73
    const/16 v12, 0x20

    .line 74
    .line 75
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    if-gtz v11, :cond_4

    .line 80
    .line 81
    const/4 v11, 0x1

    .line 82
    goto :goto_3

    .line 83
    :cond_4
    const/4 v11, 0x0

    .line 84
    :goto_3
    if-nez v10, :cond_6

    .line 85
    .line 86
    if-nez v11, :cond_5

    .line 87
    .line 88
    const/4 v10, 0x1

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    if-nez v11, :cond_7

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_7
    add-int/lit8 v0, v0, -0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_8
    :goto_4
    add-int/2addr v0, v7

    .line 100
    invoke-virtual {v8, v9, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-nez v8, :cond_9

    .line 113
    .line 114
    iget-object v0, v4, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    .line 115
    .line 116
    :cond_9
    :goto_5
    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget v8, v4, Lׅ/vz1;->w:I

    .line 125
    .line 126
    invoke-virtual {v0, v5, v8}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;I)[Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    array-length v5, v0

    .line 131
    const/4 v8, 0x0

    .line 132
    :goto_6
    if-ge v8, v5, :cond_f

    .line 133
    .line 134
    aget-object v9, v0, v8

    .line 135
    .line 136
    if-nez v9, :cond_a

    .line 137
    .line 138
    move-object v9, v2

    .line 139
    :cond_a
    if-nez v3, :cond_b

    .line 140
    .line 141
    invoke-static {v9}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    :cond_b
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    if-lez v10, :cond_e

    .line 154
    .line 155
    iget v10, v4, Lׅ/vz1;->z:I

    .line 156
    .line 157
    iget v11, v4, Lׅ/vz1;->w:I

    .line 158
    .line 159
    if-ge v10, v11, :cond_f

    .line 160
    .line 161
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    const/4 v11, 0x0

    .line 166
    :goto_7
    if-ge v11, v10, :cond_d

    .line 167
    .line 168
    invoke-virtual {v4, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v12

    .line 172
    const-string v13, "TAG"

    .line 173
    .line 174
    invoke-virtual {v12}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    invoke-virtual {v13, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    if-eqz v13, :cond_c

    .line 183
    .line 184
    check-cast v12, Lcom/maxmpz/widget/base/FastTextView;

    .line 185
    .line 186
    iget-object v12, v12, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 187
    .line 188
    invoke-static {v12}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v12

    .line 192
    invoke-static {v9, v12}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 193
    .line 194
    .line 195
    move-result v12

    .line 196
    if-eqz v12, :cond_c

    .line 197
    .line 198
    goto :goto_8

    .line 199
    :cond_c
    add-int/lit8 v11, v11, 0x1

    .line 200
    .line 201
    goto :goto_7

    .line 202
    :cond_d
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    invoke-virtual {v4, v10, v1, v9, v7}, Lׅ/vz1;->u1(Landroid/content/Context;Landroid/view/View;Ljava/lang/String;Z)Lׅ/uz1;

    .line 207
    .line 208
    .line 209
    :cond_e
    :goto_8
    add-int/lit8 v8, v8, 0x1

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_f
    :goto_9
    return-void

    .line 213
    :pswitch_0
    check-cast v4, Landroid/database/sqlite/SQLiteDatabase;

    .line 214
    .line 215
    const-string v0, "known_devices"

    .line 216
    .line 217
    if-eqz v3, :cond_10

    .line 218
    .line 219
    :try_start_0
    new-instance v3, Landroid/content/ContentValues;

    .line 220
    .line 221
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 222
    .line 223
    .line 224
    const-string v6, "known_devices.device_name"

    .line 225
    .line 226
    invoke-static {v6}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    invoke-virtual {v3, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, v0, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 234
    .line 235
    .line 236
    goto :goto_b

    .line 237
    :catchall_0
    move-exception v0

    .line 238
    goto :goto_a

    .line 239
    :cond_10
    const-string v1, "known_devices.device_name=?"

    .line 240
    .line 241
    filled-new-array {v5}, [Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-virtual {v4, v0, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 246
    .line 247
    .line 248
    goto :goto_b

    .line 249
    :goto_a
    const-string v1, "ConnectedDevicePresetHelper"

    .line 250
    .line 251
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 252
    .line 253
    .line 254
    :goto_b
    return-void

    .line 255
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
